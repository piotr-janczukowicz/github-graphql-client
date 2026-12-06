package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeOfConductSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCollaboratorAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContentWarningSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributingGuidelinesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphManifestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeployKeySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentPinnedFilterField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironments;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubFundingLinkSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFilters;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTemplateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEnvironmentOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueFieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Order;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCreationCapConfigSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTemplateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAssignableUsersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAssignableUsersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCollaboratorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCollaboratorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryContactLinkSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDependencyGraphManifestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDependencyGraphManifestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDeploymentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDiscussionCategoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDiscussionCategoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDiscussionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryEnvironmentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryEnvironmentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryForksFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryForksFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionAbilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssueFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssueTypesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssueTypesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLabelsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLanguagesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLanguagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMentionableUsersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMentionableUsersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMergeQueueFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMergeQueueFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMilestonesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMilestonesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryObjectFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryObjectFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPackagesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPackagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPinnedEnvironmentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPinnedEnvironmentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPinnedIssueFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPinnedIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPlanFeaturesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryProjectsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryProjectsV2Filter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRefsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRefsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryReleasesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryReleasesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryShortDescriptionHTMLFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryShortDescriptionHTMLFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryStargazersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryStargazersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySuggestedActorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySuggestedActorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertDependencyScope;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVulnerabilityAlertsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubmoduleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositorySelectorImpl implements GitHubRepositorySelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_STRING_NON_NULL = "String!";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String QUERY = "query";
    private static final String ORDER_BY = "orderBy";
    private static final String PARAM_NUMBER = "number";
    private static final String STATES = "states";
    private static final String PARAM_NAME = "name";
    private static final String PARAM_LABELS = "labels";

    private final Cursor cursor;

    GitHubRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowUpdateBranch() {
        return cursor.requiredScalar("allowUpdateBranch", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant archivedAt() {
        return cursor.scalar("archivedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignableUsers(
            final Paging paging,
            final GitHubRepositoryAssignableUsersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "assignableUsers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignableUsers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return assignableUsers(
                paging, GitHubRepositoryAssignableUsersFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean autoMergeAllowed() {
        return cursor.requiredScalar("autoMergeAllowed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> branchProtectionRules(
            final Paging paging, final Function<GitHubBranchProtectionRuleSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "branchProtectionRules",
                child -> selection.apply(new GitHubBranchProtectionRuleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeOfConduct(
            final Function<GitHubCodeOfConductSelector, R> selection) {
        return cursor.object("codeOfConduct", child -> selection.apply(new GitHubCodeOfConductSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeowners(
            final GitHubRepositoryCodeownersFilter filter,
            final Function<GitHubRepositoryCodeownersSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "codeowners",
                child -> selection.apply(new GitHubRepositoryCodeownersSelectorImpl(child)),
                Argument.of("refName", TYPE_STRING, filter.refName()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeowners(
            final Function<GitHubRepositoryCodeownersSelector, R> selection) {
        return codeowners(GitHubRepositoryCodeownersFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> collaborators(
            final Paging paging,
            final GitHubRepositoryCollaboratorsFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "collaborators",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "affiliation",
                        "CollaboratorAffiliation",
                        filter.affiliation(),
                        GitHubCollaboratorAffiliation::value),
                Argument.of("login", TYPE_STRING, filter.login()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> collaborators(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return collaborators(
                paging, GitHubRepositoryCollaboratorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commitComments(
            final Paging paging, final Function<GitHubCommitCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commitComments",
                child -> selection.apply(new GitHubCommitCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> List<R> contactLinks(
            final Function<GitHubRepositoryContactLinkSelector, R> selection) {
        return cursor.list(
                "contactLinks", child -> selection.apply(new GitHubRepositoryContactLinkSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R contributingGuidelines(
            final Function<GitHubContributingGuidelinesSelector, R> selection) {
        return cursor.object(
                "contributingGuidelines",
                child -> selection.apply(new GitHubContributingGuidelinesSelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R defaultBranchRef(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("defaultBranchRef", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }

    @Override
    public boolean deleteBranchOnMerge() {
        return cursor.requiredScalar("deleteBranchOnMerge", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencyGraphManifests(
            final Paging paging,
            final GitHubRepositoryDependencyGraphManifestsFilter filter,
            final Function<GitHubDependencyGraphManifestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "dependencyGraphManifests",
                child -> selection.apply(new GitHubDependencyGraphManifestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("dependenciesAfter", TYPE_STRING, filter.dependenciesAfter()),
                Argument.of("dependenciesFirst", "Int", filter.dependenciesFirst()),
                Argument.of("withDependencies", TYPE_BOOLEAN, filter.withDependencies()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencyGraphManifests(
            final Paging paging, final Function<GitHubDependencyGraphManifestSelector, R> selection) {
        return dependencyGraphManifests(
                paging,
                GitHubRepositoryDependencyGraphManifestsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployKeys(
            final Paging paging, final Function<GitHubDeployKeySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "deployKeys",
                child -> selection.apply(new GitHubDeployKeySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging,
            final GitHubRepositoryDeploymentsFilter filter,
            final Function<GitHubDeploymentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "deployments",
                child -> selection.apply(new GitHubDeploymentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("environments", TYPE_STRING_NON_NULL_LIST, filter.environments()),
                Argument.of(ORDER_BY, "DeploymentOrder", filter.orderBy(), GitHubDeploymentOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging, final Function<GitHubDeploymentSelector, R> selection) {
        return deployments(
                paging, GitHubRepositoryDeploymentsFilterBuilder.builder().build(), selection);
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
    public <R extends @Nullable Object> @Nullable R discussion(
            final int number, final Function<GitHubDiscussionSelector, R> selection) {
        return cursor.object(
                "discussion",
                child -> selection.apply(new GitHubDiscussionSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussionCategories(
            final Paging paging,
            final GitHubRepositoryDiscussionCategoriesFilter filter,
            final Function<GitHubDiscussionCategorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "discussionCategories",
                child -> selection.apply(new GitHubDiscussionCategorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("filterByAssignable", TYPE_BOOLEAN, filter.filterByAssignable()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussionCategories(
            final Paging paging, final Function<GitHubDiscussionCategorySelector, R> selection) {
        return discussionCategories(
                paging,
                GitHubRepositoryDiscussionCategoriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R discussionCategory(
            final String slug, final Function<GitHubDiscussionCategorySelector, R> selection) {
        requireNonNull(slug, "slug");
        return cursor.object(
                "discussionCategory",
                child -> selection.apply(new GitHubDiscussionCategorySelectorImpl(child)),
                Argument.of("slug", TYPE_STRING_NON_NULL, slug));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging,
            final GitHubRepositoryDiscussionsFilter filter,
            final Function<GitHubDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "discussions",
                child -> selection.apply(new GitHubDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("answered", TYPE_BOOLEAN, filter.answered()),
                Argument.of("categoryId", "ID", filter.categoryId()),
                Argument.of(ORDER_BY, "DiscussionOrder", filter.orderBy(), GitHubDiscussionOrder::toVariable),
                Argument.of(STATES, "[DiscussionState!]", filter.states(), GitHubDiscussionState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitHubDiscussionSelector, R> selection) {
        return discussions(
                paging, GitHubRepositoryDiscussionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer diskUsage() {
        return cursor.scalar("diskUsage", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final String name, final Function<GitHubEnvironmentSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "environment",
                child -> selection.apply(new GitHubEnvironmentSelectorImpl(child)),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> environments(
            final Paging paging,
            final GitHubRepositoryEnvironmentsFilter filter,
            final Function<GitHubEnvironmentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "environments",
                child -> selection.apply(new GitHubEnvironmentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("names", TYPE_STRING_NON_NULL_LIST, filter.names()),
                Argument.of(ORDER_BY, "Environments", filter.orderBy(), GitHubEnvironments::toVariable),
                Argument.of(
                        "pinnedEnvironmentFilter",
                        "EnvironmentPinnedFilterField",
                        filter.pinnedEnvironmentFilter(),
                        GitHubEnvironmentPinnedFilterField::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> environments(
            final Paging paging, final Function<GitHubEnvironmentSelector, R> selection) {
        return environments(
                paging, GitHubRepositoryEnvironmentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public int forkCount() {
        return cursor.requiredScalar("forkCount", LeafType.INT);
    }

    @Override
    public boolean forkingAllowed() {
        return cursor.requiredScalar("forkingAllowed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> forks(
            final Paging paging,
            final GitHubRepositoryForksFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "forks",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "affiliations",
                        "[RepositoryAffiliation]",
                        filter.affiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("hasIssuesEnabled", TYPE_BOOLEAN, filter.hasIssuesEnabled()),
                Argument.of("isLocked", TYPE_BOOLEAN, filter.isLocked()),
                Argument.of(ORDER_BY, "RepositoryOrder", filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(
                        "ownerAffiliations",
                        "[RepositoryAffiliation]",
                        filter.ownerAffiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("privacy", "RepositoryPrivacy", filter.privacy(), GitHubRepositoryPrivacy::value),
                Argument.of(
                        "visibility", "RepositoryVisibility", filter.visibility(), GitHubRepositoryVisibility::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> forks(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return forks(paging, GitHubRepositoryForksFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> List<R> fundingLinks(final Function<GitHubFundingLinkSelector, R> selection) {
        return cursor.requiredList("fundingLinks", child -> selection.apply(new GitHubFundingLinkSelectorImpl(child)));
    }

    @Override
    public boolean hasDiscussionsEnabled() {
        return cursor.requiredScalar("hasDiscussionsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasIssuesEnabled() {
        return cursor.requiredScalar("hasIssuesEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasProjectsEnabled() {
        return cursor.requiredScalar("hasProjectsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasPullRequestsEnabled() {
        return cursor.requiredScalar("hasPullRequestsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasSponsorshipsEnabled() {
        return cursor.requiredScalar("hasSponsorshipsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasVulnerabilityAlertsEnabled() {
        return cursor.requiredScalar("hasVulnerabilityAlertsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasWikiEnabled() {
        return cursor.requiredScalar("hasWikiEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String homepageUrl() {
        return cursor.scalar("homepageUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R interactionAbility(
            final Function<GitHubRepositoryInteractionAbilitySelector, R> selection) {
        return cursor.object(
                "interactionAbility",
                child -> selection.apply(new GitHubRepositoryInteractionAbilitySelectorImpl(child)));
    }

    @Override
    public boolean isArchived() {
        return cursor.requiredScalar("isArchived", LeafType.BOOLEAN);
    }

    @Override
    public boolean isBlankIssuesEnabled() {
        return cursor.requiredScalar("isBlankIssuesEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean isDisabled() {
        return cursor.requiredScalar("isDisabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean isEmpty() {
        return cursor.requiredScalar("isEmpty", LeafType.BOOLEAN);
    }

    @Override
    public boolean isFork() {
        return cursor.requiredScalar("isFork", LeafType.BOOLEAN);
    }

    @Override
    public boolean isInOrganization() {
        return cursor.requiredScalar("isInOrganization", LeafType.BOOLEAN);
    }

    @Override
    public boolean isLocked() {
        return cursor.requiredScalar("isLocked", LeafType.BOOLEAN);
    }

    @Override
    public boolean isMirror() {
        return cursor.requiredScalar("isMirror", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPrivate() {
        return cursor.requiredScalar("isPrivate", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isSecurityPolicyEnabled() {
        return cursor.scalar("isSecurityPolicyEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean isTemplate() {
        return cursor.requiredScalar("isTemplate", LeafType.BOOLEAN);
    }

    @Override
    public boolean isUserConfigurationRepository() {
        return cursor.requiredScalar("isUserConfigurationRepository", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issue(
            final int number, final Function<GitHubIssueSelector, R> selection) {
        return cursor.object(
                "issue",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public @Nullable GitHubIssueCreationPolicy issueCreationPolicy() {
        return cursor.scalar(
                "issueCreationPolicy", LeafType.ofEnum(GitHubIssueCreationPolicy::of, GitHubIssueCreationPolicy.ALL));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueFields(
            final Paging paging,
            final GitHubRepositoryIssueFieldsFilter filter,
            final Function<GitHubIssueFieldsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issueFields",
                child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "IssueFieldOrder", filter.orderBy(), GitHubIssueFieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueFields(
            final Paging paging, final Function<GitHubIssueFieldsSelector, R> selection) {
        return issueFields(
                paging, GitHubRepositoryIssueFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueOrPullRequest(
            final int number, final Function<GitHubIssueOrPullRequestSelector, R> selection) {
        return cursor.object(
                "issueOrPullRequest",
                child -> selection.apply(new GitHubIssueOrPullRequestSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> List<R> issueTemplates(
            final Function<GitHubIssueTemplateSelector, R> selection) {
        return cursor.list("issueTemplates", child -> selection.apply(new GitHubIssueTemplateSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueType(
            final String name, final Function<GitHubIssueTypeSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "issueType",
                child -> selection.apply(new GitHubIssueTypeSelectorImpl(child)),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueTypes(
            final Paging paging,
            final GitHubRepositoryIssueTypesFilter filter,
            final Function<GitHubIssueTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issueTypes",
                child -> selection.apply(new GitHubIssueTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "IssueTypeOrder", filter.orderBy(), GitHubIssueTypeOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueTypes(
            final Paging paging, final Function<GitHubIssueTypeSelector, R> selection) {
        return issueTypes(
                paging, GitHubRepositoryIssueTypesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging,
            final GitHubRepositoryIssuesFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "issues",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("filterBy", "IssueFilters", filter.filterBy(), GitHubIssueFilters::toVariable),
                Argument.of(PARAM_LABELS, TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(ORDER_BY, "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of(STATES, "[IssueState!]", filter.states(), GitHubIssueState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return issues(paging, GitHubRepositoryIssuesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R label(
            final String name, final Function<GitHubLabelSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "label",
                child -> selection.apply(new GitHubLabelSelectorImpl(child)),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging,
            final GitHubRepositoryLabelsFilter filter,
            final Function<GitHubLabelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                PARAM_LABELS,
                child -> selection.apply(new GitHubLabelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "LabelOrder", filter.orderBy(), GitHubLabelOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging, final Function<GitHubLabelSelector, R> selection) {
        return labels(paging, GitHubRepositoryLabelsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> languages(
            final Paging paging,
            final GitHubRepositoryLanguagesFilter filter,
            final Function<GitHubLanguageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "languages",
                child -> selection.apply(new GitHubLanguageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "LanguageOrder", filter.orderBy(), GitHubLanguageOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> languages(
            final Paging paging, final Function<GitHubLanguageSelector, R> selection) {
        return languages(
                paging, GitHubRepositoryLanguagesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestRelease(final Function<GitHubReleaseSelector, R> selection) {
        return cursor.object("latestRelease", child -> selection.apply(new GitHubReleaseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R licenseInfo(final Function<GitHubLicenseSelector, R> selection) {
        return cursor.object("licenseInfo", child -> selection.apply(new GitHubLicenseSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubRepositoryLockReason lockReason() {
        return cursor.scalar(
                "lockReason", LeafType.ofEnum(GitHubRepositoryLockReason::of, GitHubRepositoryLockReason.BILLING));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mentionableUsers(
            final Paging paging,
            final GitHubRepositoryMentionableUsersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "mentionableUsers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mentionableUsers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return mentionableUsers(
                paging, GitHubRepositoryMentionableUsersFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean mergeCommitAllowed() {
        return cursor.requiredScalar("mergeCommitAllowed", LeafType.BOOLEAN);
    }

    @Override
    public GitHubMergeCommitMessage mergeCommitMessage() {
        return cursor.requiredScalar(
                "mergeCommitMessage", LeafType.ofEnum(GitHubMergeCommitMessage::of, GitHubMergeCommitMessage.BLANK));
    }

    @Override
    public GitHubMergeCommitTitle mergeCommitTitle() {
        return cursor.requiredScalar(
                "mergeCommitTitle", LeafType.ofEnum(GitHubMergeCommitTitle::of, GitHubMergeCommitTitle.MERGE_MESSAGE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeQueue(
            final GitHubRepositoryMergeQueueFilter filter, final Function<GitHubMergeQueueSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "mergeQueue",
                child -> selection.apply(new GitHubMergeQueueSelectorImpl(child)),
                Argument.of("branch", TYPE_STRING, filter.branch()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeQueue(final Function<GitHubMergeQueueSelector, R> selection) {
        return mergeQueue(GitHubRepositoryMergeQueueFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(
            final int number, final Function<GitHubMilestoneSelector, R> selection) {
        return cursor.object(
                "milestone",
                child -> selection.apply(new GitHubMilestoneSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> milestones(
            final Paging paging,
            final GitHubRepositoryMilestonesFilter filter,
            final Function<GitHubMilestoneSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "milestones",
                child -> selection.apply(new GitHubMilestoneSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "MilestoneOrder", filter.orderBy(), GitHubMilestoneOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of(STATES, "[MilestoneState!]", filter.states(), GitHubMilestoneState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> milestones(
            final Paging paging, final Function<GitHubMilestoneSelector, R> selection) {
        return milestones(
                paging, GitHubRepositoryMilestonesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String mirrorUrl() {
        return cursor.scalar("mirrorUrl", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar(PARAM_NAME, LeafType.STRING);
    }

    @Override
    public String nameWithOwner() {
        return cursor.requiredScalar("nameWithOwner", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R object(
            final GitHubRepositoryObjectFilter filter, final Function<GitHubGitObjectSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "object",
                child -> selection.apply(new GitHubGitObjectSelectorImpl(child)),
                Argument.of("expression", TYPE_STRING, filter.expression()),
                Argument.of("oid", "GitObjectID", filter.oid()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R object(final Function<GitHubGitObjectSelector, R> selection) {
        return object(GitHubRepositoryObjectFilterBuilder.builder().build(), selection);
    }

    @Override
    public String openGraphImageUrl() {
        return cursor.requiredScalar("openGraphImageUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R owner(final Function<GitHubRepositoryOwnerSelector, R> selection) {
        return cursor.requiredObject("owner", child -> selection.apply(new GitHubRepositoryOwnerSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging,
            final GitHubRepositoryPackagesFilter filter,
            final Function<GitHubPackageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "packages",
                child -> selection.apply(new GitHubPackageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("names", "[String]", filter.names()),
                Argument.of(ORDER_BY, "PackageOrder", filter.orderBy(), GitHubPackageOrder::toVariable),
                Argument.of("packageType", "PackageType", filter.packageType(), GitHubPackageType::value),
                Argument.of("repositoryId", "ID", filter.repositoryId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging, final Function<GitHubPackageSelector, R> selection) {
        return packages(paging, GitHubRepositoryPackagesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R parent(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("parent", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedDiscussions(
            final Paging paging, final Function<GitHubPinnedDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "pinnedDiscussions",
                child -> selection.apply(new GitHubPinnedDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedEnvironments(
            final Paging paging,
            final GitHubRepositoryPinnedEnvironmentsFilter filter,
            final Function<GitHubPinnedEnvironmentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pinnedEnvironments",
                child -> selection.apply(new GitHubPinnedEnvironmentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "PinnedEnvironmentOrder",
                        filter.orderBy(),
                        GitHubPinnedEnvironmentOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedEnvironments(
            final Paging paging, final Function<GitHubPinnedEnvironmentSelector, R> selection) {
        return pinnedEnvironments(
                paging,
                GitHubRepositoryPinnedEnvironmentsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            final Paging paging,
            final GitHubRepositoryPinnedIssueFieldsFilter filter,
            final Function<GitHubIssueFieldsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pinnedIssueFields",
                child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY, "PinnedIssueFieldOrder", filter.orderBy(), GitHubPinnedIssueFieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            final Paging paging, final Function<GitHubIssueFieldsSelector, R> selection) {
        return pinnedIssueFields(
                paging, GitHubRepositoryPinnedIssueFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedIssues(
            final Paging paging, final Function<GitHubPinnedIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "pinnedIssues",
                child -> selection.apply(new GitHubPinnedIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R planFeatures(
            final Function<GitHubRepositoryPlanFeaturesSelector, R> selection) {
        return cursor.requiredObject(
                "planFeatures", child -> selection.apply(new GitHubRepositoryPlanFeaturesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> planningStatuses(
            final Paging paging, final Function<GitHubPlanningStatusSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "planningStatuses",
                child -> selection.apply(new GitHubPlanningStatusSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R primaryLanguage(
            final Function<GitHubLanguageSelector, R> selection) {
        return cursor.object("primaryLanguage", child -> selection.apply(new GitHubLanguageSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R project(
            final int number, final Function<GitHubProjectSelector, R> selection) {
        return cursor.object(
                "project",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2(
            final int number, final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.object(
                "projectV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitHubRepositoryProjectsFilter filter,
            final Function<GitHubProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "ProjectOrder", filter.orderBy(), GitHubProjectOrder::toVariable),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of(STATES, "[ProjectState!]", filter.states(), GitHubProjectState::value));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitHubProjectSelector, R> selection) {
        return projects(paging, GitHubRepositoryProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String projectsResourcePath() {
        return cursor.requiredScalar("projectsResourcePath", LeafType.STRING);
    }

    @Override
    public String projectsUrl() {
        return cursor.requiredScalar("projectsUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging,
            final GitHubRepositoryProjectsV2Filter filter,
            final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projectsV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "minPermissionLevel",
                        "ProjectV2PermissionLevel",
                        filter.minPermissionLevel(),
                        GitHubProjectV2PermissionLevel::value),
                Argument.of(ORDER_BY, "ProjectV2Order", filter.orderBy(), GitHubProjectV2Order::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        return projectsV2(
                paging, GitHubRepositoryProjectsV2FilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequest(
            final int number, final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.object(
                "pullRequest",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequestCreationCapConfig(
            final Function<GitHubPullRequestCreationCapConfigSelector, R> selection) {
        return cursor.object(
                "pullRequestCreationCapConfig",
                child -> selection.apply(new GitHubPullRequestCreationCapConfigSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy() {
        return cursor.scalar(
                "pullRequestCreationPolicy",
                LeafType.ofEnum(GitHubPullRequestCreationPolicy::of, GitHubPullRequestCreationPolicy.ALL));
    }

    @Override
    public <R extends @Nullable Object> List<R> pullRequestTemplates(
            final Function<GitHubPullRequestTemplateSelector, R> selection) {
        return cursor.list(
                "pullRequestTemplates", child -> selection.apply(new GitHubPullRequestTemplateSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging,
            final GitHubRepositoryPullRequestsFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pullRequests",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("baseRefName", TYPE_STRING, filter.baseRefName()),
                Argument.of("headRefName", TYPE_STRING, filter.headRefName()),
                Argument.of(PARAM_LABELS, TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(ORDER_BY, "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of(STATES, "[PullRequestState!]", filter.states(), GitHubPullRequestState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return pullRequests(
                paging, GitHubRepositoryPullRequestsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Instant pushedAt() {
        return cursor.scalar("pushedAt", LeafType.INSTANT);
    }

    @Override
    public boolean rebaseMergeAllowed() {
        return cursor.requiredScalar("rebaseMergeAllowed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> recentProjects(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "recentProjects",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ref(
            final String qualifiedName, final Function<GitHubRefSelector, R> selection) {
        requireNonNull(qualifiedName, "qualifiedName");
        return cursor.object(
                "ref",
                child -> selection.apply(new GitHubRefSelectorImpl(child)),
                Argument.of("qualifiedName", TYPE_STRING_NON_NULL, qualifiedName));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> refs(
            final String refPrefix,
            final Paging paging,
            final GitHubRepositoryRefsFilter filter,
            final Function<GitHubRefSelector, R> selection) {
        requireNonNull(refPrefix, "refPrefix");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "refs",
                child -> selection.apply(new GitHubRefSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("direction", "OrderDirection", filter.direction(), GitHubOrderDirection::value),
                Argument.of(ORDER_BY, "RefOrder", filter.orderBy(), GitHubRefOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of("refPrefix", TYPE_STRING_NON_NULL, refPrefix));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> refs(
            final String refPrefix, final Paging paging, final Function<GitHubRefSelector, R> selection) {
        return refs(
                refPrefix, paging, GitHubRepositoryRefsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R release(
            final String tagName, final Function<GitHubReleaseSelector, R> selection) {
        requireNonNull(tagName, "tagName");
        return cursor.object(
                "release",
                child -> selection.apply(new GitHubReleaseSelectorImpl(child)),
                Argument.of("tagName", TYPE_STRING_NON_NULL, tagName));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> releases(
            final Paging paging,
            final GitHubRepositoryReleasesFilter filter,
            final Function<GitHubReleaseSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "releases",
                child -> selection.apply(new GitHubReleaseSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "ReleaseOrder", filter.orderBy(), GitHubReleaseOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> releases(
            final Paging paging, final Function<GitHubReleaseSelector, R> selection) {
        return releases(paging, GitHubRepositoryReleasesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryCopilotCodeReviewSettings(
            final Function<GitHubRepositoryCopilotCodeReviewSettingsSelector, R> selection) {
        return cursor.object(
                "repositoryCopilotCodeReviewSettings",
                child -> selection.apply(new GitHubRepositoryCopilotCodeReviewSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryCustomPropertyValue(
            final String propertyName, final Function<GitHubRepositoryCustomPropertyValueSelector, R> selection) {
        requireNonNull(propertyName, "propertyName");
        return cursor.object(
                "repositoryCustomPropertyValue",
                child -> selection.apply(new GitHubRepositoryCustomPropertyValueSelectorImpl(child)),
                Argument.of("propertyName", TYPE_STRING_NON_NULL, propertyName));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryCustomPropertyValues(
            final Paging paging, final Function<GitHubRepositoryCustomPropertyValueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "repositoryCustomPropertyValues",
                child -> selection.apply(new GitHubRepositoryCustomPropertyValueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryTopics(
            final Paging paging, final Function<GitHubRepositoryTopicSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "repositoryTopics",
                child -> selection.apply(new GitHubRepositoryTopicSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ruleset(
            final int databaseId,
            final GitHubRepositoryRulesetFilter filter,
            final Function<GitHubRepositoryRulesetSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "ruleset",
                child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)),
                Argument.of("databaseId", TYPE_INT_NON_NULL, databaseId),
                Argument.of("includeParents", TYPE_BOOLEAN, filter.includeParents()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ruleset(
            final int databaseId, final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return ruleset(
                databaseId, GitHubRepositoryRulesetFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rulesets(
            final Paging paging,
            final GitHubRepositoryRulesetsFilter filter,
            final Function<GitHubRepositoryRulesetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "rulesets",
                child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("includeParents", TYPE_BOOLEAN, filter.includeParents()),
                Argument.of(
                        "targets",
                        "[RepositoryRulesetTarget!]",
                        filter.targets(),
                        GitHubRepositoryRulesetTarget::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rulesets(
            final Paging paging, final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return rulesets(paging, GitHubRepositoryRulesetsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String securityPolicyUrl() {
        return cursor.scalar("securityPolicyUrl", LeafType.STRING);
    }

    @Override
    public String shortDescriptionHTML(final GitHubRepositoryShortDescriptionHTMLFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "shortDescriptionHTML", LeafType.STRING, Argument.of("limit", "Int", filter.limit()));
    }

    @Override
    public String shortDescriptionHTML() {
        return shortDescriptionHTML(
                GitHubRepositoryShortDescriptionHTMLFilterBuilder.builder().build());
    }

    @Override
    public boolean squashMergeAllowed() {
        return cursor.requiredScalar("squashMergeAllowed", LeafType.BOOLEAN);
    }

    @Override
    public GitHubSquashMergeCommitMessage squashMergeCommitMessage() {
        return cursor.requiredScalar(
                "squashMergeCommitMessage",
                LeafType.ofEnum(GitHubSquashMergeCommitMessage::of, GitHubSquashMergeCommitMessage.BLANK));
    }

    @Override
    public GitHubSquashMergeCommitTitle squashMergeCommitTitle() {
        return cursor.requiredScalar(
                "squashMergeCommitTitle",
                LeafType.ofEnum(GitHubSquashMergeCommitTitle::of, GitHubSquashMergeCommitTitle.COMMIT_OR_PR_TITLE));
    }

    @Deprecated
    @Override
    public boolean squashPrTitleUsedAsDefault() {
        return cursor.requiredScalar("squashPrTitleUsedAsDefault", LeafType.BOOLEAN);
    }

    @Override
    public String sshUrl() {
        return cursor.requiredScalar("sshUrl", LeafType.STRING);
    }

    @Override
    public int stargazerCount() {
        return cursor.requiredScalar("stargazerCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging,
            final GitHubRepositoryStargazersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "stargazers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "StarOrder", filter.orderBy(), GitHubStarOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return stargazers(
                paging, GitHubRepositoryStargazersFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> submodules(
            final Paging paging, final Function<GitHubSubmoduleSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "submodules",
                child -> selection.apply(new GitHubSubmoduleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedActors(
            final List<GitHubRepositorySuggestedActorFilter> capabilities,
            final Paging paging,
            final GitHubRepositorySuggestedActorsFilter filter,
            final Function<GitHubActorSelector, R> selection) {
        requireNonNull(capabilities, "capabilities");
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "suggestedActors",
                child -> selection.apply(new GitHubActorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "capabilities",
                        "[RepositorySuggestedActorFilter!]!",
                        capabilities,
                        GitHubRepositorySuggestedActorFilter::value),
                Argument.of("loginNames", TYPE_STRING, filter.loginNames()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedActors(
            final List<GitHubRepositorySuggestedActorFilter> capabilities,
            final Paging paging,
            final Function<GitHubActorSelector, R> selection) {
        return suggestedActors(
                capabilities,
                paging,
                GitHubRepositorySuggestedActorsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable String tempCloneToken() {
        return cursor.scalar("tempCloneToken", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R templateRepository(
            final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("templateRepository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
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
    public boolean usesCustomOpenGraphImage() {
        return cursor.requiredScalar("usesCustomOpenGraphImage", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanAdminister() {
        return cursor.requiredScalar("viewerCanAdminister", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanCreateIssues() {
        return cursor.requiredScalar("viewerCanCreateIssues", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public boolean viewerCanCreateProjects() {
        return cursor.requiredScalar("viewerCanCreateProjects", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSeeIssueFields() {
        return cursor.requiredScalar("viewerCanSeeIssueFields", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSubscribe() {
        return cursor.requiredScalar("viewerCanSubscribe", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdateTopics() {
        return cursor.requiredScalar("viewerCanUpdateTopics", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R viewerContentWarning(
            final Function<GitHubContentWarningSelector, R> selection) {
        return cursor.object(
                "viewerContentWarning", child -> selection.apply(new GitHubContentWarningSelectorImpl(child)));
    }

    @Override
    public @Nullable String viewerDefaultCommitEmail() {
        return cursor.scalar("viewerDefaultCommitEmail", LeafType.STRING);
    }

    @Override
    public GitHubPullRequestMergeMethod viewerDefaultMergeMethod() {
        return cursor.requiredScalar(
                "viewerDefaultMergeMethod",
                LeafType.ofEnum(GitHubPullRequestMergeMethod::of, GitHubPullRequestMergeMethod.MERGE));
    }

    @Override
    public boolean viewerHasStarred() {
        return cursor.requiredScalar("viewerHasStarred", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitHubRepositoryPermission viewerPermission() {
        return cursor.scalar(
                "viewerPermission", LeafType.ofEnum(GitHubRepositoryPermission::of, GitHubRepositoryPermission.ADMIN));
    }

    @Override
    public List<String> viewerPossibleCommitEmails() {
        return cursor.scalarList("viewerPossibleCommitEmails", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubSubscriptionState viewerSubscription() {
        return cursor.scalar(
                "viewerSubscription", LeafType.ofEnum(GitHubSubscriptionState::of, GitHubSubscriptionState.IGNORED));
    }

    @Override
    public GitHubRepositoryVisibility visibility() {
        return cursor.requiredScalar(
                "visibility", LeafType.ofEnum(GitHubRepositoryVisibility::of, GitHubRepositoryVisibility.INTERNAL));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilityAlert(
            final int number, final Function<GitHubRepositoryVulnerabilityAlertSelector, R> selection) {
        return cursor.object(
                "vulnerabilityAlert",
                child -> selection.apply(new GitHubRepositoryVulnerabilityAlertSelectorImpl(child)),
                Argument.of(PARAM_NUMBER, TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityAlerts(
            final Paging paging,
            final GitHubRepositoryVulnerabilityAlertsFilter filter,
            final Function<GitHubRepositoryVulnerabilityAlertSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilityAlerts",
                child -> selection.apply(new GitHubRepositoryVulnerabilityAlertSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "classifications",
                        "[SecurityAdvisoryClassification!]",
                        filter.classifications(),
                        GitHubSecurityAdvisoryClassification::value),
                Argument.of(
                        "dependencyScopes",
                        "[RepositoryVulnerabilityAlertDependencyScope!]",
                        filter.dependencyScopes(),
                        GitHubRepositoryVulnerabilityAlertDependencyScope::value),
                Argument.of(
                        STATES,
                        "[RepositoryVulnerabilityAlertState!]",
                        filter.states(),
                        GitHubRepositoryVulnerabilityAlertState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityAlerts(
            final Paging paging, final Function<GitHubRepositoryVulnerabilityAlertSelector, R> selection) {
        return vulnerabilityAlerts(
                paging,
                GitHubRepositoryVulnerabilityAlertsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> watchers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "watchers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean webCommitSignoffRequired() {
        return cursor.requiredScalar("webCommitSignoffRequired", LeafType.BOOLEAN);
    }
}
