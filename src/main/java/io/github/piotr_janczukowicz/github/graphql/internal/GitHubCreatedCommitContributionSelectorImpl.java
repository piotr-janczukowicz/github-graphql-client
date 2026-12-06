package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedCommitContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreatedCommitContributionSelectorImpl implements GitHubCreatedCommitContributionSelector {

    private final Cursor cursor;

    GitHubCreatedCommitContributionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int commitCount() {
        return cursor.requiredScalar("commitCount", LeafType.INT);
    }

    @Override
    public boolean isRestricted() {
        return cursor.requiredScalar("isRestricted", LeafType.BOOLEAN);
    }

    @Override
    public Instant occurredAt() {
        return cursor.requiredScalar("occurredAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
