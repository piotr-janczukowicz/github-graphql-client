package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitHubPropertyTargetDefinitionSelectorImpl implements GitHubPropertyTargetDefinitionSelector {

    private final Cursor cursor;

    GitHubPropertyTargetDefinitionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<String> propertyValues() {
        return cursor.requiredScalarList("propertyValues", LeafType.STRING);
    }

    @Override
    public @Nullable String source() {
        return cursor.scalar("source", LeafType.STRING);
    }
}
