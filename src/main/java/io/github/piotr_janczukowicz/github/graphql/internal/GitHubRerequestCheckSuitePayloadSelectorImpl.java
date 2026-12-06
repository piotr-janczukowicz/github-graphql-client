package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRerequestCheckSuitePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRerequestCheckSuitePayloadSelectorImpl implements GitHubRerequestCheckSuitePayloadSelector {

    private final Cursor cursor;

    GitHubRerequestCheckSuitePayloadSelectorImpl(final Cursor cursor) {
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
