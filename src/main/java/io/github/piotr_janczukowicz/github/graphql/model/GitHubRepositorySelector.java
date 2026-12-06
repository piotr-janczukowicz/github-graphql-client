package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositorySelector {

    boolean allowUpdateBranch();

    @Nullable Instant archivedAt();

    <R extends @Nullable Object> Connection<R> assignableUsers(
            Paging paging, GitHubRepositoryAssignableUsersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignableUsers(
            Paging paging, Function<GitHubUserSelector, R> selection);

    boolean autoMergeAllowed();

    <R extends @Nullable Object> Connection<R> branchProtectionRules(
            Paging paging, Function<GitHubBranchProtectionRuleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeOfConduct(Function<GitHubCodeOfConductSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeowners(
            GitHubRepositoryCodeownersFilter filter, Function<GitHubRepositoryCodeownersSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeowners(Function<GitHubRepositoryCodeownersSelector, R> selection);

    <R extends @Nullable Object> Connection<R> collaborators(
            Paging paging, GitHubRepositoryCollaboratorsFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> collaborators(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commitComments(
            Paging paging, Function<GitHubCommitCommentSelector, R> selection);

    <R extends @Nullable Object> List<R> contactLinks(Function<GitHubRepositoryContactLinkSelector, R> selection);

    <R extends @Nullable Object> @Nullable R contributingGuidelines(
            Function<GitHubContributingGuidelinesSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R defaultBranchRef(Function<GitHubRefSelector, R> selection);

    boolean deleteBranchOnMerge();

    <R extends @Nullable Object> Connection<R> dependencyGraphManifests(
            Paging paging,
            GitHubRepositoryDependencyGraphManifestsFilter filter,
            Function<GitHubDependencyGraphManifestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> dependencyGraphManifests(
            Paging paging, Function<GitHubDependencyGraphManifestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> deployKeys(
            Paging paging, Function<GitHubDeployKeySelector, R> selection);

    <R extends @Nullable Object> Connection<R> deployments(
            Paging paging, GitHubRepositoryDeploymentsFilter filter, Function<GitHubDeploymentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> deployments(
            Paging paging, Function<GitHubDeploymentSelector, R> selection);

    @Nullable String description();

    String descriptionHTML();

    <R extends @Nullable Object> @Nullable R discussion(int number, Function<GitHubDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> discussionCategories(
            Paging paging,
            GitHubRepositoryDiscussionCategoriesFilter filter,
            Function<GitHubDiscussionCategorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> discussionCategories(
            Paging paging, Function<GitHubDiscussionCategorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R discussionCategory(
            String slug, Function<GitHubDiscussionCategorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, GitHubRepositoryDiscussionsFilter filter, Function<GitHubDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitHubDiscussionSelector, R> selection);

    @Nullable Integer diskUsage();

    <R extends @Nullable Object> @Nullable R environment(String name, Function<GitHubEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> environments(
            Paging paging, GitHubRepositoryEnvironmentsFilter filter, Function<GitHubEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> environments(
            Paging paging, Function<GitHubEnvironmentSelector, R> selection);

    int forkCount();

    boolean forkingAllowed();

    <R extends @Nullable Object> Connection<R> forks(
            Paging paging, GitHubRepositoryForksFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> forks(Paging paging, Function<GitHubRepositorySelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    <R extends @Nullable Object> List<R> fundingLinks(Function<GitHubFundingLinkSelector, R> selection);

    boolean hasDiscussionsEnabled();

    boolean hasIssuesEnabled();

    boolean hasProjectsEnabled();

    boolean hasPullRequestsEnabled();

    boolean hasSponsorshipsEnabled();

    boolean hasVulnerabilityAlertsEnabled();

    boolean hasWikiEnabled();

    @Nullable String homepageUrl();

    String id();

    <R extends @Nullable Object> @Nullable R interactionAbility(
            Function<GitHubRepositoryInteractionAbilitySelector, R> selection);

    boolean isArchived();

    boolean isBlankIssuesEnabled();

    boolean isDisabled();

    boolean isEmpty();

    boolean isFork();

    boolean isInOrganization();

    boolean isLocked();

    boolean isMirror();

    boolean isPrivate();

    @Nullable Boolean isSecurityPolicyEnabled();

    boolean isTemplate();

    boolean isUserConfigurationRepository();

    <R extends @Nullable Object> @Nullable R issue(int number, Function<GitHubIssueSelector, R> selection);

    @Nullable GitHubIssueCreationPolicy issueCreationPolicy();

    <R extends @Nullable Object> Connection<R> issueFields(
            Paging paging, GitHubRepositoryIssueFieldsFilter filter, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueFields(
            Paging paging, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueOrPullRequest(
            int number, Function<GitHubIssueOrPullRequestSelector, R> selection);

    <R extends @Nullable Object> List<R> issueTemplates(Function<GitHubIssueTemplateSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueType(String name, Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueTypes(
            Paging paging, GitHubRepositoryIssueTypesFilter filter, Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueTypes(
            Paging paging, Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitHubRepositoryIssuesFilter filter, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R label(String name, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitHubRepositoryLabelsFilter filter, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> languages(
            Paging paging, GitHubRepositoryLanguagesFilter filter, Function<GitHubLanguageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> languages(Paging paging, Function<GitHubLanguageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R latestRelease(Function<GitHubReleaseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R licenseInfo(Function<GitHubLicenseSelector, R> selection);

    @Nullable GitHubRepositoryLockReason lockReason();

    <R extends @Nullable Object> Connection<R> mentionableUsers(
            Paging paging, GitHubRepositoryMentionableUsersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> mentionableUsers(
            Paging paging, Function<GitHubUserSelector, R> selection);

    boolean mergeCommitAllowed();

    GitHubMergeCommitMessage mergeCommitMessage();

    GitHubMergeCommitTitle mergeCommitTitle();

    <R extends @Nullable Object> @Nullable R mergeQueue(
            GitHubRepositoryMergeQueueFilter filter, Function<GitHubMergeQueueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeQueue(Function<GitHubMergeQueueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R milestone(int number, Function<GitHubMilestoneSelector, R> selection);

    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, GitHubRepositoryMilestonesFilter filter, Function<GitHubMilestoneSelector, R> selection);

    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, Function<GitHubMilestoneSelector, R> selection);

    @Nullable String mirrorUrl();

    String name();

    String nameWithOwner();

    <R extends @Nullable Object> @Nullable R object(
            GitHubRepositoryObjectFilter filter, Function<GitHubGitObjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R object(Function<GitHubGitObjectSelector, R> selection);

    String openGraphImageUrl();

    <R extends @Nullable Object> R owner(Function<GitHubRepositoryOwnerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(
            Paging paging, GitHubRepositoryPackagesFilter filter, Function<GitHubPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(Paging paging, Function<GitHubPackageSelector, R> selection);

    <R extends @Nullable Object> @Nullable R parent(Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedDiscussions(
            Paging paging, Function<GitHubPinnedDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedEnvironments(
            Paging paging,
            GitHubRepositoryPinnedEnvironmentsFilter filter,
            Function<GitHubPinnedEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedEnvironments(
            Paging paging, Function<GitHubPinnedEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            Paging paging,
            GitHubRepositoryPinnedIssueFieldsFilter filter,
            Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            Paging paging, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedIssues(
            Paging paging, Function<GitHubPinnedIssueSelector, R> selection);

    <R extends @Nullable Object> R planFeatures(Function<GitHubRepositoryPlanFeaturesSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> planningStatuses(
            Paging paging, Function<GitHubPlanningStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R primaryLanguage(Function<GitHubLanguageSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R project(int number, Function<GitHubProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectV2(int number, Function<GitHubProjectV2Selector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitHubRepositoryProjectsFilter filter, Function<GitHubProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitHubProjectSelector, R> selection);

    String projectsResourcePath();

    String projectsUrl();

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, GitHubRepositoryProjectsV2Filter filter, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> @Nullable R pullRequest(int number, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pullRequestCreationCapConfig(
            Function<GitHubPullRequestCreationCapConfigSelector, R> selection);

    @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy();

    <R extends @Nullable Object> List<R> pullRequestTemplates(Function<GitHubPullRequestTemplateSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, GitHubRepositoryPullRequestsFilter filter, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    @Nullable Instant pushedAt();

    boolean rebaseMergeAllowed();

    <R extends @Nullable Object> Connection<R> recentProjects(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> @Nullable R ref(String qualifiedName, Function<GitHubRefSelector, R> selection);

    <R extends @Nullable Object> Connection<R> refs(
            String refPrefix,
            Paging paging,
            GitHubRepositoryRefsFilter filter,
            Function<GitHubRefSelector, R> selection);

    <R extends @Nullable Object> Connection<R> refs(
            String refPrefix, Paging paging, Function<GitHubRefSelector, R> selection);

    <R extends @Nullable Object> @Nullable R release(String tagName, Function<GitHubReleaseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releases(
            Paging paging, GitHubRepositoryReleasesFilter filter, Function<GitHubReleaseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releases(Paging paging, Function<GitHubReleaseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryCopilotCodeReviewSettings(
            Function<GitHubRepositoryCopilotCodeReviewSettingsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repositoryCustomPropertyValue(
            String propertyName, Function<GitHubRepositoryCustomPropertyValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryCustomPropertyValues(
            Paging paging, Function<GitHubRepositoryCustomPropertyValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryTopics(
            Paging paging, Function<GitHubRepositoryTopicSelector, R> selection);

    String resourcePath();

    <R extends @Nullable Object> @Nullable R ruleset(
            int databaseId,
            GitHubRepositoryRulesetFilter filter,
            Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ruleset(
            int databaseId, Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rulesets(
            Paging paging,
            GitHubRepositoryRulesetsFilter filter,
            Function<GitHubRepositoryRulesetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rulesets(
            Paging paging, Function<GitHubRepositoryRulesetSelector, R> selection);

    @Nullable String securityPolicyUrl();

    String shortDescriptionHTML(GitHubRepositoryShortDescriptionHTMLFilter filter);

    String shortDescriptionHTML();

    boolean squashMergeAllowed();

    GitHubSquashMergeCommitMessage squashMergeCommitMessage();

    GitHubSquashMergeCommitTitle squashMergeCommitTitle();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean squashPrTitleUsedAsDefault();

    String sshUrl();

    int stargazerCount();

    <R extends @Nullable Object> Connection<R> stargazers(
            Paging paging, GitHubRepositoryStargazersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> stargazers(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> submodules(
            Paging paging, Function<GitHubSubmoduleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            List<GitHubRepositorySuggestedActorFilter> capabilities,
            Paging paging,
            GitHubRepositorySuggestedActorsFilter filter,
            Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            List<GitHubRepositorySuggestedActorFilter> capabilities,
            Paging paging,
            Function<GitHubActorSelector, R> selection);

    @Nullable String tempCloneToken();

    <R extends @Nullable Object> @Nullable R templateRepository(Function<GitHubRepositorySelector, R> selection);

    Instant updatedAt();

    String url();

    boolean usesCustomOpenGraphImage();

    boolean viewerCanAdminister();

    boolean viewerCanCreateIssues();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean viewerCanCreateProjects();

    boolean viewerCanSeeIssueFields();

    boolean viewerCanSubscribe();

    boolean viewerCanUpdateTopics();

    <R extends @Nullable Object> @Nullable R viewerContentWarning(Function<GitHubContentWarningSelector, R> selection);

    @Nullable String viewerDefaultCommitEmail();

    GitHubPullRequestMergeMethod viewerDefaultMergeMethod();

    boolean viewerHasStarred();

    @Nullable GitHubRepositoryPermission viewerPermission();

    List<String> viewerPossibleCommitEmails();

    @Nullable GitHubSubscriptionState viewerSubscription();

    GitHubRepositoryVisibility visibility();

    <R extends @Nullable Object> @Nullable R vulnerabilityAlert(
            int number, Function<GitHubRepositoryVulnerabilityAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilityAlerts(
            Paging paging,
            GitHubRepositoryVulnerabilityAlertsFilter filter,
            Function<GitHubRepositoryVulnerabilityAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilityAlerts(
            Paging paging, Function<GitHubRepositoryVulnerabilityAlertSelector, R> selection);

    <R extends @Nullable Object> Connection<R> watchers(Paging paging, Function<GitHubUserSelector, R> selection);

    boolean webCommitSignoffRequired();
}
