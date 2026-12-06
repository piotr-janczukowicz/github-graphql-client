package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissalAllowanceActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissalAllowanceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReviewDismissalAllowanceSelectorImpl implements GitHubReviewDismissalAllowanceSelector {

    private final Cursor cursor;

    GitHubReviewDismissalAllowanceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(
            final Function<GitHubReviewDismissalAllowanceActorSelector, R> selection) {
        return cursor.object(
                "actor", child -> selection.apply(new GitHubReviewDismissalAllowanceActorSelectorImpl(child)));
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
