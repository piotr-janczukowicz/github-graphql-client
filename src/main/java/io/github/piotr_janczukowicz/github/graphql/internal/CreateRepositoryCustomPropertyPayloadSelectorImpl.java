package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.CreateRepositoryCustomPropertyPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCustomPropertySelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class CreateRepositoryCustomPropertyPayloadSelectorImpl implements CreateRepositoryCustomPropertyPayloadSelector {

    private final Cursor cursor;

    CreateRepositoryCustomPropertyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.get("clientMutationId", ScalarType.STRING);
    }

    @Override
    public <R> @Nullable R repositoryCustomProperty(final Function<RepositoryCustomPropertySelector, R> selection) {
        return cursor.object(
                "repositoryCustomProperty", child -> selection.apply(new RepositoryCustomPropertySelectorImpl(child)));
    }
}
