package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderExternalIdentitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderExternalIdentitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOidcProviderType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOidcProviderSelectorImpl implements GitHubOidcProviderSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubOidcProviderSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterprise(final Function<GitHubEnterpriseSelector, R> selection) {
        return cursor.object("enterprise", child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> externalIdentities(
            final Paging paging,
            final GitHubOidcProviderExternalIdentitiesFilter filter,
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
                GitHubOidcProviderExternalIdentitiesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubOidcProviderType providerType() {
        return cursor.requiredScalar(
                "providerType", LeafType.ofEnum(GitHubOidcProviderType::of, GitHubOidcProviderType.AAD));
    }

    @Override
    public String tenantId() {
        return cursor.requiredScalar("tenantId", LeafType.STRING);
    }
}
