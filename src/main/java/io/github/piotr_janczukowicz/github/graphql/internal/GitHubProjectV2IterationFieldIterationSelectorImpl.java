package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2IterationFieldIterationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;

final class GitHubProjectV2IterationFieldIterationSelectorImpl
        implements GitHubProjectV2IterationFieldIterationSelector {

    private final Cursor cursor;

    GitHubProjectV2IterationFieldIterationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int duration() {
        return cursor.requiredScalar("duration", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public LocalDate startDate() {
        return cursor.requiredScalar("startDate", LeafType.LOCAL_DATE);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public String titleHTML() {
        return cursor.requiredScalar("titleHTML", LeafType.STRING);
    }
}
