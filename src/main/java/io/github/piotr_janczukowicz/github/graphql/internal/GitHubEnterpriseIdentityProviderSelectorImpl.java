package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderExternalIdentitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlDigestAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlSignatureAlgorithm;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseIdentityProviderSelectorImpl implements GitHubEnterpriseIdentityProviderSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubEnterpriseIdentityProviderSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubSamlDigestAlgorithm digestMethod() {
        return cursor.scalar(
                "digestMethod", LeafType.ofEnum(GitHubSamlDigestAlgorithm::of, GitHubSamlDigestAlgorithm.SHA1));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterprise(final Function<GitHubEnterpriseSelector, R> selection) {
        return cursor.object("enterprise", child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> externalIdentities(
            final Paging paging,
            final GitHubEnterpriseIdentityProviderExternalIdentitiesFilter filter,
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
                GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder.builder()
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
    public List<String> recoveryCodes() {
        return cursor.scalarList("recoveryCodes", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubSamlSignatureAlgorithm signatureMethod() {
        return cursor.scalar(
                "signatureMethod",
                LeafType.ofEnum(GitHubSamlSignatureAlgorithm::of, GitHubSamlSignatureAlgorithm.RSA_SHA1));
    }

    @Override
    public @Nullable String ssoUrl() {
        return cursor.scalar("ssoUrl", LeafType.STRING);
    }
}
