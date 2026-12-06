package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationSelector {

    <R extends @Nullable Object> @Nullable R announcementBanner(
            Function<GitHubAnnouncementBannerSelector, R> selection);

    boolean anyPinnableItems(GitHubOrganizationAnyPinnableItemsFilter filter);

    boolean anyPinnableItems();

    @Nullable Instant archivedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> auditLog(
            Paging paging,
            GitHubOrganizationAuditLogFilter filter,
            Function<GitHubOrganizationAuditEntrySelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> auditLog(
            Paging paging, Function<GitHubOrganizationAuditEntrySelector, R> selection);

    String avatarUrl(GitHubOrganizationAvatarUrlFilter filter);

    String avatarUrl();

    <R extends @Nullable Object> @Nullable R copilotCodeReviewRunnerConfiguration(
            Function<GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R copilotCodeReviewSettings(
            Function<GitHubOrganizationCopilotCodeReviewSettingsSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    @Nullable String description();

    @Nullable String descriptionHTML();

    <R extends @Nullable Object> Connection<R> domains(
            Paging paging,
            GitHubOrganizationDomainsFilter filter,
            Function<GitHubVerifiableDomainSelector, R> selection);

    <R extends @Nullable Object> Connection<R> domains(
            Paging paging, Function<GitHubVerifiableDomainSelector, R> selection);

    @Nullable String email();

    <R extends @Nullable Object> Connection<R> enterpriseOwners(
            Paging paging, GitHubOrganizationEnterpriseOwnersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseOwners(
            Paging paging, Function<GitHubUserSelector, R> selection);

    int estimatedNextSponsorsPayoutInCents();

    boolean hasSponsorsListing();

    String id();

    <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            Paging paging,
            GitHubOrganizationInnersourceVulnerabilitiesFilter filter,
            Function<GitHubSecurityVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> innersourceVulnerabilities(
            Paging paging, Function<GitHubSecurityVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> @Nullable R interactionAbility(
            Function<GitHubRepositoryInteractionAbilitySelector, R> selection);

    GitHubIpAllowListEnabledSettingValue ipAllowListEnabledSetting();

    <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            Paging paging,
            GitHubOrganizationIpAllowListEntriesFilter filter,
            Function<GitHubIpAllowListEntrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            Paging paging, Function<GitHubIpAllowListEntrySelector, R> selection);

    GitHubIpAllowListForInstalledAppsEnabledSettingValue ipAllowListForInstalledAppsEnabledSetting();

    boolean isSponsoredBy(String accountLogin);

    boolean isSponsoringViewer();

    boolean isVerified();

    <R extends @Nullable Object> Connection<R> issueFields(
            Paging paging,
            GitHubOrganizationIssueFieldsFilter filter,
            Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueFields(
            Paging paging, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueTypes(
            Paging paging, GitHubOrganizationIssueTypesFilter filter, Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueTypes(
            Paging paging, Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> R itemShowcase(Function<GitHubProfileItemShowcaseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            Paging paging,
            GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter filter,
            Function<GitHubSponsorAndLifetimeValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            Paging paging, Function<GitHubSponsorAndLifetimeValueSelector, R> selection);

    @Nullable String location();

    String login();

    <R extends @Nullable Object> Connection<R> mannequins(
            Paging paging, GitHubOrganizationMannequinsFilter filter, Function<GitHubMannequinSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mannequins(
            Paging paging, Function<GitHubMannequinSelector, R> selection);

    <R extends @Nullable Object> Connection<R> memberStatuses(
            Paging paging,
            GitHubOrganizationMemberStatusesFilter filter,
            Function<GitHubUserStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> memberStatuses(
            Paging paging, Function<GitHubUserStatusSelector, R> selection);

    boolean membersCanForkPrivateRepositories();

    <R extends @Nullable Object> Connection<R> membersWithRole(
            Paging paging, Function<GitHubUserSelector, R> selection);

    int monthlyEstimatedSponsorsIncomeInCents();

    @Nullable String name();

    String newTeamResourcePath();

    String newTeamUrl();

    GitHubNotificationRestrictionSettingValue notificationDeliveryRestrictionEnabledSetting();

    @Nullable String organizationBillingEmail();

    <R extends @Nullable Object> @Nullable R organizationCopilotCodeReviewPolicy(
            Function<GitHubOrganizationCopilotCodeReviewPolicySelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(
            Paging paging, GitHubOrganizationPackagesFilter filter, Function<GitHubPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(Paging paging, Function<GitHubPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pendingMembers(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnableItems(
            Paging paging,
            GitHubOrganizationPinnableItemsFilter filter,
            Function<GitHubPinnableItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnableItems(
            Paging paging, Function<GitHubPinnableItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            Paging paging,
            GitHubOrganizationPinnedIssueFieldsFilter filter,
            Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            Paging paging, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedItems(
            Paging paging,
            GitHubOrganizationPinnedItemsFilter filter,
            Function<GitHubPinnableItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedItems(
            Paging paging, Function<GitHubPinnableItemSelector, R> selection);

    int pinnedItemsRemaining();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> planningStatuses(
            Paging paging, Function<GitHubPlanningStatusSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R project(int number, Function<GitHubProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectV2(int number, Function<GitHubProjectV2Selector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitHubOrganizationProjectsFilter filter, Function<GitHubProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitHubProjectSelector, R> selection);

    String projectsResourcePath();

    String projectsUrl();

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, GitHubOrganizationProjectsV2Filter filter, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> recentProjects(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging,
            GitHubOrganizationRepositoriesFilter filter,
            Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(
            String name, GitHubOrganizationRepositoryFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(String name, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryCustomProperties(
            Paging paging, Function<GitHubRepositoryCustomPropertySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryCustomProperty(
            String propertyName, Function<GitHubRepositoryCustomPropertySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            Paging paging,
            GitHubOrganizationRepositoryDiscussionCommentsFilter filter,
            Function<GitHubDiscussionCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            Paging paging, Function<GitHubDiscussionCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            Paging paging,
            GitHubOrganizationRepositoryDiscussionsFilter filter,
            Function<GitHubDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            Paging paging, Function<GitHubDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryMigrations(
            Paging paging,
            GitHubOrganizationRepositoryMigrationsFilter filter,
            Function<GitHubRepositoryMigrationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryMigrations(
            Paging paging, Function<GitHubRepositoryMigrationSelector, R> selection);

    @Nullable Boolean requiresTwoFactorAuthentication();

    String resourcePath();

    <R extends @Nullable Object> @Nullable R ruleset(
            int databaseId,
            GitHubOrganizationRulesetFilter filter,
            Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ruleset(
            int databaseId, Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rulesets(
            Paging paging,
            GitHubOrganizationRulesetsFilter filter,
            Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rulesets(
            Paging paging, Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R samlIdentityProvider(
            Function<GitHubOrganizationIdentityProviderSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsoring(
            Paging paging, GitHubOrganizationSponsoringFilter filter, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsoring(Paging paging, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsors(
            Paging paging, GitHubOrganizationSponsorsFilter filter, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsors(Paging paging, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorsActivities(
            Paging paging,
            GitHubOrganizationSponsorsActivitiesFilter filter,
            Function<GitHubSponsorsActivitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorsActivities(
            Paging paging, Function<GitHubSponsorsActivitySelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorsListing(Function<GitHubSponsorsListingSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            GitHubOrganizationSponsorshipForViewerAsSponsorFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            GitHubOrganizationSponsorshipForViewerAsSponsorableFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            Paging paging,
            GitHubOrganizationSponsorshipNewslettersFilter filter,
            Function<GitHubSponsorshipNewsletterSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            Paging paging, Function<GitHubSponsorshipNewsletterSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            Paging paging,
            GitHubOrganizationSponsorshipsAsMaintainerFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            Paging paging, Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            Paging paging,
            GitHubOrganizationSponsorshipsAsSponsorFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            Paging paging, Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R team(String slug, Function<GitHubTeamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> teams(
            Paging paging, GitHubOrganizationTeamsFilter filter, Function<GitHubTeamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> teams(Paging paging, Function<GitHubTeamSelector, R> selection);

    String teamsResourcePath();

    String teamsUrl();

    @Nullable Integer totalSponsorshipAmountAsSponsorInCents(
            GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter filter);

    @Nullable Integer totalSponsorshipAmountAsSponsorInCents();

    @Nullable String twitterUsername();

    Instant updatedAt();

    String url();

    boolean viewerCanAdminister();

    boolean viewerCanChangePinnedItems();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean viewerCanCreateProjects();

    boolean viewerCanCreateRepositories();

    boolean viewerCanCreateTeams();

    boolean viewerCanSponsor();

    boolean viewerIsAMember();

    boolean viewerIsFollowing();

    boolean viewerIsSponsoring();

    boolean webCommitSignoffRequired();

    @Nullable String websiteUrl();
}
