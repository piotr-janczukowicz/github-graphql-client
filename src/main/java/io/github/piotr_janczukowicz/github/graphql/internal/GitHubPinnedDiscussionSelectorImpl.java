package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionGradient;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionPattern;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPinnedDiscussionSelectorImpl implements GitHubPinnedDiscussionSelector {

    private final Cursor cursor;

    GitHubPinnedDiscussionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R discussion(final Function<GitHubDiscussionSelector, R> selection) {
        return cursor.requiredObject("discussion", child -> selection.apply(new GitHubDiscussionSelectorImpl(child)));
    }

    @Override
    public List<String> gradientStopColors() {
        return cursor.requiredScalarList("gradientStopColors", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubPinnedDiscussionPattern pattern() {
        return cursor.requiredScalar(
                "pattern",
                LeafType.ofEnum(GitHubPinnedDiscussionPattern::of, GitHubPinnedDiscussionPattern.CHEVRON_UP));
    }

    @Override
    public <R extends @Nullable Object> R pinnedBy(final Function<GitHubActorSelector, R> selection) {
        return cursor.requiredObject("pinnedBy", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubPinnedDiscussionGradient preconfiguredGradient() {
        return cursor.scalar(
                "preconfiguredGradient",
                LeafType.ofEnum(GitHubPinnedDiscussionGradient::of, GitHubPinnedDiscussionGradient.BLUE_MINT));
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
