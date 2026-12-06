package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPushSelectorImpl implements GitHubPushSelector {

    private final Cursor cursor;

    GitHubPushSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String nextSha() {
        return cursor.scalar("nextSha", LeafType.STRING);
    }

    @Override
    public String permalink() {
        return cursor.requiredScalar("permalink", LeafType.STRING);
    }

    @Override
    public @Nullable String previousSha() {
        return cursor.scalar("previousSha", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R pusher(final Function<GitHubActorSelector, R> selection) {
        return cursor.requiredObject("pusher", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
