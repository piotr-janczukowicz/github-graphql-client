package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RepositoryPackagesFilter(
        @Nullable List<String> names,
        @Nullable PackageOrder orderBy,
        @Nullable PackageType packageType,
        @Nullable String repositoryId) {
    public RepositoryPackagesFilter {
        names = ListUtils.copy(names);
    }
}
