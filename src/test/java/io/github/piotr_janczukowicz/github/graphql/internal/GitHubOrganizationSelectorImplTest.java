package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAnnouncementBannerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAuditLogOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListForInstalledAppsEnabledSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMannequinSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMembersCanDeleteReposClearAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNotificationRestrictionSettingValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgEnterpriseOwnerOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgEnterpriseOwnerOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAnyPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAuditLogFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationDomainsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationEnterpriseOwnersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIpAllowListEntriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationIssueTypesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMannequinsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMemberStatusesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPackagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnedIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPinnedItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRepositoryMigrationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRulesetFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationRulesetsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsoringFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorsActivitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipNewslettersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSponsorshipsAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnableItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueFieldOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueFieldOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProfileItemShowcaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionAbilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRoleInOrganization;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityPeriod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubOrganizationSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"announcementBanner\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + "," + "\"anyPinnableItems\":true" + "," + "\"archivedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"auditLog\":{\"nodes\": [{\"__typename\": \"MembersCanDeleteReposClearAuditEntry\", \"enterpriseResourcePath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"avatarUrl\":\"x\"" + ","
            + "\"copilotCodeReviewRunnerConfiguration\":{\"allowRepositoryCustomization\": true}" + ","
            + "\"copilotCodeReviewSettings\":{\"availableReviewEfforts\": [\"ADAPTIVE\"]}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHTML\":\"x\"" + ","
            + "\"domains\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"email\":\"x\"" + ","
            + "\"enterpriseOwners\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"estimatedNextSponsorsPayoutInCents\":1" + "," + "\"hasSponsorsListing\":true" + ","
            + "\"id\":\"x\"" + ","
            + "\"innersourceVulnerabilities\":{\"nodes\": [{\"severity\": \"CRITICAL\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"interactionAbility\":{\"expiresAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"ipAllowListEnabledSetting\":\"DISABLED\"" + ","
            + "\"ipAllowListEntries\":{\"nodes\": [{\"allowListValue\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ipAllowListForInstalledAppsEnabledSetting\":\"DISABLED\"" + "," + "\"isSponsoredBy\":true" + ","
            + "\"isSponsoringViewer\":true" + "," + "\"isVerified\":true" + ","
            + "\"issueFields\":{\"nodes\": [{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"issueTypes\":{\"nodes\": [{\"color\": \"BLUE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"itemShowcase\":{\"hasPinnedItems\": true}" + ","
            + "\"lifetimeReceivedSponsorshipValues\":{\"nodes\": [{\"amountInCents\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"location\":\"x\"" + "," + "\"login\":\"x\"" + ","
            + "\"mannequins\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"memberStatuses\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCanForkPrivateRepositories\":true" + ","
            + "\"membersWithRole\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"monthlyEstimatedSponsorsIncomeInCents\":1" + "," + "\"name\":\"x\"" + ","
            + "\"newTeamResourcePath\":\"x\"" + "," + "\"newTeamUrl\":\"x\"" + ","
            + "\"notificationDeliveryRestrictionEnabledSetting\":\"DISABLED\"" + ","
            + "\"organizationBillingEmail\":\"x\"" + ","
            + "\"organizationCopilotCodeReviewPolicy\":{\"configuredState\": \"DISABLED\"}" + ","
            + "\"packages\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pendingMembers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pinnableItems\":{\"nodes\": [{\"__typename\": \"Gist\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pinnedIssueFields\":{\"nodes\": [{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pinnedItems\":{\"nodes\": [{\"__typename\": \"Gist\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pinnedItemsRemaining\":1" + ","
            + "\"planningStatuses\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"project\":{\"closed\": true}" + "," + "\"projectV2\":{\"closed\": true}" + ","
            + "\"projects\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectsResourcePath\":\"x\"" + "," + "\"projectsUrl\":\"x\"" + ","
            + "\"projectsV2\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"recentProjects\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + ","
            + "\"repositoryCustomProperties\":{\"nodes\": [{\"allowedValues\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositoryCustomProperty\":{\"allowedValues\": [\"x\"]}" + ","
            + "\"repositoryDiscussionComments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositoryDiscussions\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositoryMigrations\":{\"nodes\": [{\"continueOnError\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"requiresTwoFactorAuthentication\":true" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"ruleset\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"rulesets\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"samlIdentityProvider\":{\"digestMethod\": \"x\"}" + ","
            + "\"sponsoring\":{\"nodes\": [{\"__typename\": \"Organization\", \"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsors\":{\"nodes\": [{\"__typename\": \"Organization\", \"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsorsActivities\":{\"nodes\": [{\"action\": \"CANCELLED_SPONSORSHIP\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"sponsorsListing\":{\"billingCountryOrRegion\": \"x\"}" + ","
            + "\"sponsorshipForViewerAsSponsor\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"sponsorshipForViewerAsSponsorable\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"sponsorshipNewsletters\":{\"nodes\": [{\"body\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsorshipsAsMaintainer\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsorshipsAsSponsor\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"team\":{\"avatarUrl\": \"x\"}" + ","
            + "\"teams\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"teamsResourcePath\":\"x\"" + "," + "\"teamsUrl\":\"x\"" + ","
            + "\"totalSponsorshipAmountAsSponsorInCents\":1" + "," + "\"twitterUsername\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "," + "\"viewerCanAdminister\":true"
            + "," + "\"viewerCanChangePinnedItems\":true" + "," + "\"viewerCanCreateProjects\":true" + ","
            + "\"viewerCanCreateRepositories\":true" + "," + "\"viewerCanCreateTeams\":true" + ","
            + "\"viewerCanSponsor\":true" + "," + "\"viewerIsAMember\":true" + "," + "\"viewerIsFollowing\":true" + ","
            + "\"viewerIsSponsoring\":true" + "," + "\"webCommitSignoffRequired\":true" + "," + "\"websiteUrl\":\"x\""
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitHubOrganizationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.announcementBanner(GitHubAnnouncementBannerSelector::createdAt));
        values.add(selector.anyPinnableItems(GitHubOrganizationAnyPinnableItemsFilterBuilder.builder()
                .type(GitHubPinnableItemType.GIST)
                .build()));
        values.add(selector.archivedAt());
        values.add(selector.auditLog(
                Paging.first(1),
                GitHubOrganizationAuditLogFilterBuilder.builder()
                        .orderBy(GitHubAuditLogOrderBuilder.builder().build())
                        .query("x")
                        .build(),
                child -> child.on(
                        GitHubMembersCanDeleteReposClearAuditEntrySelector.class,
                        GitHubMembersCanDeleteReposClearAuditEntrySelector::enterpriseResourcePath)));
        values.add(selector.avatarUrl(
                GitHubOrganizationAvatarUrlFilterBuilder.builder().size(1).build()));
        values.add(selector.copilotCodeReviewRunnerConfiguration(
                GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector::allowRepositoryCustomization));
        values.add(selector.copilotCodeReviewSettings(
                GitHubOrganizationCopilotCodeReviewSettingsSelector::availableReviewEfforts));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.description());
        values.add(selector.descriptionHTML());
        values.add(selector.domains(
                Paging.first(1),
                GitHubOrganizationDomainsFilterBuilder.builder()
                        .isApproved(true)
                        .isVerified(true)
                        .orderBy(GitHubVerifiableDomainOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubVerifiableDomainOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubVerifiableDomainSelector::createdAt));
        values.add(selector.email());
        values.add(selector.enterpriseOwners(
                Paging.first(1),
                GitHubOrganizationEnterpriseOwnersFilterBuilder.builder()
                        .orderBy(GitHubOrgEnterpriseOwnerOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrgEnterpriseOwnerOrderField.LOGIN)
                                .build())
                        .organizationRole(GitHubRoleInOrganization.DIRECT_MEMBER)
                        .query("x")
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.estimatedNextSponsorsPayoutInCents());
        values.add(selector.hasSponsorsListing());
        values.add(selector.id());
        values.add(selector.innersourceVulnerabilities(
                Paging.first(1),
                GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder.builder()
                        .ecosystem(GitHubSecurityAdvisoryEcosystem.ACTIONS)
                        .orderBy(GitHubSecurityVulnerabilityOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSecurityVulnerabilityOrderField.UPDATED_AT)
                                .build())
                        .packageValue("x")
                        .severities(List.of(GitHubSecurityAdvisorySeverity.CRITICAL))
                        .build(),
                GitHubSecurityVulnerabilitySelector::severity));
        values.add(selector.interactionAbility(GitHubRepositoryInteractionAbilitySelector::expiresAt));
        values.add(selector.ipAllowListEnabledSetting());
        values.add(selector.ipAllowListEntries(
                Paging.first(1),
                GitHubOrganizationIpAllowListEntriesFilterBuilder.builder()
                        .orderBy(GitHubIpAllowListEntryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIpAllowListEntryOrderField.ALLOW_LIST_VALUE)
                                .build())
                        .build(),
                GitHubIpAllowListEntrySelector::allowListValue));
        values.add(selector.ipAllowListForInstalledAppsEnabledSetting());
        values.add(selector.isSponsoredBy("x"));
        values.add(selector.isSponsoringViewer());
        values.add(selector.isVerified());
        values.add(selector.issueFields(
                Paging.first(1),
                GitHubOrganizationIssueFieldsFilterBuilder.builder()
                        .orderBy(GitHubIssueFieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueFieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.issueTypes(
                Paging.first(1),
                GitHubOrganizationIssueTypesFilterBuilder.builder()
                        .orderBy(GitHubIssueTypeOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueTypeOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubIssueTypeSelector::color));
        values.add(selector.itemShowcase(GitHubProfileItemShowcaseSelector::hasPinnedItems));
        values.add(selector.lifetimeReceivedSponsorshipValues(
                Paging.first(1),
                GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                        .orderBy(GitHubSponsorAndLifetimeValueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorAndLifetimeValueOrderField.LIFETIME_VALUE)
                                .build())
                        .build(),
                GitHubSponsorAndLifetimeValueSelector::amountInCents));
        values.add(selector.location());
        values.add(selector.login());
        values.add(selector.mannequins(
                Paging.first(1),
                GitHubOrganizationMannequinsFilterBuilder.builder()
                        .login("x")
                        .orderBy(GitHubMannequinOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubMannequinOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubMannequinSelector::avatarUrl));
        values.add(selector.memberStatuses(
                Paging.first(1),
                GitHubOrganizationMemberStatusesFilterBuilder.builder()
                        .orderBy(GitHubUserStatusOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubUserStatusOrderField.UPDATED_AT)
                                .build())
                        .build(),
                GitHubUserStatusSelector::createdAt));
        values.add(selector.membersCanForkPrivateRepositories());
        values.add(selector.membersWithRole(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.monthlyEstimatedSponsorsIncomeInCents());
        values.add(selector.name());
        values.add(selector.newTeamResourcePath());
        values.add(selector.newTeamUrl());
        values.add(selector.notificationDeliveryRestrictionEnabledSetting());
        values.add(selector.organizationBillingEmail());
        values.add(selector.organizationCopilotCodeReviewPolicy(
                GitHubOrganizationCopilotCodeReviewPolicySelector::configuredState));
        values.add(selector.packages(
                Paging.first(1),
                GitHubOrganizationPackagesFilterBuilder.builder()
                        .names(List.of("x"))
                        .orderBy(GitHubPackageOrderBuilder.builder().build())
                        .packageType(GitHubPackageType.DEBIAN)
                        .repositoryId("x")
                        .build(),
                GitHubPackageSelector::id));
        values.add(selector.pendingMembers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.pinnableItems(
                Paging.first(1),
                GitHubOrganizationPinnableItemsFilterBuilder.builder()
                        .types(List.of(GitHubPinnableItemType.GIST))
                        .build(),
                child -> child.on(GitHubGistSelector.class, GitHubGistSelector::createdAt)));
        values.add(selector.pinnedIssueFields(
                Paging.first(1),
                GitHubOrganizationPinnedIssueFieldsFilterBuilder.builder()
                        .orderBy(GitHubPinnedIssueFieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubPinnedIssueFieldOrderField.POSITION)
                                .build())
                        .build(),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.pinnedItems(
                Paging.first(1),
                GitHubOrganizationPinnedItemsFilterBuilder.builder()
                        .types(List.of(GitHubPinnableItemType.GIST))
                        .build(),
                child -> child.on(GitHubGistSelector.class, GitHubGistSelector::createdAt)));
        values.add(selector.pinnedItemsRemaining());
        values.add(selector.planningStatuses(Paging.first(1), GitHubPlanningStatusSelector::id));
        values.add(selector.project(1, GitHubProjectSelector::closed));
        values.add(selector.projectV2(1, GitHubProjectV2Selector::closed));
        values.add(selector.projects(
                Paging.first(1),
                GitHubOrganizationProjectsFilterBuilder.builder()
                        .orderBy(GitHubProjectOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectOrderField.CREATED_AT)
                                .build())
                        .search("x")
                        .states(List.of(GitHubProjectState.CLOSED))
                        .build(),
                GitHubProjectSelector::closed));
        values.add(selector.projectsResourcePath());
        values.add(selector.projectsUrl());
        values.add(selector.projectsV2(
                Paging.first(1),
                GitHubOrganizationProjectsV2FilterBuilder.builder()
                        .minPermissionLevel(GitHubProjectV2PermissionLevel.ADMIN)
                        .orderBy(GitHubProjectV2OrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2OrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubProjectV2Selector::closed));
        values.add(selector.recentProjects(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.repositories(
                Paging.first(1),
                GitHubOrganizationRepositoriesFilterBuilder.builder()
                        .affiliations(List.of(GitHubRepositoryAffiliation.COLLABORATOR))
                        .hasIssuesEnabled(true)
                        .isArchived(true)
                        .isFork(true)
                        .isLocked(true)
                        .orderBy(GitHubRepositoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryOrderField.CREATED_AT)
                                .build())
                        .ownerAffiliations(List.of(GitHubRepositoryAffiliation.COLLABORATOR))
                        .privacy(GitHubRepositoryPrivacy.PRIVATE)
                        .visibility(GitHubRepositoryVisibility.INTERNAL)
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repository(
                "x",
                GitHubOrganizationRepositoryFilterBuilder.builder()
                        .followRenames(true)
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoryCustomProperties(
                Paging.first(1), GitHubRepositoryCustomPropertySelector::allowedValues));
        values.add(selector.repositoryCustomProperty("x", GitHubRepositoryCustomPropertySelector::allowedValues));
        values.add(selector.repositoryDiscussionComments(
                Paging.first(1),
                GitHubOrganizationRepositoryDiscussionCommentsFilterBuilder.builder()
                        .onlyAnswers(true)
                        .repositoryId("x")
                        .build(),
                GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.repositoryDiscussions(
                Paging.first(1),
                GitHubOrganizationRepositoryDiscussionsFilterBuilder.builder()
                        .answered(true)
                        .orderBy(GitHubDiscussionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubDiscussionOrderField.CREATED_AT)
                                .build())
                        .repositoryId("x")
                        .states(List.of(GitHubDiscussionState.CLOSED))
                        .build(),
                GitHubDiscussionSelector::activeLockReason));
        values.add(selector.repositoryMigrations(
                Paging.first(1),
                GitHubOrganizationRepositoryMigrationsFilterBuilder.builder()
                        .orderBy(GitHubRepositoryMigrationOrderBuilder.builder()
                                .direction(GitHubRepositoryMigrationOrderDirection.ASC)
                                .field(GitHubRepositoryMigrationOrderField.CREATED_AT)
                                .build())
                        .repositoryName("x")
                        .state(GitHubMigrationState.FAILED)
                        .build(),
                GitHubRepositoryMigrationSelector::continueOnError));
        values.add(selector.requiresTwoFactorAuthentication());
        values.add(selector.resourcePath());
        values.add(selector.ruleset(
                1,
                GitHubOrganizationRulesetFilterBuilder.builder()
                        .includeParents(true)
                        .build(),
                GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.rulesets(
                Paging.first(1),
                GitHubOrganizationRulesetsFilterBuilder.builder()
                        .includeParents(true)
                        .targets(List.of(GitHubRepositoryRulesetTarget.BRANCH))
                        .build(),
                GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.samlIdentityProvider(GitHubOrganizationIdentityProviderSelector::digestMethod));
        values.add(selector.sponsoring(
                Paging.first(1),
                GitHubOrganizationSponsoringFilterBuilder.builder()
                        .orderBy(GitHubSponsorOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorOrderField.LOGIN)
                                .build())
                        .build(),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsors(
                Paging.first(1),
                GitHubOrganizationSponsorsFilterBuilder.builder()
                        .orderBy(GitHubSponsorOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorOrderField.LOGIN)
                                .build())
                        .tierId("x")
                        .build(),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsorsActivities(
                Paging.first(1),
                GitHubOrganizationSponsorsActivitiesFilterBuilder.builder()
                        .actions(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP))
                        .includeAsSponsor(true)
                        .includePrivate(true)
                        .orderBy(GitHubSponsorsActivityOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorsActivityOrderField.TIMESTAMP)
                                .build())
                        .period(GitHubSponsorsActivityPeriod.ALL)
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .until(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitHubSponsorsActivitySelector::action));
        values.add(selector.sponsorsListing(GitHubSponsorsListingSelector::billingCountryOrRegion));
        values.add(selector.sponsorshipForViewerAsSponsor(
                GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder.builder()
                        .activeOnly(true)
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipForViewerAsSponsorable(
                GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                        .activeOnly(true)
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipNewsletters(
                Paging.first(1),
                GitHubOrganizationSponsorshipNewslettersFilterBuilder.builder()
                        .orderBy(GitHubSponsorshipNewsletterOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipNewsletterOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipNewsletterSelector::body));
        values.add(selector.sponsorshipsAsMaintainer(
                Paging.first(1),
                GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder.builder()
                        .activeOnly(true)
                        .includePrivate(true)
                        .orderBy(GitHubSponsorshipOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipsAsSponsor(
                Paging.first(1),
                GitHubOrganizationSponsorshipsAsSponsorFilterBuilder.builder()
                        .activeOnly(true)
                        .maintainerLogins(List.of("x"))
                        .orderBy(GitHubSponsorshipOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.team("x", GitHubTeamSelector::avatarUrl));
        values.add(selector.teams(
                Paging.first(1),
                GitHubOrganizationTeamsFilterBuilder.builder()
                        .ldapMapped(true)
                        .notificationSetting(GitHubTeamNotificationSetting.NOTIFICATIONS_DISABLED)
                        .orderBy(GitHubTeamOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubTeamOrderField.NAME)
                                .build())
                        .privacy(GitHubTeamPrivacy.SECRET)
                        .query("x")
                        .role(GitHubTeamRole.ADMIN)
                        .rootTeamsOnly(true)
                        .userLogins(List.of("x"))
                        .build(),
                GitHubTeamSelector::avatarUrl));
        values.add(selector.teamsResourcePath());
        values.add(selector.teamsUrl());
        values.add(selector.totalSponsorshipAmountAsSponsorInCents(
                GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sponsorableLogins(List.of("x"))
                        .until(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build()));
        values.add(selector.twitterUsername());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.viewerCanAdminister());
        values.add(selector.viewerCanChangePinnedItems());
        values.add(selector.viewerCanCreateProjects());
        values.add(selector.viewerCanCreateRepositories());
        values.add(selector.viewerCanCreateTeams());
        values.add(selector.viewerCanSponsor());
        values.add(selector.viewerIsAMember());
        values.add(selector.viewerIsFollowing());
        values.add(selector.viewerIsSponsoring());
        values.add(selector.webCommitSignoffRequired());
        values.add(selector.websiteUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubOrganizationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.anyPinnableItems());
        values.add(selector.auditLog(
                Paging.first(1),
                child -> child.on(
                        GitHubMembersCanDeleteReposClearAuditEntrySelector.class,
                        GitHubMembersCanDeleteReposClearAuditEntrySelector::enterpriseResourcePath)));
        values.add(selector.avatarUrl());
        values.add(selector.domains(Paging.first(1), GitHubVerifiableDomainSelector::createdAt));
        values.add(selector.enterpriseOwners(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.innersourceVulnerabilities(Paging.first(1), GitHubSecurityVulnerabilitySelector::severity));
        values.add(selector.ipAllowListEntries(Paging.first(1), GitHubIpAllowListEntrySelector::allowListValue));
        values.add(selector.issueFields(
                Paging.first(1),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.issueTypes(Paging.first(1), GitHubIssueTypeSelector::color));
        values.add(selector.lifetimeReceivedSponsorshipValues(
                Paging.first(1), GitHubSponsorAndLifetimeValueSelector::amountInCents));
        values.add(selector.mannequins(Paging.first(1), GitHubMannequinSelector::avatarUrl));
        values.add(selector.memberStatuses(Paging.first(1), GitHubUserStatusSelector::createdAt));
        values.add(selector.packages(Paging.first(1), GitHubPackageSelector::id));
        values.add(selector.pinnableItems(
                Paging.first(1), child -> child.on(GitHubGistSelector.class, GitHubGistSelector::createdAt)));
        values.add(selector.pinnedIssueFields(
                Paging.first(1),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.pinnedItems(
                Paging.first(1), child -> child.on(GitHubGistSelector.class, GitHubGistSelector::createdAt)));
        values.add(selector.projects(Paging.first(1), GitHubProjectSelector::closed));
        values.add(selector.projectsV2(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.repositories(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repository("x", GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoryDiscussionComments(
                Paging.first(1), GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.repositoryDiscussions(Paging.first(1), GitHubDiscussionSelector::activeLockReason));
        values.add(selector.repositoryMigrations(Paging.first(1), GitHubRepositoryMigrationSelector::continueOnError));
        values.add(selector.ruleset(1, GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.rulesets(Paging.first(1), GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.sponsoring(
                Paging.first(1),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsors(
                Paging.first(1),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsorsActivities(Paging.first(1), GitHubSponsorsActivitySelector::action));
        values.add(selector.sponsorshipForViewerAsSponsor(GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipForViewerAsSponsorable(GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipNewsletters(Paging.first(1), GitHubSponsorshipNewsletterSelector::body));
        values.add(selector.sponsorshipsAsMaintainer(Paging.first(1), GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipsAsSponsor(Paging.first(1), GitHubSponsorshipSelector::createdAt));
        values.add(selector.teams(Paging.first(1), GitHubTeamSelector::avatarUrl));
        values.add(selector.totalSponsorshipAmountAsSponsorInCents());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubOrganizationSelectorImpl::new, GitHubOrganizationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        List.of(GitHubCopilotCodeReviewEffortLevel.ADAPTIVE),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        1,
                        true,
                        "x",
                        new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitHubIpAllowListEnabledSettingValue.DISABLED,
                        new Connection<>(List.of("x"), false, null),
                        GitHubIpAllowListForInstalledAppsEnabledSettingValue.DISABLED,
                        true,
                        true,
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubIssueTypeColor.BLUE), false, null),
                        true,
                        new Connection<>(List.of(1), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        1,
                        "x",
                        "x",
                        "x",
                        GitHubNotificationRestrictionSettingValue.DISABLED,
                        "x",
                        GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(List.of("x")), false, null),
                        List.of("x"),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubOrganizationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationSelectorImpl::new,
                GitHubOrganizationSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubIssueTypeColor.BLUE), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1);
    }
}
