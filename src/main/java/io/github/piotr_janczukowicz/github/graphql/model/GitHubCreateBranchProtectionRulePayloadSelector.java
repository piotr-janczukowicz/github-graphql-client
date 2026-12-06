package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateBranchProtectionRulePayloadSelector {

    <R extends @Nullable Object> @Nullable R branchProtectionRule(
            Function<GitHubBranchProtectionRuleSelector, R> selection);

    @Nullable String clientMutationId();
}
