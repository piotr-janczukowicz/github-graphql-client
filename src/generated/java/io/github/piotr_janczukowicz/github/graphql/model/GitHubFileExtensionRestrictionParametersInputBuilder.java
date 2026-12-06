package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubFileExtensionRestrictionParametersInputBuilder {

    private List<String> restrictedFileExtensions;

    private GitHubFileExtensionRestrictionParametersInputBuilder() {}

    public static GitHubFileExtensionRestrictionParametersInputBuilder builder() {
        return new GitHubFileExtensionRestrictionParametersInputBuilder();
    }

    public static GitHubFileExtensionRestrictionParametersInputBuilder builder(final GitHubFileExtensionRestrictionParametersInput from) {
        return new GitHubFileExtensionRestrictionParametersInputBuilder()
                .restrictedFileExtensions(from.restrictedFileExtensions());
    }

    public GitHubFileExtensionRestrictionParametersInputBuilder restrictedFileExtensions(final List<String> restrictedFileExtensions) {
        this.restrictedFileExtensions = restrictedFileExtensions;
        return this;
    }

    public GitHubFileExtensionRestrictionParametersInput build() {
        return new GitHubFileExtensionRestrictionParametersInput(restrictedFileExtensions);
    }
}
