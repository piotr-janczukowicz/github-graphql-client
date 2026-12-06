package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubBranchProtectionRuleConflictSelector {

    <R extends @Nullable Object> @Nullable R branchProtectionRule(
            Function<GitHubBranchProtectionRuleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R conflictingBranchProtectionRule(
            Function<GitHubBranchProtectionRuleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ref(Function<GitHubRefSelector, R> selection);
}
