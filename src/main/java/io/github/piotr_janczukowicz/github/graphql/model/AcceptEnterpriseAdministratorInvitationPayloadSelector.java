package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface AcceptEnterpriseAdministratorInvitationPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R invitation(Function<EnterpriseAdministratorInvitationSelector, R> selection);

    @Nullable String message();
}
