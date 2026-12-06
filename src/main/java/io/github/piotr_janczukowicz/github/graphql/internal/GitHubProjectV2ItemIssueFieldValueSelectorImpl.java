package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2IssueFieldValuesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemIssueFieldValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemIssueFieldValueSelectorImpl implements GitHubProjectV2ItemIssueFieldValueSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemIssueFieldValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueFieldValue(
            final Function<GitHubProjectV2IssueFieldValuesSelector, R> selection) {
        return cursor.object(
                "issueFieldValue", child -> selection.apply(new GitHubProjectV2IssueFieldValuesSelectorImpl(child)));
    }
}
