package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushAllowanceActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushAllowanceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPushAllowanceSelectorImpl implements GitHubPushAllowanceSelector {

    private final Cursor cursor;

    GitHubPushAllowanceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(
            final Function<GitHubPushAllowanceActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubPushAllowanceActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branchProtectionRule(
            final Function<GitHubBranchProtectionRuleSelector, R> selection) {
        return cursor.object(
                "branchProtectionRule", child -> selection.apply(new GitHubBranchProtectionRuleSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }
}
