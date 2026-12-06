package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryNameConditionTargetInputBuilder {

    private List<String> exclude;
    private List<String> include;
    private Boolean isProtected;

    private GitHubRepositoryNameConditionTargetInputBuilder() {}

    public static GitHubRepositoryNameConditionTargetInputBuilder builder() {
        return new GitHubRepositoryNameConditionTargetInputBuilder();
    }

    public static GitHubRepositoryNameConditionTargetInputBuilder builder(final GitHubRepositoryNameConditionTargetInput from) {
        return new GitHubRepositoryNameConditionTargetInputBuilder()
                .exclude(from.exclude())
                .include(from.include())
                .isProtected(from.isProtected());
    }

    public GitHubRepositoryNameConditionTargetInputBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubRepositoryNameConditionTargetInputBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubRepositoryNameConditionTargetInputBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubRepositoryNameConditionTargetInput build() {
        return new GitHubRepositoryNameConditionTargetInput(exclude, include, isProtected);
    }
}
