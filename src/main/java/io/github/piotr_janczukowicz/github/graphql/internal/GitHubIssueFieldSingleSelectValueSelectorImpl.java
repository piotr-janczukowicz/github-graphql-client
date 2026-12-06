package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectOptionColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldSingleSelectValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueFieldSingleSelectValueSelectorImpl implements GitHubIssueFieldSingleSelectValueSelector {

    private final Cursor cursor;

    GitHubIssueFieldSingleSelectValueSelectorImpl(final Cursor cursor) {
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
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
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
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String optionId() {
        return cursor.scalar("optionId", LeafType.STRING);
    }

    @Override
    public String value() {
        return cursor.requiredScalar("value", LeafType.STRING);
    }
}
