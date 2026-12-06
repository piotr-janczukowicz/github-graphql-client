package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamAssignedOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamEnterpriseTeamMembersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamMemberOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrganizationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrganizationSelectionType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseTeamSelectorImpl implements GitHubEnterpriseTeamSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubEnterpriseTeamSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignedOrganizations(
            final Paging paging,
            final GitHubEnterpriseTeamAssignedOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "assignedOrganizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of(
                        "orderBy",
                        "EnterpriseTeamOrganizationOrder",
                        filter.orderBy(),
                        GitHubEnterpriseTeamOrganizationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignedOrganizations(
            final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return assignedOrganizations(
                paging,
                GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public String combinedSlug() {
        return cursor.requiredScalar("combinedSlug", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterprise(final Function<GitHubEnterpriseSelector, R> selection) {
        return cursor.object("enterprise", child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseTeamMembers(
            final Paging paging,
            final GitHubEnterpriseTeamEnterpriseTeamMembersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "enterpriseTeamMembers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of(
                        "orderBy",
                        "EnterpriseTeamMemberOrder",
                        filter.orderBy(),
                        GitHubEnterpriseTeamMemberOrder::toVariable),
                Argument.of("query", TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseTeamMembers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return enterpriseTeamMembers(
                paging,
                GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isViewerMember() {
        return cursor.requiredScalar("isViewerMember", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitHubTeamNotificationSetting notificationSetting() {
        return cursor.requiredScalar(
                "notificationSetting",
                LeafType.ofEnum(
                        GitHubTeamNotificationSetting::of, GitHubTeamNotificationSetting.NOTIFICATIONS_DISABLED));
    }

    @Override
    public GitHubEnterpriseTeamOrganizationSelectionType organizationSelectionType() {
        return cursor.requiredScalar(
                "organizationSelectionType",
                LeafType.ofEnum(
                        GitHubEnterpriseTeamOrganizationSelectionType::of,
                        GitHubEnterpriseTeamOrganizationSelectionType.ALL));
    }

    @Override
    public GitHubTeamPrivacy privacy() {
        return cursor.requiredScalar("privacy", LeafType.ofEnum(GitHubTeamPrivacy::of, GitHubTeamPrivacy.SECRET));
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public boolean viewerCanAdminister() {
        return cursor.requiredScalar("viewerCanAdminister", LeafType.BOOLEAN);
    }
}
