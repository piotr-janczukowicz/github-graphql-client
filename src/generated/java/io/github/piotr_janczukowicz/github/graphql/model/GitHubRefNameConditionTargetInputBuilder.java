package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRefNameConditionTargetInputBuilder {

    private List<String> exclude;
    private List<String> include;

    private GitHubRefNameConditionTargetInputBuilder() {}

    public static GitHubRefNameConditionTargetInputBuilder builder() {
        return new GitHubRefNameConditionTargetInputBuilder();
    }

    public static GitHubRefNameConditionTargetInputBuilder builder(final GitHubRefNameConditionTargetInput from) {
        return new GitHubRefNameConditionTargetInputBuilder()
                .exclude(from.exclude())
                .include(from.include());
    }

    public GitHubRefNameConditionTargetInputBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubRefNameConditionTargetInputBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubRefNameConditionTargetInput build() {
        return new GitHubRefNameConditionTargetInput(exclude, include);
    }
}
