package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface RequiredDeploymentsParametersSelector {

    List<String> requiredDeploymentEnvironments();
}
