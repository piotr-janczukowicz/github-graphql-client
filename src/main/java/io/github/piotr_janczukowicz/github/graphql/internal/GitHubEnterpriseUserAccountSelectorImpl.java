package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseServerInstallationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountEnterpriseInstallationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountMembershipRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseUserAccountSelectorImpl implements GitHubEnterpriseUserAccountSelector {

    private static final String TYPE_STRING = "String";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitHubEnterpriseUserAccountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String avatarUrl(final GitHubEnterpriseUserAccountAvatarUrlFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String avatarUrl() {
        return avatarUrl(
                GitHubEnterpriseUserAccountAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R enterprise(final Function<GitHubEnterpriseSelector, R> selection) {
        return cursor.requiredObject("enterprise", child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseInstallations(
            final Paging paging,
            final GitHubEnterpriseUserAccountEnterpriseInstallationsFilter filter,
            final Function<GitHubEnterpriseServerInstallationSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "enterpriseInstallations",
                child -> selection.apply(new GitHubEnterpriseServerInstallationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of(
                        "orderBy",
                        "EnterpriseServerInstallationOrder",
                        filter.orderBy(),
                        GitHubEnterpriseServerInstallationOrder::toVariable),
                Argument.of("query", TYPE_STRING, filter.query()),
                Argument.of(
                        "role",
                        "EnterpriseUserAccountMembershipRole",
                        filter.role(),
                        GitHubEnterpriseUserAccountMembershipRole::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseInstallations(
            final Paging paging, final Function<GitHubEnterpriseServerInstallationSelector, R> selection) {
        return enterpriseInstallations(
                paging,
                GitHubEnterpriseUserAccountEnterpriseInstallationsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String login() {
        return cursor.requiredScalar("login", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging,
            final GitHubEnterpriseUserAccountOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "organizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("orderBy", "OrganizationOrder", filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of("query", TYPE_STRING, filter.query()),
                Argument.of(
                        "role",
                        "EnterpriseUserAccountMembershipRole",
                        filter.role(),
                        GitHubEnterpriseUserAccountMembershipRole::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return organizations(
                paging,
                GitHubEnterpriseUserAccountOrganizationsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
