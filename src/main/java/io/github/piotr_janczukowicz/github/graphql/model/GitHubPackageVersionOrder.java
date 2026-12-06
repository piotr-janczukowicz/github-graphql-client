package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubPackageVersionOrder(
        @Nullable GitHubOrderDirection direction, @Nullable GitHubPackageVersionOrderField field) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("direction", direction, GitHubOrderDirection::value)
                .value("field", field, GitHubPackageVersionOrderField::value)
                .build();
    }
}
