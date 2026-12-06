package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeOfConductSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCollaboratorAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContentWarningSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributingGuidelinesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphManifestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeployKeySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentPinnedFilterField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentsBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFundingLinkSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFundingPlatform;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFiltersBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTemplateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEnvironmentOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEnvironmentOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueFieldOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueFieldOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTemplateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAssignableUsersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersErrorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCollaboratorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryContactLinkSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDependencyGraphManifestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDiscussionCategoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryEnvironmentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryForksFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionAbilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssueTypesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLanguagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMentionableUsersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMergeQueueFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMilestonesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryObjectFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPackagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPinnedEnvironmentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPinnedIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPlanFeaturesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRefsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryReleasesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryShortDescriptionHTMLFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryStargazersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySuggestedActorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertDependencyScope;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubmoduleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubRepositorySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"allowUpdateBranch\":true" + ","
            + "\"archivedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"assignableUsers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"autoMergeAllowed\":true" + ","
            + "\"branchProtectionRules\":{\"nodes\": [{\"allowsDeletions\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"codeOfConduct\":{\"body\": \"x\"}" + "," + "\"codeowners\":{\"errors\": [{\"column\": 1}]}" + ","
            + "\"collaborators\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"commitComments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"contactLinks\":[{\"about\": \"x\"}]" + "," + "\"contributingGuidelines\":{\"body\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + ","
            + "\"defaultBranchRef\":{\"id\": \"x\"}" + "," + "\"deleteBranchOnMerge\":true" + ","
            + "\"dependencyGraphManifests\":{\"nodes\": [{\"blobPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"deployKeys\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"deployments\":{\"nodes\": [{\"commitOid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"description\":\"x\"" + "," + "\"descriptionHTML\":\"x\"" + ","
            + "\"discussion\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"discussionCategories\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"discussionCategory\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"discussions\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"diskUsage\":1" + "," + "\"environment\":{\"databaseId\": 1}" + ","
            + "\"environments\":{\"nodes\": [{\"databaseId\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"forkCount\":1" + "," + "\"forkingAllowed\":true" + ","
            + "\"forks\":{\"nodes\": [{\"allowUpdateBranch\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"fullDatabaseId\":\"1\"" + "," + "\"fundingLinks\":[{\"platform\": \"BUY_ME_A_COFFEE\"}]" + ","
            + "\"hasDiscussionsEnabled\":true" + "," + "\"hasIssuesEnabled\":true" + "," + "\"hasProjectsEnabled\":true"
            + "," + "\"hasPullRequestsEnabled\":true" + "," + "\"hasSponsorshipsEnabled\":true" + ","
            + "\"hasVulnerabilityAlertsEnabled\":true" + "," + "\"hasWikiEnabled\":true" + "," + "\"homepageUrl\":\"x\""
            + "," + "\"id\":\"x\"" + "," + "\"interactionAbility\":{\"expiresAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"isArchived\":true" + "," + "\"isBlankIssuesEnabled\":true" + "," + "\"isDisabled\":true" + ","
            + "\"isEmpty\":true" + "," + "\"isFork\":true" + "," + "\"isInOrganization\":true" + ","
            + "\"isLocked\":true" + "," + "\"isMirror\":true" + "," + "\"isPrivate\":true" + ","
            + "\"isSecurityPolicyEnabled\":true" + "," + "\"isTemplate\":true" + ","
            + "\"isUserConfigurationRepository\":true" + "," + "\"issue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"issueCreationPolicy\":\"ALL\"" + ","
            + "\"issueFields\":{\"nodes\": [{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"issueOrPullRequest\":{\"__typename\": \"Issue\", \"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"issueTemplates\":[{\"about\": \"x\"}]" + "," + "\"issueType\":{\"color\": \"BLUE\"}" + ","
            + "\"issueTypes\":{\"nodes\": [{\"color\": \"BLUE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"issues\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"label\":{\"color\": \"x\"}" + ","
            + "\"labels\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"languages\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"latestRelease\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"licenseInfo\":{\"body\": \"x\"}" + "," + "\"lockReason\":\"BILLING\"" + ","
            + "\"mentionableUsers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mergeCommitAllowed\":true" + "," + "\"mergeCommitMessage\":\"BLANK\"" + ","
            + "\"mergeCommitTitle\":\"MERGE_MESSAGE\"" + "," + "\"mergeQueue\":{\"id\": \"x\"}" + ","
            + "\"milestone\":{\"closed\": true}" + ","
            + "\"milestones\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mirrorUrl\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"nameWithOwner\":\"x\"" + ","
            + "\"object\":{\"abbreviatedOid\": \"x\"}" + "," + "\"openGraphImageUrl\":\"x\"" + ","
            + "\"owner\":{\"avatarUrl\": \"x\"}" + ","
            + "\"packages\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"parent\":{\"allowUpdateBranch\": true}" + ","
            + "\"pinnedDiscussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pinnedEnvironments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pinnedIssueFields\":{\"nodes\": [{\"__typename\": \"IssueFieldDate\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pinnedIssues\":{\"nodes\": [{\"databaseId\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"planFeatures\":{\"codeowners\": true}" + ","
            + "\"planningStatuses\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"primaryLanguage\":{\"color\": \"x\"}" + "," + "\"project\":{\"closed\": true}" + ","
            + "\"projectV2\":{\"closed\": true}" + ","
            + "\"projects\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectsResourcePath\":\"x\"" + "," + "\"projectsUrl\":\"x\"" + ","
            + "\"projectsV2\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"pullRequestCreationCapConfig\":{\"bypassedUsers\": {\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + "," + "\"pullRequestCreationPolicy\":\"ALL\"" + "," + "\"pullRequestTemplates\":[{\"body\": \"x\"}]" + ","
            + "\"pullRequests\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pushedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"rebaseMergeAllowed\":true" + ","
            + "\"recentProjects\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"ref\":{\"id\": \"x\"}" + ","
            + "\"refs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"release\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"releases\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repositoryCopilotCodeReviewSettings\":{\"availableReviewEfforts\": [\"ADAPTIVE\"]}" + ","
            + "\"repositoryCustomPropertyValue\":{\"propertyName\": \"x\"}" + ","
            + "\"repositoryCustomPropertyValues\":{\"nodes\": [{\"propertyName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"repositoryTopics\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"resourcePath\":\"x\"" + "," + "\"ruleset\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"rulesets\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"securityPolicyUrl\":\"x\"" + "," + "\"shortDescriptionHTML\":\"x\"" + ","
            + "\"squashMergeAllowed\":true" + "," + "\"squashMergeCommitMessage\":\"BLANK\"" + ","
            + "\"squashMergeCommitTitle\":\"COMMIT_OR_PR_TITLE\"" + "," + "\"squashPrTitleUsedAsDefault\":true" + ","
            + "\"sshUrl\":\"x\"" + "," + "\"stargazerCount\":1" + ","
            + "\"stargazers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"submodules\":{\"nodes\": [{\"branch\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"suggestedActors\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"tempCloneToken\":\"x\"" + "," + "\"templateRepository\":{\"allowUpdateBranch\": true}" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + ","
            + "\"usesCustomOpenGraphImage\":true" + "," + "\"viewerCanAdminister\":true" + ","
            + "\"viewerCanCreateIssues\":true" + "," + "\"viewerCanCreateProjects\":true" + ","
            + "\"viewerCanSeeIssueFields\":true" + "," + "\"viewerCanSubscribe\":true" + ","
            + "\"viewerCanUpdateTopics\":true" + "," + "\"viewerContentWarning\":{\"category\": \"x\"}" + ","
            + "\"viewerDefaultCommitEmail\":\"x\"" + "," + "\"viewerDefaultMergeMethod\":\"MERGE\"" + ","
            + "\"viewerHasStarred\":true" + "," + "\"viewerPermission\":\"ADMIN\"" + ","
            + "\"viewerPossibleCommitEmails\":[\"x\"]" + "," + "\"viewerSubscription\":\"IGNORED\"" + ","
            + "\"visibility\":\"INTERNAL\"" + ","
            + "\"vulnerabilityAlert\":{\"autoDismissedAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"vulnerabilityAlerts\":{\"nodes\": [{\"autoDismissedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"watchers\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"webCommitSignoffRequired\":true" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitHubRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowUpdateBranch());
        values.add(selector.archivedAt());
        values.add(selector.assignableUsers(
                Paging.first(1),
                GitHubRepositoryAssignableUsersFilterBuilder.builder()
                        .query("x")
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.autoMergeAllowed());
        values.add(
                selector.branchProtectionRules(Paging.first(1), GitHubBranchProtectionRuleSelector::allowsDeletions));
        values.add(selector.codeOfConduct(GitHubCodeOfConductSelector::body));
        values.add(selector.codeowners(
                GitHubRepositoryCodeownersFilterBuilder.builder().refName("x").build(),
                child -> child.errors(GitHubRepositoryCodeownersErrorSelector::column)));
        values.add(selector.collaborators(
                Paging.first(1),
                GitHubRepositoryCollaboratorsFilterBuilder.builder()
                        .affiliation(GitHubCollaboratorAffiliation.ALL)
                        .login("x")
                        .query("x")
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.commitComments(Paging.first(1), GitHubCommitCommentSelector::authorAssociation));
        values.add(selector.contactLinks(GitHubRepositoryContactLinkSelector::about));
        values.add(selector.contributingGuidelines(GitHubContributingGuidelinesSelector::body));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.defaultBranchRef(GitHubRefSelector::id));
        values.add(selector.deleteBranchOnMerge());
        values.add(selector.dependencyGraphManifests(
                Paging.first(1),
                GitHubRepositoryDependencyGraphManifestsFilterBuilder.builder()
                        .dependenciesAfter("x")
                        .dependenciesFirst(1)
                        .withDependencies(true)
                        .build(),
                GitHubDependencyGraphManifestSelector::blobPath));
        values.add(selector.deployKeys(Paging.first(1), GitHubDeployKeySelector::createdAt));
        values.add(selector.deployments(
                Paging.first(1),
                GitHubRepositoryDeploymentsFilterBuilder.builder()
                        .environments(List.of("x"))
                        .orderBy(GitHubDeploymentOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubDeploymentOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubDeploymentSelector::commitOid));
        values.add(selector.description());
        values.add(selector.descriptionHTML());
        values.add(selector.discussion(1, GitHubDiscussionSelector::activeLockReason));
        values.add(selector.discussionCategories(
                Paging.first(1),
                GitHubRepositoryDiscussionCategoriesFilterBuilder.builder()
                        .filterByAssignable(true)
                        .build(),
                GitHubDiscussionCategorySelector::createdAt));
        values.add(selector.discussionCategory("x", GitHubDiscussionCategorySelector::createdAt));
        values.add(selector.discussions(
                Paging.first(1),
                GitHubRepositoryDiscussionsFilterBuilder.builder()
                        .answered(true)
                        .categoryId("x")
                        .orderBy(GitHubDiscussionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubDiscussionOrderField.CREATED_AT)
                                .build())
                        .states(List.of(GitHubDiscussionState.CLOSED))
                        .build(),
                GitHubDiscussionSelector::activeLockReason));
        values.add(selector.diskUsage());
        values.add(selector.environment("x", GitHubEnvironmentSelector::databaseId));
        values.add(selector.environments(
                Paging.first(1),
                GitHubRepositoryEnvironmentsFilterBuilder.builder()
                        .names(List.of("x"))
                        .orderBy(GitHubEnvironmentsBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubEnvironmentOrderField.NAME)
                                .build())
                        .pinnedEnvironmentFilter(GitHubEnvironmentPinnedFilterField.ALL)
                        .build(),
                GitHubEnvironmentSelector::databaseId));
        values.add(selector.forkCount());
        values.add(selector.forkingAllowed());
        values.add(selector.forks(
                Paging.first(1),
                GitHubRepositoryForksFilterBuilder.builder()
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
        values.add(selector.fullDatabaseId());
        values.add(selector.fundingLinks(GitHubFundingLinkSelector::platform));
        values.add(selector.hasDiscussionsEnabled());
        values.add(selector.hasIssuesEnabled());
        values.add(selector.hasProjectsEnabled());
        values.add(selector.hasPullRequestsEnabled());
        values.add(selector.hasSponsorshipsEnabled());
        values.add(selector.hasVulnerabilityAlertsEnabled());
        values.add(selector.hasWikiEnabled());
        values.add(selector.homepageUrl());
        values.add(selector.id());
        values.add(selector.interactionAbility(GitHubRepositoryInteractionAbilitySelector::expiresAt));
        values.add(selector.isArchived());
        values.add(selector.isBlankIssuesEnabled());
        values.add(selector.isDisabled());
        values.add(selector.isEmpty());
        values.add(selector.isFork());
        values.add(selector.isInOrganization());
        values.add(selector.isLocked());
        values.add(selector.isMirror());
        values.add(selector.isPrivate());
        values.add(selector.isSecurityPolicyEnabled());
        values.add(selector.isTemplate());
        values.add(selector.isUserConfigurationRepository());
        values.add(selector.issue(1, GitHubIssueSelector::activeLockReason));
        values.add(selector.issueCreationPolicy());
        values.add(selector.issueFields(
                Paging.first(1),
                GitHubRepositoryIssueFieldsFilterBuilder.builder()
                        .orderBy(GitHubIssueFieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueFieldOrderField.CREATED_AT)
                                .build())
                        .build(),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.issueOrPullRequest(
                1, child -> child.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason)));
        values.add(selector.issueTemplates(GitHubIssueTemplateSelector::about));
        values.add(selector.issueType("x", GitHubIssueTypeSelector::color));
        values.add(selector.issueTypes(
                Paging.first(1),
                GitHubRepositoryIssueTypesFilterBuilder.builder()
                        .orderBy(GitHubIssueTypeOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueTypeOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubIssueTypeSelector::color));
        values.add(selector.issues(
                Paging.first(1),
                GitHubRepositoryIssuesFilterBuilder.builder()
                        .filterBy(GitHubIssueFiltersBuilder.builder().build())
                        .labels(List.of("x"))
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .states(List.of(GitHubIssueState.CLOSED))
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.label("x", GitHubLabelSelector::color));
        values.add(selector.labels(
                Paging.first(1),
                GitHubRepositoryLabelsFilterBuilder.builder()
                        .orderBy(GitHubLabelOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubLabelOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubLabelSelector::color));
        values.add(selector.languages(
                Paging.first(1),
                GitHubRepositoryLanguagesFilterBuilder.builder()
                        .orderBy(GitHubLanguageOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubLanguageOrderField.SIZE)
                                .build())
                        .build(),
                GitHubLanguageSelector::color));
        values.add(selector.latestRelease(GitHubReleaseSelector::createdAt));
        values.add(selector.licenseInfo(GitHubLicenseSelector::body));
        values.add(selector.lockReason());
        values.add(selector.mentionableUsers(
                Paging.first(1),
                GitHubRepositoryMentionableUsersFilterBuilder.builder()
                        .query("x")
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.mergeCommitAllowed());
        values.add(selector.mergeCommitMessage());
        values.add(selector.mergeCommitTitle());
        values.add(selector.mergeQueue(
                GitHubRepositoryMergeQueueFilterBuilder.builder().branch("x").build(), GitHubMergeQueueSelector::id));
        values.add(selector.milestone(1, GitHubMilestoneSelector::closed));
        values.add(selector.milestones(
                Paging.first(1),
                GitHubRepositoryMilestonesFilterBuilder.builder()
                        .orderBy(GitHubMilestoneOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubMilestoneOrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .states(List.of(GitHubMilestoneState.CLOSED))
                        .build(),
                GitHubMilestoneSelector::closed));
        values.add(selector.mirrorUrl());
        values.add(selector.name());
        values.add(selector.nameWithOwner());
        values.add(selector.object(
                GitHubRepositoryObjectFilterBuilder.builder()
                        .expression("x")
                        .oid("x")
                        .build(),
                GitHubGitObjectSelector::abbreviatedOid));
        values.add(selector.openGraphImageUrl());
        values.add(selector.owner(GitHubRepositoryOwnerSelector::avatarUrl));
        values.add(selector.packages(
                Paging.first(1),
                GitHubRepositoryPackagesFilterBuilder.builder()
                        .names(List.of("x"))
                        .orderBy(GitHubPackageOrderBuilder.builder().build())
                        .packageType(GitHubPackageType.DEBIAN)
                        .repositoryId("x")
                        .build(),
                GitHubPackageSelector::id));
        values.add(selector.parent(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.pinnedDiscussions(Paging.first(1), GitHubPinnedDiscussionSelector::createdAt));
        values.add(selector.pinnedEnvironments(
                Paging.first(1),
                GitHubRepositoryPinnedEnvironmentsFilterBuilder.builder()
                        .orderBy(GitHubPinnedEnvironmentOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubPinnedEnvironmentOrderField.POSITION)
                                .build())
                        .build(),
                GitHubPinnedEnvironmentSelector::createdAt));
        values.add(selector.pinnedIssueFields(
                Paging.first(1),
                GitHubRepositoryPinnedIssueFieldsFilterBuilder.builder()
                        .orderBy(GitHubPinnedIssueFieldOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubPinnedIssueFieldOrderField.POSITION)
                                .build())
                        .build(),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.pinnedIssues(Paging.first(1), GitHubPinnedIssueSelector::databaseId));
        values.add(selector.planFeatures(GitHubRepositoryPlanFeaturesSelector::codeowners));
        values.add(selector.planningStatuses(Paging.first(1), GitHubPlanningStatusSelector::id));
        values.add(selector.primaryLanguage(GitHubLanguageSelector::color));
        values.add(selector.project(1, GitHubProjectSelector::closed));
        values.add(selector.projectV2(1, GitHubProjectV2Selector::closed));
        values.add(selector.projects(
                Paging.first(1),
                GitHubRepositoryProjectsFilterBuilder.builder()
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
                GitHubRepositoryProjectsV2FilterBuilder.builder()
                        .minPermissionLevel(GitHubProjectV2PermissionLevel.ADMIN)
                        .orderBy(GitHubProjectV2OrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2OrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubProjectV2Selector::closed));
        values.add(selector.pullRequest(1, GitHubPullRequestSelector::activeLockReason));
        values.add(selector.pullRequestCreationCapConfig(
                child -> child.bypassedUsers(Paging.first(1), GitHubUserSelector::anyPinnableItems)));
        values.add(selector.pullRequestCreationPolicy());
        values.add(selector.pullRequestTemplates(GitHubPullRequestTemplateSelector::body));
        values.add(selector.pullRequests(
                Paging.first(1),
                GitHubRepositoryPullRequestsFilterBuilder.builder()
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
        values.add(selector.pushedAt());
        values.add(selector.rebaseMergeAllowed());
        values.add(selector.recentProjects(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.ref("x", GitHubRefSelector::id));
        values.add(selector.refs(
                "x",
                Paging.first(1),
                GitHubRepositoryRefsFilterBuilder.builder()
                        .direction(GitHubOrderDirection.ASC)
                        .orderBy(GitHubRefOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRefOrderField.ALPHABETICAL)
                                .build())
                        .query("x")
                        .build(),
                GitHubRefSelector::id));
        values.add(selector.release("x", GitHubReleaseSelector::createdAt));
        values.add(selector.releases(
                Paging.first(1),
                GitHubRepositoryReleasesFilterBuilder.builder()
                        .orderBy(GitHubReleaseOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReleaseOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReleaseSelector::createdAt));
        values.add(selector.repositoryCopilotCodeReviewSettings(
                GitHubRepositoryCopilotCodeReviewSettingsSelector::availableReviewEfforts));
        values.add(
                selector.repositoryCustomPropertyValue("x", GitHubRepositoryCustomPropertyValueSelector::propertyName));
        values.add(selector.repositoryCustomPropertyValues(
                Paging.first(1), GitHubRepositoryCustomPropertyValueSelector::propertyName));
        values.add(selector.repositoryTopics(Paging.first(1), GitHubRepositoryTopicSelector::id));
        values.add(selector.resourcePath());
        values.add(selector.ruleset(
                1,
                GitHubRepositoryRulesetFilterBuilder.builder()
                        .includeParents(true)
                        .build(),
                GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.rulesets(
                Paging.first(1),
                GitHubRepositoryRulesetsFilterBuilder.builder()
                        .includeParents(true)
                        .targets(List.of(GitHubRepositoryRulesetTarget.BRANCH))
                        .build(),
                GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.securityPolicyUrl());
        values.add(selector.shortDescriptionHTML(GitHubRepositoryShortDescriptionHTMLFilterBuilder.builder()
                .limit(1)
                .build()));
        values.add(selector.squashMergeAllowed());
        values.add(selector.squashMergeCommitMessage());
        values.add(selector.squashMergeCommitTitle());
        values.add(selector.squashPrTitleUsedAsDefault());
        values.add(selector.sshUrl());
        values.add(selector.stargazerCount());
        values.add(selector.stargazers(
                Paging.first(1),
                GitHubRepositoryStargazersFilterBuilder.builder()
                        .orderBy(GitHubStarOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubStarOrderField.STARRED_AT)
                                .build())
                        .build(),
                GitHubUserSelector::anyPinnableItems));
        values.add(selector.submodules(Paging.first(1), GitHubSubmoduleSelector::branch));
        values.add(selector.suggestedActors(
                List.of(GitHubRepositorySuggestedActorFilter.CAN_BE_ASSIGNED),
                Paging.first(1),
                GitHubRepositorySuggestedActorsFilterBuilder.builder()
                        .loginNames("x")
                        .query("x")
                        .build(),
                GitHubActorSelector::avatarUrl));
        values.add(selector.tempCloneToken());
        values.add(selector.templateRepository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.usesCustomOpenGraphImage());
        values.add(selector.viewerCanAdminister());
        values.add(selector.viewerCanCreateIssues());
        values.add(selector.viewerCanCreateProjects());
        values.add(selector.viewerCanSeeIssueFields());
        values.add(selector.viewerCanSubscribe());
        values.add(selector.viewerCanUpdateTopics());
        values.add(selector.viewerContentWarning(GitHubContentWarningSelector::category));
        values.add(selector.viewerDefaultCommitEmail());
        values.add(selector.viewerDefaultMergeMethod());
        values.add(selector.viewerHasStarred());
        values.add(selector.viewerPermission());
        values.add(selector.viewerPossibleCommitEmails());
        values.add(selector.viewerSubscription());
        values.add(selector.visibility());
        values.add(selector.vulnerabilityAlert(1, GitHubRepositoryVulnerabilityAlertSelector::autoDismissedAt));
        values.add(selector.vulnerabilityAlerts(
                Paging.first(1),
                GitHubRepositoryVulnerabilityAlertsFilterBuilder.builder()
                        .classifications(List.of(GitHubSecurityAdvisoryClassification.GENERAL))
                        .dependencyScopes(List.of(GitHubRepositoryVulnerabilityAlertDependencyScope.DEVELOPMENT))
                        .states(List.of(GitHubRepositoryVulnerabilityAlertState.AUTO_DISMISSED))
                        .build(),
                GitHubRepositoryVulnerabilityAlertSelector::autoDismissedAt));
        values.add(selector.watchers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.webCommitSignoffRequired());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignableUsers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.codeowners(child -> child.errors(GitHubRepositoryCodeownersErrorSelector::column)));
        values.add(selector.collaborators(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.dependencyGraphManifests(Paging.first(1), GitHubDependencyGraphManifestSelector::blobPath));
        values.add(selector.deployments(Paging.first(1), GitHubDeploymentSelector::commitOid));
        values.add(selector.discussionCategories(Paging.first(1), GitHubDiscussionCategorySelector::createdAt));
        values.add(selector.discussions(Paging.first(1), GitHubDiscussionSelector::activeLockReason));
        values.add(selector.environments(Paging.first(1), GitHubEnvironmentSelector::databaseId));
        values.add(selector.forks(Paging.first(1), GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.issueFields(
                Paging.first(1),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.issueTypes(Paging.first(1), GitHubIssueTypeSelector::color));
        values.add(selector.issues(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.labels(Paging.first(1), GitHubLabelSelector::color));
        values.add(selector.languages(Paging.first(1), GitHubLanguageSelector::color));
        values.add(selector.mentionableUsers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.mergeQueue(GitHubMergeQueueSelector::id));
        values.add(selector.milestones(Paging.first(1), GitHubMilestoneSelector::closed));
        values.add(selector.object(GitHubGitObjectSelector::abbreviatedOid));
        values.add(selector.packages(Paging.first(1), GitHubPackageSelector::id));
        values.add(selector.pinnedEnvironments(Paging.first(1), GitHubPinnedEnvironmentSelector::createdAt));
        values.add(selector.pinnedIssueFields(
                Paging.first(1),
                child -> child.on(GitHubIssueFieldDateSelector.class, GitHubIssueFieldDateSelector::createdAt)));
        values.add(selector.projects(Paging.first(1), GitHubProjectSelector::closed));
        values.add(selector.projectsV2(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.pullRequests(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        values.add(selector.refs("x", Paging.first(1), GitHubRefSelector::id));
        values.add(selector.releases(Paging.first(1), GitHubReleaseSelector::createdAt));
        values.add(selector.ruleset(1, GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.rulesets(Paging.first(1), GitHubRepositoryRulesetSelector::createdAt));
        values.add(selector.shortDescriptionHTML());
        values.add(selector.stargazers(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.suggestedActors(
                List.of(GitHubRepositorySuggestedActorFilter.CAN_BE_ASSIGNED),
                Paging.first(1),
                GitHubActorSelector::avatarUrl));
        values.add(selector.vulnerabilityAlerts(
                Paging.first(1), GitHubRepositoryVulnerabilityAlertSelector::autoDismissedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubRepositorySelectorImpl::new, GitHubRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(true), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        List.of(1),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        List.of("x"),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        true,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        GitHubLockReason.OFF_TOPIC,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        1,
                        1,
                        new Connection<>(List.of(1), false, null),
                        1,
                        true,
                        new Connection<>(List.of(true), false, null),
                        BigInteger.ONE,
                        List.of(GitHubFundingPlatform.BUY_ME_A_COFFEE),
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x",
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
                        true,
                        GitHubLockReason.OFF_TOPIC,
                        GitHubIssueCreationPolicy.ALL,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitHubLockReason.OFF_TOPIC,
                        List.of("x"),
                        GitHubIssueTypeColor.BLUE,
                        new Connection<>(List.of(GitHubIssueTypeColor.BLUE), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        GitHubRepositoryLockReason.BILLING,
                        new Connection<>(List.of(true), false, null),
                        true,
                        GitHubMergeCommitMessage.BLANK,
                        GitHubMergeCommitTitle.MERGE_MESSAGE,
                        "x",
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(1), false, null),
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        GitHubLockReason.OFF_TOPIC,
                        new Connection<>(List.of(true), false, null),
                        GitHubPullRequestCreationPolicy.ALL,
                        List.of("x"),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of(GitHubCopilotCodeReviewEffortLevel.ADAPTIVE),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        true,
                        GitHubSquashMergeCommitMessage.BLANK,
                        GitHubSquashMergeCommitTitle.COMMIT_OR_PR_TITLE,
                        true,
                        "x",
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        "x",
                        GitHubPullRequestMergeMethod.MERGE,
                        true,
                        GitHubRepositoryPermission.ADMIN,
                        List.of("x"),
                        GitHubSubscriptionState.IGNORED,
                        GitHubRepositoryVisibility.INTERNAL,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubRepositorySelectorImpl::new, GitHubRepositorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        List.of(1),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubIssueTypeColor.BLUE), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
