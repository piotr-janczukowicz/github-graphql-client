package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateRepositoryRulesetPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateRepositoryRulesetPayloadSelectorImpl implements GitHubCreateRepositoryRulesetPayloadSelector {

    private final Cursor cursor;

    GitHubCreateRepositoryRulesetPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ruleset(
            final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return cursor.object("ruleset", child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)));
    }
}
