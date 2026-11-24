package ru.proxodnaya.people.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static ru.proxodnaya.people.jooq.Tables.WORKER_SITE_ACCESS_CHANGES;

import java.util.Map;
import java.util.UUID;

import org.jooq.DSLContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import ru.proxodnaya.people.config.AbstractIntegrationTest;

/**
 * Допуски к площадке через HTTP с PostgreSQL.
 */
class SitePermitIntegrationTest extends AbstractIntegrationTest {

    private static final String WORKERS = "/api/v1/workers";
    private static final String ADMIN = "ADMIN";
    private static final String ACCESS = "SVC_ACCESS";
    private static final String START = "2000-01-01T00:00:00Z";
    private static final String END = "2100-01-01T00:00:00Z";

    @Autowired
    private DSLContext dsl;

    @Test
    void grantBlockAndRevokeArePersisted() throws Exception {
        String workerId = createWorker();
        String suffix = "/" + workerId + "/access/" + UUID.randomUUID();
        String resource = WORKERS + suffix;
        String decision = "/internal/people/workers" + suffix;
        assertDecision(decision, "ACCESS_MISSING", false);

        mockMvc.perform(as(ADMIN, put(resource).content(period(START, END)))).andExpect(status().isNoContent());
        assertDecision(decision, "ALLOWED", true);

        mockMvc.perform(as(ADMIN, post(WORKERS + "/" + workerId + "/block"))).andExpect(status().isOk());
        assertDecision(decision, "WORKER_BLOCKED", false);
        mockMvc.perform(as(ADMIN, post(WORKERS + "/" + workerId + "/unblock"))).andExpect(status().isOk());

        mockMvc.perform(as(ADMIN, delete(resource))).andExpect(status().isNoContent());
        mockMvc.perform(as(ADMIN, delete(resource))).andExpect(status().isNoContent());
        assertDecision(decision, "ACCESS_REVOKED", false);

        var changes = WORKER_SITE_ACCESS_CHANGES;
        assertThat(dsl.select(changes.REVOKED, changes.CHANGED_BY).from(changes)
                .where(changes.WORKER_ID.eq(UUID.fromString(workerId))).orderBy(changes.ID).fetch())
                .hasSize(2)
                .allMatch(row -> "test-operator".equals(row.value2()));
    }

    @Test
    void disallowsOtherRolesAndInvalidDates() throws Exception {
        String workerId = createWorker();
        String suffix = "/" + workerId + "/access/" + UUID.randomUUID();
        String resource = WORKERS + suffix;
        String decision = "/internal/people/workers" + suffix;
        mockMvc.perform(as("MANAGER", put(resource).content(period(START, END)))).andExpect(status().isForbidden());
        mockMvc.perform(as(ACCESS, delete(resource))).andExpect(status().isForbidden());
        mockMvc.perform(as(ADMIN, get(decision))).andExpect(status().isForbidden());
        mockMvc.perform(get(decision)).andExpect(status().isUnauthorized());
        mockMvc.perform(as(ADMIN, put(resource).content(period(END, END))))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));

        mockMvc.perform(as(ADMIN, put(resource).content(period("2099-01-01T00:00:00Z", END))))
                .andExpect(status().isNoContent());
        assertDecision(decision, "ACCESS_NOT_STARTED", false);
        mockMvc.perform(as(ADMIN, put(resource).content(period(START, "2001-01-01T00:00:00Z"))))
                .andExpect(status().isNoContent());
        assertDecision(decision, "ACCESS_EXPIRED", false);
    }

    private String createWorker() throws Exception {
        String request = objectMapper.writeValueAsString(Map.of("fullName", "Тестовый Рабочий",
                "position", "Монтажник", "contractor", "Учебная организация"));
        return objectMapper.readTree(mockMvc.perform(as(ADMIN, post(WORKERS).content(request)))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString()).path("id").asText();
    }

    private String period(String start, String end) throws Exception {
        return objectMapper.writeValueAsString(Map.of("startsAt", start, "endsAt", end));
    }

    private void assertDecision(String url, String code, boolean allowed) throws Exception {
        mockMvc.perform(as(ACCESS, get(url))).andExpect(status().isOk())
                .andExpect(jsonPath("$.allowed").value(allowed)).andExpect(jsonPath("$.code").value(code));
    }

    private static MockHttpServletRequestBuilder as(String role, MockHttpServletRequestBuilder request) {
        return request.with(jwt().jwt(value -> value.subject("test-operator"))
                .authorities(new SimpleGrantedAuthority("ROLE_" + role))).contentType(MediaType.APPLICATION_JSON);
    }
}
