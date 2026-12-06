package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2SingleSelectFieldOptionsFilter(
        @Nullable List<String> names) {
    public GitHubProjectV2SingleSelectFieldOptionsFilter {
        names = ListUtils.copy(names);
    }
}
