package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldReviewerValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequestedReviewerSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemFieldReviewerValueSelectorImpl implements GitHubProjectV2ItemFieldReviewerValueSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemFieldReviewerValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewers(
            final Paging paging, final Function<GitHubRequestedReviewerSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "reviewers",
                child -> selection.apply(new GitHubRequestedReviewerSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
