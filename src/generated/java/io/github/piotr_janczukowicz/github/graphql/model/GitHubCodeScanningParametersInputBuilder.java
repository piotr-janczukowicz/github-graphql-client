package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeScanningParametersInputBuilder {

    private List<GitHubCodeScanningToolInput> codeScanningTools;

    private GitHubCodeScanningParametersInputBuilder() {}

    public static GitHubCodeScanningParametersInputBuilder builder() {
        return new GitHubCodeScanningParametersInputBuilder();
    }

    public static GitHubCodeScanningParametersInputBuilder builder(final GitHubCodeScanningParametersInput from) {
        return new GitHubCodeScanningParametersInputBuilder()
                .codeScanningTools(from.codeScanningTools());
    }

    public GitHubCodeScanningParametersInputBuilder codeScanningTools(final List<GitHubCodeScanningToolInput> codeScanningTools) {
        this.codeScanningTools = codeScanningTools;
        return this;
    }

    public GitHubCodeScanningParametersInput build() {
        return new GitHubCodeScanningParametersInput(codeScanningTools);
    }
}
