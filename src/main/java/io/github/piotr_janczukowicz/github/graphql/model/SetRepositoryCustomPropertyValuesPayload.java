package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SetRepositoryCustomPropertyValuesPayload(
        @Nullable String clientMutationId, List<CustomPropertyValueInput> properties, String repositoryId) {
    public SetRepositoryCustomPropertyValuesPayload {
        properties = ListUtils.copyOf(properties, "properties");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("properties", properties, CustomPropertyValueInput::toVariable)
                .value("repositoryId", repositoryId)
                .build();
    }
}
