package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryIdConditionTargetInputBuilder {

    private List<String> repositoryIds;

    private GitHubRepositoryIdConditionTargetInputBuilder() {}

    public static GitHubRepositoryIdConditionTargetInputBuilder builder() {
        return new GitHubRepositoryIdConditionTargetInputBuilder();
    }

    public static GitHubRepositoryIdConditionTargetInputBuilder builder(final GitHubRepositoryIdConditionTargetInput from) {
        return new GitHubRepositoryIdConditionTargetInputBuilder()
                .repositoryIds(from.repositoryIds());
    }

    public GitHubRepositoryIdConditionTargetInputBuilder repositoryIds(final List<String> repositoryIds) {
        this.repositoryIds = repositoryIds;
        return this;
    }

    public GitHubRepositoryIdConditionTargetInput build() {
        return new GitHubRepositoryIdConditionTargetInput(repositoryIds);
    }
}
