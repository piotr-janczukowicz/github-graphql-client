package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAcceptEnterpriseAdministratorInvitationPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R invitation(
            Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection);

    @Nullable String message();
}
