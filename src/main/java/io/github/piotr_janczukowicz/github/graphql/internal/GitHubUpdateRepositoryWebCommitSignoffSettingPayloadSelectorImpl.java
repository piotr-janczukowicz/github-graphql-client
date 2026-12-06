package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateRepositoryWebCommitSignoffSettingPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateRepositoryWebCommitSignoffSettingPayloadSelectorImpl
        implements GitHubUpdateRepositoryWebCommitSignoffSettingPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateRepositoryWebCommitSignoffSettingPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
