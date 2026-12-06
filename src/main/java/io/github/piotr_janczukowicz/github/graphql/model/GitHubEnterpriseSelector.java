package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseSelector {

    <R extends @Nullable Object> @Nullable R announcementBanner(
            Function<GitHubAnnouncementBannerSelector, R> selection);

    String avatarUrl(GitHubEnterpriseAvatarUrlFilter filter);

    String avatarUrl();

    @Nullable String billingEmail();

    <R extends @Nullable Object> @Nullable R billingInfo(Function<GitHubEnterpriseBillingInfoSelector, R> selection);

    <R extends @Nullable Object> @Nullable R copilotCodeReviewPolicy(
            Function<GitHubEnterpriseCopilotCodeReviewPolicySelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    @Nullable String description();

    String descriptionHTML();

    <R extends @Nullable Object> @Nullable R enterpriseTeam(
            String slug, Function<GitHubEnterpriseTeamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseTeams(
            Paging paging,
            GitHubEnterpriseEnterpriseTeamsFilter filter,
            Function<GitHubEnterpriseTeamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseTeams(
            Paging paging, Function<GitHubEnterpriseTeamSelector, R> selection);

    String id();

    <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            Paging paging,
            GitHubEnterpriseInnersourceVulnerabilitiesFilter filter,
            Function<GitHubSecurityVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            Paging paging, Function<GitHubSecurityVulnerabilitySelector, R> selection);

    @Nullable String location();

    <R extends @Nullable Object> Connection<R> members(
            Paging paging, GitHubEnterpriseMembersFilter filter, Function<GitHubEnterpriseMemberSelector, R> selection);

    <R extends @Nullable Object> Connection<R> members(
            Paging paging, Function<GitHubEnterpriseMemberSelector, R> selection);

    String name();

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging,
            GitHubEnterpriseOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ownerInfo(Function<GitHubEnterpriseOwnerInfoSelector, R> selection);

    @Nullable String readme();

    String readmeHTML();

    <R extends @Nullable Object> Connection<R> repositoryCustomProperties(
            Paging paging, Function<GitHubRepositoryCustomPropertySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryCustomProperty(
            String propertyName, Function<GitHubRepositoryCustomPropertySelector, R> selection);

    String resourcePath();

    <R extends @Nullable Object> @Nullable R ruleset(
            int databaseId, Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rulesets(
            Paging paging, Function<GitHubRepositoryRulesetSelector, R> selection);

    @Nullable String securityContactEmail();

    String slug();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> Connection<R> userNamespaceRepositories(
            Paging paging,
            GitHubEnterpriseUserNamespaceRepositoriesFilter filter,
            Function<GitHubUserNamespaceRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> userNamespaceRepositories(
            Paging paging, Function<GitHubUserNamespaceRepositorySelector, R> selection);

    boolean viewerIsAdmin();

    @Nullable String websiteUrl();
}
