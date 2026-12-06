package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreatedIssueContributionSelectorImpl implements GitHubCreatedIssueContributionSelector {

    private final Cursor cursor;

    GitHubCreatedIssueContributionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean isRestricted() {
        return cursor.requiredScalar("isRestricted", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitHubIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitHubIssueSelectorImpl(child)));
    }

    @Override
    public Instant occurredAt() {
        return cursor.requiredScalar("occurredAt", LeafType.INSTANT);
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
