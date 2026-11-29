package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record InviteEnterpriseAdminPayload(
        @Nullable String clientMutationId,
        @Nullable String email,
        String enterpriseId,
        @Nullable String invitee,
        @Nullable EnterpriseAdministratorRole role) {
    public InviteEnterpriseAdminPayload {
        requireNonNull(enterpriseId, "enterpriseId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("email", email)
                .value("enterpriseId", enterpriseId)
                .value("invitee", invitee)
                .value("role", role, EnterpriseAdministratorRole::value)
                .build();
    }
}
