package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectV2SingleSelectFieldOptionsFilterBuilder {

    private List<String> names;

    private GitHubProjectV2SingleSelectFieldOptionsFilterBuilder() {}

    public static GitHubProjectV2SingleSelectFieldOptionsFilterBuilder builder() {
        return new GitHubProjectV2SingleSelectFieldOptionsFilterBuilder();
    }

    public static GitHubProjectV2SingleSelectFieldOptionsFilterBuilder builder(final GitHubProjectV2SingleSelectFieldOptionsFilter from) {
        return new GitHubProjectV2SingleSelectFieldOptionsFilterBuilder()
                .names(from.names());
    }

    public GitHubProjectV2SingleSelectFieldOptionsFilterBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubProjectV2SingleSelectFieldOptionsFilter build() {
        return new GitHubProjectV2SingleSelectFieldOptionsFilter(names);
    }
}
