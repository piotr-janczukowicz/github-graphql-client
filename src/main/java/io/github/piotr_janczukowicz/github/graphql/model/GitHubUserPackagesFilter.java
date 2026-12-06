package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubUserPackagesFilter(
        @Nullable List<String> names,
        @Nullable GitHubPackageOrder orderBy,
        @Nullable GitHubPackageType packageType,
        @Nullable String repositoryId) {
    public GitHubUserPackagesFilter {
        names = ListUtils.copy(names);
    }
}
