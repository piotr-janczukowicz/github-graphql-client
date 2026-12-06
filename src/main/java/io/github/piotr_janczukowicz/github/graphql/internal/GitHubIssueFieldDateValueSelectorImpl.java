package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueFieldDateValueSelectorImpl implements GitHubIssueFieldDateValueSelector {

    private final Cursor cursor;

    GitHubIssueFieldDateValueSelectorImpl(final Cursor cursor) {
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
    public String value() {
        return cursor.requiredScalar("value", LeafType.STRING);
    }
}
