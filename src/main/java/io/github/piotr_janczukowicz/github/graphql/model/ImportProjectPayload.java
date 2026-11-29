package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record ImportProjectPayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        List<ProjectColumnImport> columnImports,
        String name,
        String ownerName,
        @Nullable Boolean publicValue) {
    public ImportProjectPayload {
        columnImports = ListUtils.copyOf(columnImports, "columnImports");
        requireNonNull(name, "name");
        requireNonNull(ownerName, "ownerName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .values("columnImports", columnImports, ProjectColumnImport::toVariable)
                .value("name", name)
                .value("ownerName", ownerName)
                .value("public", publicValue)
                .build();
    }
}
