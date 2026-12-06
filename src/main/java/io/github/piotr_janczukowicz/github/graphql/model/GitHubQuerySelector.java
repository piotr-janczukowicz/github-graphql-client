package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubQuerySelector {

    <R extends @Nullable Object> @Nullable R codeOfConduct(
            String key, Function<GitHubCodeOfConductSelector, R> selection);

    <R extends @Nullable Object> List<R> codesOfConduct(Function<GitHubCodeOfConductSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enterprise(
            String slug, GitHubQueryEnterpriseFilter filter, Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enterprise(String slug, Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enterpriseAdministratorInvitation(
            String enterpriseSlug,
            GitHubEnterpriseAdministratorRole role,
            String userLogin,
            Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enterpriseAdministratorInvitationByToken(
            String invitationToken, Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enterpriseMemberInvitation(
            String enterpriseSlug, String userLogin, Function<GitHubEnterpriseMemberInvitationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R enterpriseMemberInvitationByToken(
            String invitationToken, Function<GitHubEnterpriseMemberInvitationSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R license(String key, Function<GitHubLicenseSelector, R> selection);

    <R extends @Nullable Object> List<R> licenses(Function<GitHubLicenseSelector, R> selection);

    <R extends @Nullable Object> List<R> marketplaceCategories(
            GitHubQueryMarketplaceCategoriesFilter filter, Function<GitHubMarketplaceCategorySelector, R> selection);

    <R extends @Nullable Object> List<R> marketplaceCategories(
            Function<GitHubMarketplaceCategorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R marketplaceCategory(
            String slug,
            GitHubQueryMarketplaceCategoryFilter filter,
            Function<GitHubMarketplaceCategorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R marketplaceCategory(
            String slug, Function<GitHubMarketplaceCategorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R marketplaceListing(
            String slug, Function<GitHubMarketplaceListingSelector, R> selection);

    <R extends @Nullable Object> Connection<R> marketplaceListings(
            Paging paging,
            GitHubQueryMarketplaceListingsFilter filter,
            Function<GitHubMarketplaceListingSelector, R> selection);

    <R extends @Nullable Object> Connection<R> marketplaceListings(
            Paging paging, Function<GitHubMarketplaceListingSelector, R> selection);

    <R extends @Nullable Object> R meta(Function<GitHubMetadataSelector, R> selection);

    <R extends @Nullable Object> @Nullable R node(String id, Function<GitHubNodeSelector, R> selection);

    <R extends @Nullable Object> List<R> nodes(List<String> ids, Function<GitHubNodeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R organization(
            String login, Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rateLimit(
            GitHubQueryRateLimitFilter filter, Function<GitHubRateLimitSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rateLimit(Function<GitHubRateLimitSelector, R> selection);

    <R extends @Nullable Object> R relay(Function<GitHubQuerySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(
            String name,
            String owner,
            GitHubQueryRepositoryFilter filter,
            Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(
            String name, String owner, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryOwner(
            String login, Function<GitHubRepositoryOwnerSelector, R> selection);

    <R extends @Nullable Object> @Nullable R resource(
            String url, Function<GitHubUniformResourceLocatableSelector, R> selection);

    <R extends @Nullable Object> Connection<R> search(
            String query, GitHubSearchType type, Paging paging, Function<GitHubSearchResultItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityAdvisories(
            Paging paging,
            GitHubQuerySecurityAdvisoriesFilter filter,
            Function<GitHubSecurityAdvisorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityAdvisories(
            Paging paging, Function<GitHubSecurityAdvisorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityAdvisory(
            String ghsaId, Function<GitHubSecurityAdvisorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityVulnerabilities(
            Paging paging,
            GitHubQuerySecurityVulnerabilitiesFilter filter,
            Function<GitHubSecurityVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> securityVulnerabilities(
            Paging paging, Function<GitHubSecurityVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorables(
            Paging paging, GitHubQuerySponsorablesFilter filter, Function<GitHubSponsorableItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorables(
            Paging paging, Function<GitHubSponsorableItemSelector, R> selection);

    <R extends @Nullable Object> @Nullable R topic(String name, Function<GitHubTopicSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(String login, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> R viewer(Function<GitHubUserSelector, R> selection);
}
