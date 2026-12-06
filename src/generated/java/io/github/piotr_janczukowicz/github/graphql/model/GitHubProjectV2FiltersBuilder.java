package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2FiltersBuilder {

    private GitHubProjectV2State state;

    private GitHubProjectV2FiltersBuilder() {}

    public static GitHubProjectV2FiltersBuilder builder() {
        return new GitHubProjectV2FiltersBuilder();
    }

    public static GitHubProjectV2FiltersBuilder builder(final GitHubProjectV2Filters from) {
        return new GitHubProjectV2FiltersBuilder()
                .state(from.state());
    }

    public GitHubProjectV2FiltersBuilder state(final GitHubProjectV2State state) {
        this.state = state;
        return this;
    }

    public GitHubProjectV2Filters build() {
        return new GitHubProjectV2Filters(state);
    }
}
