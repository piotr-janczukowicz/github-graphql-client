package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleConflictSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubBranchProtectionRuleConflictSelectorImpl implements GitHubBranchProtectionRuleConflictSelector {

    private final Cursor cursor;

    GitHubBranchProtectionRuleConflictSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branchProtectionRule(
            final Function<GitHubBranchProtectionRuleSelector, R> selection) {
        return cursor.object(
                "branchProtectionRule", child -> selection.apply(new GitHubBranchProtectionRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R conflictingBranchProtectionRule(
            final Function<GitHubBranchProtectionRuleSelector, R> selection) {
        return cursor.object(
                "conflictingBranchProtectionRule",
                child -> selection.apply(new GitHubBranchProtectionRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ref(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("ref", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }
}
