package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubMaxFileSizeParametersInputBuilder {

    private List<String> ignoredFilePaths;
    private Integer maxFileSize;

    private GitHubMaxFileSizeParametersInputBuilder() {}

    public static GitHubMaxFileSizeParametersInputBuilder builder() {
        return new GitHubMaxFileSizeParametersInputBuilder();
    }

    public static GitHubMaxFileSizeParametersInputBuilder builder(final GitHubMaxFileSizeParametersInput from) {
        return new GitHubMaxFileSizeParametersInputBuilder()
                .ignoredFilePaths(from.ignoredFilePaths())
                .maxFileSize(from.maxFileSize());
    }

    public GitHubMaxFileSizeParametersInputBuilder ignoredFilePaths(final List<String> ignoredFilePaths) {
        this.ignoredFilePaths = ignoredFilePaths;
        return this;
    }

    public GitHubMaxFileSizeParametersInputBuilder maxFileSize(final Integer maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitHubMaxFileSizeParametersInput build() {
        return new GitHubMaxFileSizeParametersInput(ignoredFilePaths, maxFileSize);
    }
}
