package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    @Nullable String message();
}
