package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsGoalKind;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsGoalSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorsGoalSelectorImpl implements GitHubSponsorsGoalSelector {

    private final Cursor cursor;

    GitHubSponsorsGoalSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public GitHubSponsorsGoalKind kind() {
        return cursor.requiredScalar(
                "kind", LeafType.ofEnum(GitHubSponsorsGoalKind::of, GitHubSponsorsGoalKind.MONTHLY_SPONSORSHIP_AMOUNT));
    }

    @Override
    public int percentComplete() {
        return cursor.requiredScalar("percentComplete", LeafType.INT);
    }

    @Override
    public int targetValue() {
        return cursor.requiredScalar("targetValue", LeafType.INT);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }
}
