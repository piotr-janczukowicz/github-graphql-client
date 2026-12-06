package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredDeploymentsParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubRequiredDeploymentsParametersSelectorImpl implements GitHubRequiredDeploymentsParametersSelector {

    private final Cursor cursor;

    GitHubRequiredDeploymentsParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> requiredDeploymentEnvironments() {
        return cursor.requiredScalarList("requiredDeploymentEnvironments", LeafType.STRING);
    }
}
