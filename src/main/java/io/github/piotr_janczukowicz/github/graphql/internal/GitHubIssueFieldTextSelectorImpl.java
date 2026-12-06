package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDataType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldTextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldVisibility;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitHubIssueFieldTextSelectorImpl implements GitHubIssueFieldTextSelector {

    private final Cursor cursor;

    GitHubIssueFieldTextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public GitHubIssueFieldDataType dataType() {
        return cursor.requiredScalar(
                "dataType", LeafType.ofEnum(GitHubIssueFieldDataType::of, GitHubIssueFieldDataType.DATE));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitHubIssueFieldVisibility visibility() {
        return cursor.requiredScalar(
                "visibility", LeafType.ofEnum(GitHubIssueFieldVisibility::of, GitHubIssueFieldVisibility.ALL));
    }
}
