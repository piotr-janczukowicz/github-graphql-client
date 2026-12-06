package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldNumberValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueFieldNumberValueSelectorImpl implements GitHubIssueFieldNumberValueSelector {

    private final Cursor cursor;

    GitHubIssueFieldNumberValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R field(final Function<GitHubIssueFieldsSelector, R> selection) {
        return cursor.object("field", child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public double value() {
        return cursor.requiredScalar("value", LeafType.FLOAT);
    }
}
