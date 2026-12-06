package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldMultiSelectValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueFieldMultiSelectValueSelectorImpl implements GitHubIssueFieldMultiSelectValueSelector {

    private final Cursor cursor;

    GitHubIssueFieldMultiSelectValueSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> options(
            final Function<GitHubIssueFieldSingleSelectOptionSelector, R> selection) {
        return cursor.requiredList(
                "options", child -> selection.apply(new GitHubIssueFieldSingleSelectOptionSelectorImpl(child)));
    }

    @Override
    public @Nullable String value() {
        return cursor.scalar("value", LeafType.STRING);
    }
}
