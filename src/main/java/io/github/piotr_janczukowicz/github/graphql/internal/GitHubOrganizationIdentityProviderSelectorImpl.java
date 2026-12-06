package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIdentityProviderExternalIdentitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationIdentityProviderSelectorImpl implements GitHubOrganizationIdentityProviderSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubOrganizationIdentityProviderSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String digestMethod() {
        return cursor.scalar("digestMethod", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> externalIdentities(
            final Paging paging,
            final GitHubOrganizationIdentityProviderExternalIdentitiesFilter filter,
            final Function<GitHubExternalIdentitySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "externalIdentities",
                child -> selection.apply(new GitHubExternalIdentitySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("login", TYPE_STRING, filter.login()),
                Argument.of("membersOnly", "Boolean", filter.membersOnly()),
                Argument.of("userName", TYPE_STRING, filter.userName()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> externalIdentities(
            final Paging paging, final Function<GitHubExternalIdentitySelector, R> selection) {
        return externalIdentities(
                paging,
                GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String idpCertificate() {
        return cursor.scalar("idpCertificate", LeafType.STRING);
    }

    @Override
    public @Nullable String issuer() {
        return cursor.scalar("issuer", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final Function<GitHubOrganizationSelector, R> selection) {
        return cursor.object("organization", child -> selection.apply(new GitHubOrganizationSelectorImpl(child)));
    }

    @Override
    public @Nullable String signatureMethod() {
        return cursor.scalar("signatureMethod", LeafType.STRING);
    }

    @Override
    public @Nullable String ssoUrl() {
        return cursor.scalar("ssoUrl", LeafType.STRING);
    }
}
