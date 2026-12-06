package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationIdentityProviderSelector {

    @Nullable String digestMethod();

    <R extends @Nullable Object> Connection<R> externalIdentities(
            Paging paging,
            GitHubOrganizationIdentityProviderExternalIdentitiesFilter filter,
            Function<GitHubExternalIdentitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> externalIdentities(
            Paging paging, Function<GitHubExternalIdentitySelector, R> selection);

    String id();

    @Nullable String idpCertificate();

    @Nullable String issuer();

    <R extends @Nullable Object> @Nullable R organization(Function<GitHubOrganizationSelector, R> selection);

    @Nullable String signatureMethod();

    @Nullable String ssoUrl();
}
