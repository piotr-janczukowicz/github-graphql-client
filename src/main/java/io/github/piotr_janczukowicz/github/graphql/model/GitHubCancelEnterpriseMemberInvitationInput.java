package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCancelEnterpriseMemberInvitationInput(
        @Nullable String clientMutationId, String invitationId) {
    public GitHubCancelEnterpriseMemberInvitationInput {
        requireNonNull(invitationId, "invitationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("invitationId", invitationId)
                .build();
    }
}
