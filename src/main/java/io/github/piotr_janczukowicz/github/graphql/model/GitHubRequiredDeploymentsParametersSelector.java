package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface GitHubRequiredDeploymentsParametersSelector {

    List<String> requiredDeploymentEnvironments();
}
