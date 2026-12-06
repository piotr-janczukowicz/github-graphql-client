package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryDeploymentsFilter(
        @Nullable List<String> environments, @Nullable GitHubDeploymentOrder orderBy) {
    public GitHubRepositoryDeploymentsFilter {
        environments = ListUtils.copy(environments);
    }
}
