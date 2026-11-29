package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2MultiSelectFieldMultiSelectOptionsFilter(
        @Nullable List<String> names) {
    public ProjectV2MultiSelectFieldMultiSelectOptionsFilter {
        names = ListUtils.copy(names);
    }
}
