package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubFilePathRestrictionParametersInputBuilder {

    private List<String> ignoredFilePaths;
    private List<String> restrictedFilePaths;

    private GitHubFilePathRestrictionParametersInputBuilder() {}

    public static GitHubFilePathRestrictionParametersInputBuilder builder() {
        return new GitHubFilePathRestrictionParametersInputBuilder();
    }

    public static GitHubFilePathRestrictionParametersInputBuilder builder(final GitHubFilePathRestrictionParametersInput from) {
        return new GitHubFilePathRestrictionParametersInputBuilder()
                .ignoredFilePaths(from.ignoredFilePaths())
                .restrictedFilePaths(from.restrictedFilePaths());
    }

    public GitHubFilePathRestrictionParametersInputBuilder ignoredFilePaths(final List<String> ignoredFilePaths) {
        this.ignoredFilePaths = ignoredFilePaths;
        return this;
    }

    public GitHubFilePathRestrictionParametersInputBuilder restrictedFilePaths(final List<String> restrictedFilePaths) {
        this.restrictedFilePaths = restrictedFilePaths;
        return this;
    }

    public GitHubFilePathRestrictionParametersInput build() {
        return new GitHubFilePathRestrictionParametersInput(ignoredFilePaths, restrictedFilePaths);
    }
}
