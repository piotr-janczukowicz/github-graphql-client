package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAnnouncementBannerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseBillingInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnterpriseTeamsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseEnterpriseTeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseInnersourceVulnerabilitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOwnerInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserAccountMembershipRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserDeployment;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserNamespaceRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRoleInOrganization;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTwoFactorCredentialSecurityType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserNamespaceRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseSelectorImpl implements GitHubEnterpriseSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_SLUG = "slug";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String ORDER_BY = "orderBy";
    private static final String QUERY = "query";

    private final Cursor cursor;

    GitHubEnterpriseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R announcementBanner(
            final Function<GitHubAnnouncementBannerSelector, R> selection) {
        return cursor.object(
                "announcementBanner", child -> selection.apply(new GitHubAnnouncementBannerSelectorImpl(child)));
    }

    @Override
    public String avatarUrl(final GitHubEnterpriseAvatarUrlFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String avatarUrl() {
        return avatarUrl(GitHubEnterpriseAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public @Nullable String billingEmail() {
        return cursor.scalar("billingEmail", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R billingInfo(
            final Function<GitHubEnterpriseBillingInfoSelector, R> selection) {
        return cursor.object(
                "billingInfo", child -> selection.apply(new GitHubEnterpriseBillingInfoSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R copilotCodeReviewPolicy(
            final Function<GitHubEnterpriseCopilotCodeReviewPolicySelector, R> selection) {
        return cursor.object(
                "copilotCodeReviewPolicy",
                child -> selection.apply(new GitHubEnterpriseCopilotCodeReviewPolicySelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String descriptionHTML() {
        return cursor.requiredScalar("descriptionHTML", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterpriseTeam(
            final String slug, final Function<GitHubEnterpriseTeamSelector, R> selection) {
        requireNonNull(slug, PARAM_SLUG);
        return cursor.object(
                "enterpriseTeam",
                child -> selection.apply(new GitHubEnterpriseTeamSelectorImpl(child)),
                Argument.of(PARAM_SLUG, "String!", slug));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseTeams(
            final Paging paging,
            final GitHubEnterpriseEnterpriseTeamsFilter filter,
            final Function<GitHubEnterpriseTeamSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "enterpriseTeams",
                child -> selection.apply(new GitHubEnterpriseTeamSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "EnterpriseTeamOrder", filter.orderBy(), GitHubEnterpriseTeamOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of("userLogins", "[String!]", filter.userLogins()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterpriseTeams(
            final Paging paging, final Function<GitHubEnterpriseTeamSelector, R> selection) {
        return enterpriseTeams(
                paging, GitHubEnterpriseEnterpriseTeamsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            final Paging paging,
            final GitHubEnterpriseInnersourceVulnerabilitiesFilter filter,
            final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "innersourceVulnerabilities",
                child -> selection.apply(new GitHubSecurityVulnerabilitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "ecosystem",
                        "SecurityAdvisoryEcosystem",
                        filter.ecosystem(),
                        GitHubSecurityAdvisoryEcosystem::value),
                Argument.of(
                        ORDER_BY,
                        "SecurityVulnerabilityOrder",
                        filter.orderBy(),
                        GitHubSecurityVulnerabilityOrder::toVariable),
                Argument.of("package", TYPE_STRING, filter.packageValue()),
                Argument.of(
                        "severities",
                        "[SecurityAdvisorySeverity!]",
                        filter.severities(),
                        GitHubSecurityAdvisorySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            final Paging paging, final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        return innersourceVulnerabilities(
                paging,
                GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable String location() {
        return cursor.scalar("location", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> members(
            final Paging paging,
            final GitHubEnterpriseMembersFilter filter,
            final Function<GitHubEnterpriseMemberSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "members",
                child -> selection.apply(new GitHubEnterpriseMemberSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "deployment",
                        "EnterpriseUserDeployment",
                        filter.deployment(),
                        GitHubEnterpriseUserDeployment::value),
                Argument.of("hasTwoFactorEnabled", "Boolean", filter.hasTwoFactorEnabled()),
                Argument.of(
                        ORDER_BY, "EnterpriseMemberOrder", filter.orderBy(), GitHubEnterpriseMemberOrder::toVariable),
                Argument.of("organizationLogins", "[String!]", filter.organizationLogins()),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of(
                        "role",
                        "EnterpriseUserAccountMembershipRole",
                        filter.role(),
                        GitHubEnterpriseUserAccountMembershipRole::value),
                Argument.of(
                        "twoFactorMethodSecurity",
                        "TwoFactorCredentialSecurityType",
                        filter.twoFactorMethodSecurity(),
                        GitHubTwoFactorCredentialSecurityType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> members(
            final Paging paging, final Function<GitHubEnterpriseMemberSelector, R> selection) {
        return members(paging, GitHubEnterpriseMembersFilterBuilder.builder().build(), selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging,
            final GitHubEnterpriseOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "organizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "OrganizationOrder", filter.orderBy(), GitHubOrganizationOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of(
                        "viewerOrganizationRole",
                        "RoleInOrganization",
                        filter.viewerOrganizationRole(),
                        GitHubRoleInOrganization::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return organizations(
                paging, GitHubEnterpriseOrganizationsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ownerInfo(
            final Function<GitHubEnterpriseOwnerInfoSelector, R> selection) {
        return cursor.object("ownerInfo", child -> selection.apply(new GitHubEnterpriseOwnerInfoSelectorImpl(child)));
    }

    @Override
    public @Nullable String readme() {
        return cursor.scalar("readme", LeafType.STRING);
    }

    @Override
    public String readmeHTML() {
        return cursor.requiredScalar("readmeHTML", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryCustomProperties(
            final Paging paging, final Function<GitHubRepositoryCustomPropertySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "repositoryCustomProperties",
                child -> selection.apply(new GitHubRepositoryCustomPropertySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryCustomProperty(
            final String propertyName, final Function<GitHubRepositoryCustomPropertySelector, R> selection) {
        requireNonNull(propertyName, "propertyName");
        return cursor.object(
                "repositoryCustomProperty",
                child -> selection.apply(new GitHubRepositoryCustomPropertySelectorImpl(child)),
                Argument.of("propertyName", "String!", propertyName));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ruleset(
            final int databaseId, final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return cursor.object(
                "ruleset",
                child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)),
                Argument.of("databaseId", TYPE_INT_NON_NULL, databaseId));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rulesets(
            final Paging paging, final Function<GitHubRepositoryRulesetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "rulesets",
                child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String securityContactEmail() {
        return cursor.scalar("securityContactEmail", LeafType.STRING);
    }

    @Override
    public String slug() {
        return cursor.requiredScalar(PARAM_SLUG, LeafType.STRING);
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
    public <R extends @Nullable Object> Connection<R> userNamespaceRepositories(
            final Paging paging,
            final GitHubEnterpriseUserNamespaceRepositoriesFilter filter,
            final Function<GitHubUserNamespaceRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "userNamespaceRepositories",
                child -> selection.apply(new GitHubUserNamespaceRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "RepositoryOrder", filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userNamespaceRepositories(
            final Paging paging, final Function<GitHubUserNamespaceRepositorySelector, R> selection) {
        return userNamespaceRepositories(
                paging,
                GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public boolean viewerIsAdmin() {
        return cursor.requiredScalar("viewerIsAdmin", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String websiteUrl() {
        return cursor.scalar("websiteUrl", LeafType.STRING);
    }
}
