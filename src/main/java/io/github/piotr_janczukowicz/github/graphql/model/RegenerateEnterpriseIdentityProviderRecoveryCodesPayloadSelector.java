package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface RegenerateEnterpriseIdentityProviderRecoveryCodesPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R identityProvider(Function<EnterpriseIdentityProviderSelector, R> selection);
}
