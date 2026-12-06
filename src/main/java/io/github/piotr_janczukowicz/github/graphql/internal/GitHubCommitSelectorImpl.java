package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlameSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitAssociatedPullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitAssociatedPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitAuthor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCheckSuitesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCheckSuitesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitDeploymentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitHistoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitHistoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubmoduleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCommitSelectorImpl implements GitHubCommitSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_PATH = "path";

    private final Cursor cursor;

    GitHubCommitSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String abbreviatedOid() {
        return cursor.requiredScalar("abbreviatedOid", LeafType.STRING);
    }

    @Override
    public int additions() {
        return cursor.requiredScalar("additions", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> associatedPullRequests(
            final Paging paging,
            final GitHubCommitAssociatedPullRequestsFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "associatedPullRequests",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("orderBy", "PullRequestOrder", filter.orderBy(), GitHubPullRequestOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> associatedPullRequests(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return associatedPullRequests(
                paging,
                GitHubCommitAssociatedPullRequestsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitHubGitActorSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitHubGitActorSelectorImpl(child)));
    }

    @Override
    public boolean authoredByCommitter() {
        return cursor.requiredScalar("authoredByCommitter", LeafType.BOOLEAN);
    }

    @Override
    public Instant authoredDate() {
        return cursor.requiredScalar("authoredDate", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> authors(
            final Paging paging, final Function<GitHubGitActorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "authors",
                child -> selection.apply(new GitHubGitActorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R blame(final String path, final Function<GitHubBlameSelector, R> selection) {
        requireNonNull(path, PARAM_PATH);
        return cursor.requiredObject(
                "blame",
                child -> selection.apply(new GitHubBlameSelectorImpl(child)),
                Argument.of(PARAM_PATH, "String!", path));
    }

    @Deprecated
    @Override
    public int changedFiles() {
        return cursor.requiredScalar("changedFiles", LeafType.INT);
    }

    @Override
    public @Nullable Integer changedFilesIfAvailable() {
        return cursor.scalar("changedFilesIfAvailable", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> checkSuites(
            final Paging paging,
            final GitHubCommitCheckSuitesFilter filter,
            final Function<GitHubCheckSuiteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "checkSuites",
                child -> selection.apply(new GitHubCheckSuiteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("filterBy", "CheckSuiteFilter", filter.filterBy(), GitHubCheckSuiteFilter::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> checkSuites(
            final Paging paging, final Function<GitHubCheckSuiteSelector, R> selection) {
        return checkSuites(
                paging, GitHubCommitCheckSuitesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> comments(
            final Paging paging, final Function<GitHubCommitCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "comments",
                child -> selection.apply(new GitHubCommitCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String commitResourcePath() {
        return cursor.requiredScalar("commitResourcePath", LeafType.STRING);
    }

    @Override
    public String commitUrl() {
        return cursor.requiredScalar("commitUrl", LeafType.STRING);
    }

    @Override
    public Instant committedDate() {
        return cursor.requiredScalar("committedDate", LeafType.INSTANT);
    }

    @Override
    public boolean committedViaWeb() {
        return cursor.requiredScalar("committedViaWeb", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R committer(final Function<GitHubGitActorSelector, R> selection) {
        return cursor.object("committer", child -> selection.apply(new GitHubGitActorSelectorImpl(child)));
    }

    @Override
    public int deletions() {
        return cursor.requiredScalar("deletions", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging,
            final GitHubCommitDeploymentsFilter filter,
            final Function<GitHubDeploymentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "deployments",
                child -> selection.apply(new GitHubDeploymentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("environments", "[String!]", filter.environments()),
                Argument.of("orderBy", "DeploymentOrder", filter.orderBy(), GitHubDeploymentOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging, final Function<GitHubDeploymentSelector, R> selection) {
        return deployments(
                paging, GitHubCommitDeploymentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R file(
            final String path, final Function<GitHubTreeEntrySelector, R> selection) {
        requireNonNull(path, PARAM_PATH);
        return cursor.object(
                "file",
                child -> selection.apply(new GitHubTreeEntrySelectorImpl(child)),
                Argument.of(PARAM_PATH, "String!", path));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> history(
            final Paging paging,
            final GitHubCommitHistoryFilter filter,
            final Function<GitHubCommitSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "history",
                child -> selection.apply(new GitHubCommitSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("author", "CommitAuthor", filter.author(), GitHubCommitAuthor::toVariable),
                Argument.of(PARAM_PATH, TYPE_STRING, filter.path()),
                Argument.of("since", "GitTimestamp", filter.since()),
                Argument.of("until", "GitTimestamp", filter.until()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> history(
            final Paging paging, final Function<GitHubCommitSelector, R> selection) {
        return history(paging, GitHubCommitHistoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String messageBody() {
        return cursor.requiredScalar("messageBody", LeafType.STRING);
    }

    @Override
    public String messageBodyHTML() {
        return cursor.requiredScalar("messageBodyHTML", LeafType.STRING);
    }

    @Override
    public String messageHeadline() {
        return cursor.requiredScalar("messageHeadline", LeafType.STRING);
    }

    @Override
    public String messageHeadlineHTML() {
        return cursor.requiredScalar("messageHeadlineHTML", LeafType.STRING);
    }

    @Override
    public String oid() {
        return cursor.requiredScalar("oid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R onBehalfOf(
            final Function<GitHubOrganizationSelector, R> selection) {
        return cursor.object("onBehalfOf", child -> selection.apply(new GitHubOrganizationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> parents(
            final Paging paging, final Function<GitHubCommitSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "parents",
                child -> selection.apply(new GitHubCommitSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated
    @Override
    public @Nullable Instant pushedDate() {
        return cursor.scalar("pushedDate", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R signature(final Function<GitHubGitSignatureSelector, R> selection) {
        return cursor.object("signature", child -> selection.apply(new GitHubGitSignatureSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(final Function<GitHubStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitHubStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statusCheckRollup(
            final Function<GitHubStatusCheckRollupSelector, R> selection) {
        return cursor.object(
                "statusCheckRollup", child -> selection.apply(new GitHubStatusCheckRollupSelectorImpl(child)));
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
    public String tarballUrl() {
        return cursor.requiredScalar("tarballUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R tree(final Function<GitHubTreeSelector, R> selection) {
        return cursor.requiredObject("tree", child -> selection.apply(new GitHubTreeSelectorImpl(child)));
    }

    @Override
    public String treeResourcePath() {
        return cursor.requiredScalar("treeResourcePath", LeafType.STRING);
    }

    @Override
    public String treeUrl() {
        return cursor.requiredScalar("treeUrl", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public boolean viewerCanSubscribe() {
        return cursor.requiredScalar("viewerCanSubscribe", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitHubSubscriptionState viewerSubscription() {
        return cursor.scalar(
                "viewerSubscription", LeafType.ofEnum(GitHubSubscriptionState::of, GitHubSubscriptionState.IGNORED));
    }

    @Override
    public String zipballUrl() {
        return cursor.requiredScalar("zipballUrl", LeafType.STRING);
    }
}
