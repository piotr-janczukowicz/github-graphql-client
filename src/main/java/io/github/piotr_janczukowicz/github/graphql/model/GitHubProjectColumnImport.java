package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubProjectColumnImport(
        String columnName, @Nullable List<GitHubProjectCardImport> issues, Integer position) {
    public GitHubProjectColumnImport {
        requireNonNull(columnName, "columnName");
        issues = ListUtils.copy(issues);
        requireNonNull(position, "position");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("columnName", columnName)
                .values("issues", issues, GitHubProjectCardImport::toVariable)
                .value("position", position)
                .build();
    }
}
