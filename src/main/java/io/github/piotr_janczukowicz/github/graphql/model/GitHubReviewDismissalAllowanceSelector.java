package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReviewDismissalAllowanceSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubReviewDismissalAllowanceActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R branchProtectionRule(
            Function<GitHubBranchProtectionRuleSelector, R> selection);

    String id();
}
