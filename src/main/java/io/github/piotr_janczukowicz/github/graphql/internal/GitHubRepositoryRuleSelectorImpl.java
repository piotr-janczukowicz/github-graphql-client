package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRulesetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRuleParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryRuleSelectorImpl implements GitHubRepositoryRuleSelector {

    private final Cursor cursor;

    GitHubRepositoryRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R parameters(
            final Function<GitHubRuleParametersSelector, R> selection) {
        return cursor.object("parameters", child -> selection.apply(new GitHubRuleParametersSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryRuleset(
            final Function<GitHubRepositoryRulesetSelector, R> selection) {
        return cursor.object(
                "repositoryRuleset", child -> selection.apply(new GitHubRepositoryRulesetSelectorImpl(child)));
    }

    @Override
    public GitHubRepositoryRuleType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitHubRepositoryRuleType::of, GitHubRepositoryRuleType.AUTHORIZATION));
    }
}
