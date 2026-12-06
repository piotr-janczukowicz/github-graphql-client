package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryPropertyConditionTargetInputBuilder {

    private List<GitHubPropertyTargetDefinitionInput> exclude;
    private List<GitHubPropertyTargetDefinitionInput> include;

    private GitHubRepositoryPropertyConditionTargetInputBuilder() {}

    public static GitHubRepositoryPropertyConditionTargetInputBuilder builder() {
        return new GitHubRepositoryPropertyConditionTargetInputBuilder();
    }

    public static GitHubRepositoryPropertyConditionTargetInputBuilder builder(final GitHubRepositoryPropertyConditionTargetInput from) {
        return new GitHubRepositoryPropertyConditionTargetInputBuilder()
                .exclude(from.exclude())
                .include(from.include());
    }

    public GitHubRepositoryPropertyConditionTargetInputBuilder exclude(final List<GitHubPropertyTargetDefinitionInput> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubRepositoryPropertyConditionTargetInputBuilder include(final List<GitHubPropertyTargetDefinitionInput> include) {
        this.include = include;
        return this;
    }

    public GitHubRepositoryPropertyConditionTargetInput build() {
        return new GitHubRepositoryPropertyConditionTargetInput(exclude, include);
    }
}
