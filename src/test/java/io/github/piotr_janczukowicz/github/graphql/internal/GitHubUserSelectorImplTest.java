package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotEndpointsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFiltersBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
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
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPublicKeySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryContributionType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionAbilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSavedReplyOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSavedReplyOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSavedReplySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSocialAccountSelector;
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
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserAnyPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContributionsCollectionFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEnterprisesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserGistsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserHovercardFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueTypesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPackagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnedIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnedItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoriesContributedToFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryDiscussionCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSavedRepliesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsoringFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorsActivitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipForViewerAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipNewslettersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipsAsMaintainerFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipsAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStarredRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserTopRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserViewType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserWatchingFilterBuilder;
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
class GitHubUserSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"anyPinnableItems\":true" + "," + "\"avatarUrl\":\"x\"" + ","
            + "\"bio\":\"x\"" + "," + "\"bioHTML\":\"x\"" + ","
            + "\"canReceiveOrganizationEmailsWhenNotificationsRestricted\":true" + ","
            + "\"commitComments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"company\":\"x\"" + "," + "\"companyHTML\":\"x\"" + ","
            + "\"contributionsCollection\":{\"contributionYears\": [1]}" + "," + "\"copilotEndpoints\":{\"api\": \"x\"}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"email\":\"x\"" + ","
            + "\"enterprises\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"estimatedNextSponsorsPayoutInCents\":1" + ","
            + "\"followers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"following\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"gist\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"gistComments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"gists\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"hasSponsorsListing\":true" + "," + "\"hovercard\":{\"contexts\": [{\"message\": \"x\"}]}" + ","
            + "\"id\":\"x\"" + "," + "\"interactionAbility\":{\"expiresAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"isBountyHunter\":true" + "," + "\"isCampusExpert\":true" + "," + "\"isDeveloperProgramMember\":true"
            + "," + "\"isEmployee\":true" + "," + "\"isFollowingViewer\":true" + "," + "\"isGitHubStar\":true" + ","
            + "\"isHireable\":true" + "," + "\"isSiteAdmin\":true" + "," + "\"isSponsoredBy\":true" + ","
            + "\"isSponsoringViewer\":true" + "," + "\"isViewer\":true" + ","
            + "\"issueComments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"issueFields\":{\"nodes\": [{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"issueTypes\":{\"nodes\": [{\"color\": \"BLUE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"issues\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"itemShowcase\":{\"hasPinnedItems\": true}" + ","
            + "\"lifetimeReceivedSponsorshipValues\":{\"nodes\": [{\"amountInCents\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"lists\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"location\":\"x\"" + "," + "\"login\":\"x\"" + "," + "\"monthlyEstimatedSponsorsIncomeInCents\":1"
            + "," + "\"name\":\"x\"" + "," + "\"organization\":{\"anyPinnableItems\": true}" + ","
            + "\"organizationVerifiedDomainEmails\":[\"x\"]" + ","
            + "\"organizations\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"packages\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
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
            + "," + "\"pronouns\":\"x\"" + ","
            + "\"publicKeys\":{\"nodes\": [{\"accessedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pullRequests\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"recentProjects\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositoriesContributedTo\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + ","
            + "\"repositoryDiscussionComments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositoryDiscussions\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"resourcePath\":\"x\"" + ","
            + "\"savedReplies\":{\"nodes\": [{\"body\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"socialAccounts\":{\"nodes\": [{\"displayName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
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
            + ","
            + "\"starredRepositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"status\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"suggestedListNames\":[{\"id\": \"x\"}]" + ","
            + "\"topRepositories\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"totalSponsorshipAmountAsSponsorInCents\":1" + "," + "\"twitterUsername\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "," + "\"userViewType\":\"PRIVATE\""
            + "," + "\"viewerCanChangePinnedItems\":true" + "," + "\"viewerCanCreateProjects\":true" + ","
            + "\"viewerCanFollow\":true" + "," + "\"viewerCanSponsor\":true" + ","
            + "\"viewerCopilotAgentCreatesChannel\":\"x\"" + "," + "\"viewerCopilotAgentLogUpdatesChannel\":\"x\"" + ","
            + "\"viewerCopilotAgentTaskUpdatesChannel\":\"x\"" + "," + "\"viewerCopilotAgentUpdatesChannel\":\"x\""
            + "," + "\"viewerIsFollowing\":true" + "," + "\"viewerIsSponsoring\":true" + ","
            + "\"watching\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"websiteUrl\":\"x\"" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitHubUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.anyPinnableItems(GitHubUserAnyPinnableItemsFilterBuilder.builder()
                .type(GitHubPinnableItemType.GIST)
                .build()));
        values.add(selector.avatarUrl(
                GitHubUserAvatarUrlFilterBuilder.builder().size(1).build()));
        values.add(selector.bio());
        values.add(selector.bioHTML());
        values.add(selector.canReceiveOrganizationEmailsWhenNotificationsRestricted("x"));
        values.add(selector.commitComments(Paging.first(1), GitHubCommitCommentSelector::authorAssociation));
        values.add(selector.company());
        values.add(selector.companyHTML());
        values.add(selector.contributionsCollection(
                GitHubUserContributionsCollectionFilterBuilder.builder()
                        .from(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .organizationID("x")
                        .to(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitHubContributionsCollectionSelector::contributionYears));
        values.add(selector.copilotEndpoints(GitHubCopilotEndpointsSelector::api));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.email());
        values.add(selector.enterprises(
                Paging.first(1),
                GitHubUserEnterprisesFilterBuilder.builder()
                        .membershipType(GitHubEnterpriseMembershipType.ADMIN)
                        .orderBy(GitHubEnterpriseOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnterpriseOrderField.NAME)
                                .build())
                        .build(),
                GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.estimatedNextSponsorsPayoutInCents());
        values.add(selector.followers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.following(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.gist("x", GitHubGistSelector::createdAt));
        values.add(selector.gistComments(Paging.first(1), GitHubGistCommentSelector::authorAssociation));
        values.add(selector.gists(
                Paging.first(1),
                GitHubUserGistsFilterBuilder.builder()
                        .orderBy(GitHubGistOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubGistOrderField.CREATED_AT)
                                .build())
                        .privacy(GitHubGistPrivacy.ALL)
                        .build(),
                GitHubGistSelector::createdAt));
        values.add(selector.hasSponsorsListing());
        values.add(selector.hovercard(
                GitHubUserHovercardFilterBuilder.builder().primarySubjectId("x").build(),
                child -> child.contexts(GitHubHovercardContextSelector::message)));
        values.add(selector.id());
        values.add(selector.interactionAbility(GitHubRepositoryInteractionAbilitySelector::expiresAt));
        values.add(selector.isBountyHunter());
        values.add(selector.isCampusExpert());
        values.add(selector.isDeveloperProgramMember());
        values.add(selector.isEmployee());
        values.add(selector.isFollowingViewer());
        values.add(selector.isGitHubStar());
        values.add(selector.isHireable());
        values.add(selector.isSiteAdmin());
        values.add(selector.isSponsoredBy("x"));
        values.add(selector.isSponsoringViewer());
        values.add(selector.isViewer());
        values.add(selector.issueComments(
                Paging.first(1),
                GitHubUserIssueCommentsFilterBuilder.builder()
                        .orderBy(GitHubIssueCommentOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueCommentOrderField.UPDATED_AT)
                                .build())
                        .build(),
                GitHubIssueCommentSelector::authorAssociation));
        values.add(selector.issueFields(
                Paging.first(1),
                GitHubUserIssueFieldsFilterBuilder.builder()
                        .orderBy(GitHubIssueFieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueFieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.issueTypes(
                Paging.first(1),
                GitHubUserIssueTypesFilterBuilder.builder()
                        .orderBy(GitHubIssueTypeOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueTypeOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubIssueTypeSelector::color));
        values.add(selector.issues(
                Paging.first(1),
                GitHubUserIssuesFilterBuilder.builder()
                        .filterBy(GitHubIssueFiltersBuilder.builder().build())
                        .labels(List.of("x"))
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .states(List.of(GitHubIssueState.CLOSED))
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.itemShowcase(GitHubProfileItemShowcaseSelector::hasPinnedItems));
        values.add(selector.lifetimeReceivedSponsorshipValues(
                Paging.first(1),
                GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                        .orderBy(GitHubSponsorAndLifetimeValueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorAndLifetimeValueOrderField.LIFETIME_VALUE)
                                .build())
                        .build(),
                GitHubSponsorAndLifetimeValueSelector::amountInCents));
        values.add(selector.lists(Paging.first(1), GitHubUserListSelector::createdAt));
        values.add(selector.location());
        values.add(selector.login());
        values.add(selector.monthlyEstimatedSponsorsIncomeInCents());
        values.add(selector.name());
        values.add(selector.organization("x", GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.organizationVerifiedDomainEmails("x"));
        values.add(selector.organizations(
                Paging.first(1),
                GitHubUserOrganizationsFilterBuilder.builder()
                        .orderBy(GitHubOrganizationOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubOrganizationOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.packages(
                Paging.first(1),
                GitHubUserPackagesFilterBuilder.builder()
                        .names(List.of("x"))
                        .orderBy(GitHubPackageOrderBuilder.builder().build())
                        .packageType(GitHubPackageType.DEBIAN)
                        .repositoryId("x")
                        .build(),
                GitHubPackageSelector::id));
        values.add(selector.pinnableItems(
                Paging.first(1),
                GitHubUserPinnableItemsFilterBuilder.builder()
                        .types(List.of(GitHubPinnableItemType.GIST))
                        .build(),
                child -> child.on(GitHubGistSelector.class, GitHubGistSelector::createdAt)));
        values.add(selector.pinnedIssueFields(
                Paging.first(1),
                GitHubUserPinnedIssueFieldsFilterBuilder.builder()
                        .orderBy(GitHubPinnedIssueFieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubPinnedIssueFieldOrderField.POSITION)
                                .build())
                        .build(),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.pinnedItems(
                Paging.first(1),
                GitHubUserPinnedItemsFilterBuilder.builder()
                        .types(List.of(GitHubPinnableItemType.GIST))
                        .build(),
                child -> child.on(GitHubGistSelector.class, GitHubGistSelector::createdAt)));
        values.add(selector.pinnedItemsRemaining());
        values.add(selector.planningStatuses(Paging.first(1), GitHubPlanningStatusSelector::id));
        values.add(selector.project(1, GitHubProjectSelector::closed));
        values.add(selector.projectV2(1, GitHubProjectV2Selector::closed));
        values.add(selector.projects(
                Paging.first(1),
                GitHubUserProjectsFilterBuilder.builder()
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
                GitHubUserProjectsV2FilterBuilder.builder()
                        .minPermissionLevel(GitHubProjectV2PermissionLevel.ADMIN)
                        .orderBy(GitHubProjectV2OrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2OrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubProjectV2Selector::closed));
        values.add(selector.pronouns());
        values.add(selector.publicKeys(Paging.first(1), GitHubPublicKeySelector::accessedAt));
        values.add(selector.pullRequests(
                Paging.first(1),
                GitHubUserPullRequestsFilterBuilder.builder()
                        .baseRefName("x")
                        .headRefName("x")
                        .labels(List.of("x"))
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .states(List.of(GitHubPullRequestState.CLOSED))
                        .build(),
                GitHubPullRequestSelector::activeLockReason));
        values.add(selector.recentProjects(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.repositories(
                Paging.first(1),
                GitHubUserRepositoriesFilterBuilder.builder()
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
        values.add(selector.repositoriesContributedTo(
                Paging.first(1),
                GitHubUserRepositoriesContributedToFilterBuilder.builder()
                        .contributionTypes(List.of(GitHubRepositoryContributionType.COMMIT))
                        .hasIssues(true)
                        .includeUserRepositories(true)
                        .isLocked(true)
                        .orderBy(GitHubRepositoryOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryOrderField.CREATED_AT)
                                .build())
                        .privacy(GitHubRepositoryPrivacy.PRIVATE)
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repository(
                "x",
                GitHubUserRepositoryFilterBuilder.builder().followRenames(true).build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoryDiscussionComments(
                Paging.first(1),
                GitHubUserRepositoryDiscussionCommentsFilterBuilder.builder()
                        .onlyAnswers(true)
                        .repositoryId("x")
                        .build(),
                GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.repositoryDiscussions(
                Paging.first(1),
                GitHubUserRepositoryDiscussionsFilterBuilder.builder()
                        .answered(true)
                        .orderBy(GitHubDiscussionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubDiscussionOrderField.CREATED_AT)
                                .build())
                        .repositoryId("x")
                        .states(List.of(GitHubDiscussionState.CLOSED))
                        .build(),
                GitHubDiscussionSelector::activeLockReason));
        values.add(selector.resourcePath());
        values.add(selector.savedReplies(
                Paging.first(1),
                GitHubUserSavedRepliesFilterBuilder.builder()
                        .orderBy(GitHubSavedReplyOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSavedReplyOrderField.UPDATED_AT)
                                .build())
                        .build(),
                GitHubSavedReplySelector::body));
        values.add(selector.socialAccounts(Paging.first(1), GitHubSocialAccountSelector::displayName));
        values.add(selector.sponsoring(
                Paging.first(1),
                GitHubUserSponsoringFilterBuilder.builder()
                        .orderBy(GitHubSponsorOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorOrderField.LOGIN)
                                .build())
                        .build(),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsors(
                Paging.first(1),
                GitHubUserSponsorsFilterBuilder.builder()
                        .orderBy(GitHubSponsorOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorOrderField.LOGIN)
                                .build())
                        .tierId("x")
                        .build(),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsorsActivities(
                Paging.first(1),
                GitHubUserSponsorsActivitiesFilterBuilder.builder()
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
                GitHubUserSponsorshipForViewerAsSponsorFilterBuilder.builder()
                        .activeOnly(true)
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipForViewerAsSponsorable(
                GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                        .activeOnly(true)
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipNewsletters(
                Paging.first(1),
                GitHubUserSponsorshipNewslettersFilterBuilder.builder()
                        .orderBy(GitHubSponsorshipNewsletterOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipNewsletterOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipNewsletterSelector::body));
        values.add(selector.sponsorshipsAsMaintainer(
                Paging.first(1),
                GitHubUserSponsorshipsAsMaintainerFilterBuilder.builder()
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
                GitHubUserSponsorshipsAsSponsorFilterBuilder.builder()
                        .activeOnly(true)
                        .maintainerLogins(List.of("x"))
                        .orderBy(GitHubSponsorshipOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.starredRepositories(
                Paging.first(1),
                GitHubUserStarredRepositoriesFilterBuilder.builder()
                        .orderBy(GitHubStarOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubStarOrderField.STARRED_AT)
                                .build())
                        .ownedByViewer(true)
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.status(GitHubUserStatusSelector::createdAt));
        values.add(selector.suggestedListNames(GitHubUserListSuggestionSelector::id));
        values.add(selector.topRepositories(
                GitHubRepositoryOrderBuilder.builder()
                        .direction(GitHubOrderDirection.ASC)
                        .field(GitHubRepositoryOrderField.CREATED_AT)
                        .build(),
                Paging.first(1),
                GitHubUserTopRepositoriesFilterBuilder.builder()
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.totalSponsorshipAmountAsSponsorInCents(
                GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sponsorableLogins(List.of("x"))
                        .until(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build()));
        values.add(selector.twitterUsername());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.userViewType());
        values.add(selector.viewerCanChangePinnedItems());
        values.add(selector.viewerCanCreateProjects());
        values.add(selector.viewerCanFollow());
        values.add(selector.viewerCanSponsor());
        values.add(selector.viewerCopilotAgentCreatesChannel());
        values.add(selector.viewerCopilotAgentLogUpdatesChannel());
        values.add(selector.viewerCopilotAgentTaskUpdatesChannel());
        values.add(selector.viewerCopilotAgentUpdatesChannel());
        values.add(selector.viewerIsFollowing());
        values.add(selector.viewerIsSponsoring());
        values.add(selector.watching(
                Paging.first(1),
                GitHubUserWatchingFilterBuilder.builder()
                        .affiliations(List.of(GitHubRepositoryAffiliation.COLLABORATOR))
                        .hasIssuesEnabled(true)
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
        values.add(selector.websiteUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.anyPinnableItems());
        values.add(selector.avatarUrl());
        values.add(selector.contributionsCollection(GitHubContributionsCollectionSelector::contributionYears));
        values.add(selector.enterprises(Paging.first(1), GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.gists(Paging.first(1), GitHubGistSelector::createdAt));
        values.add(selector.hovercard(child -> child.contexts(GitHubHovercardContextSelector::message)));
        values.add(selector.issueComments(Paging.first(1), GitHubIssueCommentSelector::authorAssociation));
        values.add(selector.issueFields(
                Paging.first(1),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.issueTypes(Paging.first(1), GitHubIssueTypeSelector::color));
        values.add(selector.issues(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.lifetimeReceivedSponsorshipValues(
                Paging.first(1), GitHubSponsorAndLifetimeValueSelector::amountInCents));
        values.add(selector.organizations(Paging.first(1), GitHubOrganizationSelector::anyPinnableItems));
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
        values.add(selector.pullRequests(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        values.add(selector.repositories(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoriesContributedTo(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repository("x", GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoryDiscussionComments(
                Paging.first(1), GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.repositoryDiscussions(Paging.first(1), GitHubDiscussionSelector::activeLockReason));
        values.add(selector.savedReplies(Paging.first(1), GitHubSavedReplySelector::body));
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
        values.add(selector.starredRepositories(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.topRepositories(
                GitHubRepositoryOrderBuilder.builder()
                        .direction(GitHubOrderDirection.ASC)
                        .field(GitHubRepositoryOrderField.CREATED_AT)
                        .build(),
                Paging.first(1),
                GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.totalSponsorshipAmountAsSponsorInCents());
        values.add(selector.watching(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubUserSelectorImpl::new, GitHubUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        "x",
                        "x",
                        List.of(1),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        List.of("x"),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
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
                        true,
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubIssueTypeColor.BLUE), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        true,
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        1,
                        "x",
                        true,
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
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
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        GitHubUserViewType.PRIVATE,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubUserSelectorImpl::new, GitHubUserSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        List.of(1),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of("x"),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubIssueTypeColor.BLUE), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null));
    }
}
