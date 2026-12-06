package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubOrganizationPropertyTargetDefinitionSelectorImpl
        implements GitHubOrganizationPropertyTargetDefinitionSelector {

    private final Cursor cursor;

    GitHubOrganizationPropertyTargetDefinitionSelectorImpl(final Cursor cursor) {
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
}
