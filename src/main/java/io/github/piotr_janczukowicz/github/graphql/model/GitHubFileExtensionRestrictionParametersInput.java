package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubFileExtensionRestrictionParametersInput(List<String> restrictedFileExtensions) {
    public GitHubFileExtensionRestrictionParametersInput {
        restrictedFileExtensions = ListUtils.copyOf(restrictedFileExtensions, "restrictedFileExtensions");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("restrictedFileExtensions", restrictedFileExtensions)
                .build();
    }
}
