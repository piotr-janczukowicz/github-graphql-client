package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryMigrationOrder(
        GitHubRepositoryMigrationOrderDirection direction, GitHubRepositoryMigrationOrderField field) {
    public GitHubRepositoryMigrationOrder {
        requireNonNull(direction, "direction");
        requireNonNull(field, "field");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("direction", direction, GitHubRepositoryMigrationOrderDirection::value)
                .value("field", field, GitHubRepositoryMigrationOrderField::value)
                .build();
    }
}
