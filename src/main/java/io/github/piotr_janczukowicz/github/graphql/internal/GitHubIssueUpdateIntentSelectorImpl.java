package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueEventConfidenceLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubIssueUpdateIntentSelectorImpl implements GitHubIssueUpdateIntentSelector {

    private final Cursor cursor;

    GitHubIssueUpdateIntentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubIssueEventConfidenceLevel confidence() {
        return cursor.scalar(
                "confidence",
                LeafType.ofEnum(GitHubIssueEventConfidenceLevel::of, GitHubIssueEventConfidenceLevel.HIGH));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String intentId() {
        return cursor.scalar("intentId", LeafType.STRING);
    }

    @Override
    public @Nullable String rationale() {
        return cursor.scalar("rationale", LeafType.STRING);
    }
}
