package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseIdentityProviderSelector {

    @Nullable GitHubSamlDigestAlgorithm digestMethod();

    <R extends @Nullable Object> @Nullable R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> externalIdentities(
            Paging paging,
            GitHubEnterpriseIdentityProviderExternalIdentitiesFilter filter,
            Function<GitHubExternalIdentitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> externalIdentities(
            Paging paging, Function<GitHubExternalIdentitySelector, R> selection);

    String id();

    @Nullable String idpCertificate();

    @Nullable String issuer();

    List<String> recoveryCodes();

    @Nullable GitHubSamlSignatureAlgorithm signatureMethod();

    @Nullable String ssoUrl();
}
