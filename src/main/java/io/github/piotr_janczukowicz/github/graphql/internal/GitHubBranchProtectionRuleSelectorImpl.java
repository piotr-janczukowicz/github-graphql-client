package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleConflictSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleMatchingRefsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleMatchingRefsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassForcePushAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassPullRequestAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredStatusCheckDescriptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissalAllowanceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubBranchProtectionRuleSelectorImpl implements GitHubBranchProtectionRuleSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitHubBranchProtectionRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowsDeletions() {
        return cursor.requiredScalar("allowsDeletions", LeafType.BOOLEAN);
    }

    @Override
    public boolean allowsForcePushes() {
        return cursor.requiredScalar("allowsForcePushes", LeafType.BOOLEAN);
    }

    @Override
    public boolean blocksCreations() {
        return cursor.requiredScalar("blocksCreations", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> branchProtectionRuleConflicts(
            final Paging paging, final Function<GitHubBranchProtectionRuleConflictSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "branchProtectionRuleConflicts",
                child -> selection.apply(new GitHubBranchProtectionRuleConflictSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> bypassForcePushAllowances(
            final Paging paging, final Function<GitHubBypassForcePushAllowanceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "bypassForcePushAllowances",
                child -> selection.apply(new GitHubBypassForcePushAllowanceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> bypassPullRequestAllowances(
            final Paging paging, final Function<GitHubBypassPullRequestAllowanceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "bypassPullRequestAllowances",
                child -> selection.apply(new GitHubBypassPullRequestAllowanceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public boolean dismissesStaleReviews() {
        return cursor.requiredScalar("dismissesStaleReviews", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isAdminEnforced() {
        return cursor.requiredScalar("isAdminEnforced", LeafType.BOOLEAN);
    }

    @Override
    public boolean lockAllowsFetchAndMerge() {
        return cursor.requiredScalar("lockAllowsFetchAndMerge", LeafType.BOOLEAN);
    }

    @Override
    public boolean lockBranch() {
        return cursor.requiredScalar("lockBranch", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> matchingRefs(
            final Paging paging,
            final GitHubBranchProtectionRuleMatchingRefsFilter filter,
            final Function<GitHubRefSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "matchingRefs",
                child -> selection.apply(new GitHubRefSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("query", TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> matchingRefs(
            final Paging paging, final Function<GitHubRefSelector, R> selection) {
        return matchingRefs(
                paging,
                GitHubBranchProtectionRuleMatchingRefsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public String pattern() {
        return cursor.requiredScalar("pattern", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pushAllowances(
            final Paging paging, final Function<GitHubPushAllowanceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "pushAllowances",
                child -> selection.apply(new GitHubPushAllowanceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public boolean requireLastPushApproval() {
        return cursor.requiredScalar("requireLastPushApproval", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer requiredApprovingReviewCount() {
        return cursor.scalar("requiredApprovingReviewCount", LeafType.INT);
    }

    @Override
    public List<String> requiredDeploymentEnvironments() {
        return cursor.scalarList("requiredDeploymentEnvironments", LeafType.STRING);
    }

    @Override
    public List<String> requiredStatusCheckContexts() {
        return cursor.scalarList("requiredStatusCheckContexts", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> requiredStatusChecks(
            final Function<GitHubRequiredStatusCheckDescriptionSelector, R> selection) {
        return cursor.list(
                "requiredStatusChecks",
                child -> selection.apply(new GitHubRequiredStatusCheckDescriptionSelectorImpl(child)));
    }

    @Override
    public boolean requiresApprovingReviews() {
        return cursor.requiredScalar("requiresApprovingReviews", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresCodeOwnerReviews() {
        return cursor.requiredScalar("requiresCodeOwnerReviews", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresCommitSignatures() {
        return cursor.requiredScalar("requiresCommitSignatures", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresConversationResolution() {
        return cursor.requiredScalar("requiresConversationResolution", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresDeployments() {
        return cursor.requiredScalar("requiresDeployments", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresLinearHistory() {
        return cursor.requiredScalar("requiresLinearHistory", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresStatusChecks() {
        return cursor.requiredScalar("requiresStatusChecks", LeafType.BOOLEAN);
    }

    @Override
    public boolean requiresStrictStatusChecks() {
        return cursor.requiredScalar("requiresStrictStatusChecks", LeafType.BOOLEAN);
    }

    @Override
    public boolean restrictsPushes() {
        return cursor.requiredScalar("restrictsPushes", LeafType.BOOLEAN);
    }

    @Override
    public boolean restrictsReviewDismissals() {
        return cursor.requiredScalar("restrictsReviewDismissals", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewDismissalAllowances(
            final Paging paging, final Function<GitHubReviewDismissalAllowanceSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "reviewDismissalAllowances",
                child -> selection.apply(new GitHubReviewDismissalAllowanceSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
