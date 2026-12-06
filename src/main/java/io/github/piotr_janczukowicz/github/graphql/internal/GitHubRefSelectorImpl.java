package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefAssociatedPullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefAssociatedPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefRulesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefRulesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefUpdateRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRefSelectorImpl implements GitHubRefSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubRefSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> associatedPullRequests(
            final Paging paging,
            final GitHubRefAssociatedPullRequestsFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "associatedPullRequests",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("baseRefName", TYPE_STRING, filter.baseRefName()),
                Argument.of("headRefName", TYPE_STRING, filter.headRefName()),
                Argument.of("labels", "[String!]", filter.labels()),
                Argument.of("orderBy", "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of("states", "[PullRequestState!]", filter.states(), GitHubPullRequestState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> associatedPullRequests(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return associatedPullRequests(
                paging, GitHubRefAssociatedPullRequestsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branchProtectionRule(
            final Function<GitHubBranchProtectionRuleSelector, R> selection) {
        return cursor.object(
                "branchProtectionRule", child -> selection.apply(new GitHubBranchProtectionRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R compare(
            final String headRef, final Function<GitHubComparisonSelector, R> selection) {
        requireNonNull(headRef, "headRef");
        return cursor.object(
                "compare",
                child -> selection.apply(new GitHubComparisonSelectorImpl(child)),
                Argument.of("headRef", "String!", headRef));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String prefix() {
        return cursor.requiredScalar("prefix", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R refUpdateRule(
            final Function<GitHubRefUpdateRuleSelector, R> selection) {
        return cursor.object("refUpdateRule", child -> selection.apply(new GitHubRefUpdateRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rules(
            final Paging paging,
            final GitHubRefRulesFilter filter,
            final Function<GitHubRepositoryRuleSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "rules",
                child -> selection.apply(new GitHubRepositoryRuleSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("orderBy", "RepositoryRuleOrder", filter.orderBy(), GitHubRepositoryRuleOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rules(
            final Paging paging, final Function<GitHubRepositoryRuleSelector, R> selection) {
        return rules(paging, GitHubRefRulesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R target(final Function<GitHubGitObjectSelector, R> selection) {
        return cursor.object("target", child -> selection.apply(new GitHubGitObjectSelectorImpl(child)));
    }
}
