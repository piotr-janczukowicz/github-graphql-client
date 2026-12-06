package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldUserValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemFieldUserValueSelectorImpl implements GitHubProjectV2ItemFieldUserValueSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemFieldUserValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "users",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
