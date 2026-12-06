package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCodeScanningParametersInput(List<GitHubCodeScanningToolInput> codeScanningTools) {
    public GitHubCodeScanningParametersInput {
        codeScanningTools = ListUtils.copyOf(codeScanningTools, "codeScanningTools");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("codeScanningTools", codeScanningTools, GitHubCodeScanningToolInput::toVariable)
                .build();
    }
}
