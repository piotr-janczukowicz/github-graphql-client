package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutoMergeRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAutoMergeRequestSelectorImpl implements GitHubAutoMergeRequestSelector {

    private final Cursor cursor;

    GitHubAutoMergeRequestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String authorEmail() {
        return cursor.scalar("authorEmail", LeafType.STRING);
    }

    @Override
    public @Nullable String commitBody() {
        return cursor.scalar("commitBody", LeafType.STRING);
    }

    @Override
    public @Nullable String commitHeadline() {
        return cursor.scalar("commitHeadline", LeafType.STRING);
    }

    @Override
    public @Nullable Instant enabledAt() {
        return cursor.scalar("enabledAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enabledBy(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("enabledBy", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public GitHubPullRequestMergeMethod mergeMethod() {
        return cursor.requiredScalar(
                "mergeMethod", LeafType.ofEnum(GitHubPullRequestMergeMethod::of, GitHubPullRequestMergeMethod.MERGE));
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }
}
