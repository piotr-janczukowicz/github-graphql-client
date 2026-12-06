package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder {

    private List<String> names;

    private GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder() {}

    public static GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder builder() {
        return new GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder();
    }

    public static GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder builder(final GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilter from) {
        return new GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder()
                .names(from.names());
    }

    public GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilterBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilter build() {
        return new GitHubProjectV2MultiSelectFieldMultiSelectOptionsFilter(names);
    }
}
