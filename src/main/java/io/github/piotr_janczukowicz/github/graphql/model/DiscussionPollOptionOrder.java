package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record DiscussionPollOptionOrder(OrderDirection direction, DiscussionPollOptionOrderField field) {
    public DiscussionPollOptionOrder {
        requireNonNull(direction, "direction");
        requireNonNull(field, "field");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("direction", direction, OrderDirection::value)
                .value("field", field, DiscussionPollOptionOrderField::value)
                .build();
    }
}
