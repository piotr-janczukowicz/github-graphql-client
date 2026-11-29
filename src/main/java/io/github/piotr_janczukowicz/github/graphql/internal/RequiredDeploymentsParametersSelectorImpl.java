package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.RequiredDeploymentsParametersSelector;
import java.util.List;

final class RequiredDeploymentsParametersSelectorImpl implements RequiredDeploymentsParametersSelector {

    private final Cursor cursor;

    RequiredDeploymentsParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> requiredDeploymentEnvironments() {
        return cursor.scalarListRequired("requiredDeploymentEnvironments", ScalarType.STRING);
    }
}
