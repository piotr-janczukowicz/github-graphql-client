package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface PushAllowanceSelector {

    <R> @Nullable R actor(Function<PushAllowanceActorSelector, R> selection);

    <R> @Nullable R branchProtectionRule(Function<BranchProtectionRuleSelector, R> selection);

    String id();
}
