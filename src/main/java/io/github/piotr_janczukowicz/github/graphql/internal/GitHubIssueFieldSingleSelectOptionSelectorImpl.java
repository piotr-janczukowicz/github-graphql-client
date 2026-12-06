package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitHubIssueFieldSingleSelectOptionSelectorImpl implements GitHubIssueFieldSingleSelectOptionSelector {

    private final Cursor cursor;

    GitHubIssueFieldSingleSelectOptionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubIssueFieldSingleSelectOptionColor color() {
        return cursor.requiredScalar(
                "color",
                LeafType.ofEnum(
                        GitHubIssueFieldSingleSelectOptionColor::of, GitHubIssueFieldSingleSelectOptionColor.BLUE));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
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
    public @Nullable Integer priority() {
        return cursor.scalar("priority", LeafType.INT);
    }
}
