package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubInviteEnterpriseMemberInput(
        @Nullable String clientMutationId,
        @Nullable String email,
        String enterpriseId,
        @Nullable String invitee) {
    public GitHubInviteEnterpriseMemberInput {
        requireNonNull(enterpriseId, "enterpriseId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("email", email)
                .value("enterpriseId", enterpriseId)
                .value("invitee", invitee)
                .build();
    }
}
