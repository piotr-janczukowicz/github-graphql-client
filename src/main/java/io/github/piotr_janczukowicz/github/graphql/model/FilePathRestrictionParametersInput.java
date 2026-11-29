package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record FilePathRestrictionParametersInput(
        @Nullable List<String> ignoredFilePaths, List<String> restrictedFilePaths) {
    public FilePathRestrictionParametersInput {
        ignoredFilePaths = ListUtils.copy(ignoredFilePaths);
        restrictedFilePaths = ListUtils.copyOf(restrictedFilePaths, "restrictedFilePaths");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("ignoredFilePaths", ignoredFilePaths)
                .value("restrictedFilePaths", restrictedFilePaths)
                .build();
    }
}
