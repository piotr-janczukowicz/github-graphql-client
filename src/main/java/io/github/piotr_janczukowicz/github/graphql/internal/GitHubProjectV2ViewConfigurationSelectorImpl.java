package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ViewConfigurationSelectorImpl implements GitHubProjectV2ViewConfigurationSelector {

    private final Cursor cursor;

    GitHubProjectV2ViewConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> visibleFields(
            final Paging paging, final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "visibleFields",
                child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
