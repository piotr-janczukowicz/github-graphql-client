package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateCheckSuitePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateCheckSuitePayloadSelectorImpl implements GitHubCreateCheckSuitePayloadSelector {

    private final Cursor cursor;

    GitHubCreateCheckSuitePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R checkSuite(final Function<GitHubCheckSuiteSelector, R> selection) {
        return cursor.object("checkSuite", child -> selection.apply(new GitHubCheckSuiteSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }
}
