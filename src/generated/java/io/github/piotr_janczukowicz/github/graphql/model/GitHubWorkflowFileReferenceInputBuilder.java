package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowFileReferenceInputBuilder {

    private String path;
    private String ref;
    private Integer repositoryId;
    private String sha;

    private GitHubWorkflowFileReferenceInputBuilder() {}

    public static GitHubWorkflowFileReferenceInputBuilder builder() {
        return new GitHubWorkflowFileReferenceInputBuilder();
    }

    public static GitHubWorkflowFileReferenceInputBuilder builder(final GitHubWorkflowFileReferenceInput from) {
        return new GitHubWorkflowFileReferenceInputBuilder()
                .path(from.path())
                .ref(from.ref())
                .repositoryId(from.repositoryId())
                .sha(from.sha());
    }

    public GitHubWorkflowFileReferenceInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubWorkflowFileReferenceInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubWorkflowFileReferenceInputBuilder repositoryId(final Integer repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubWorkflowFileReferenceInputBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubWorkflowFileReferenceInput build() {
        return new GitHubWorkflowFileReferenceInput(path, ref, repositoryId, sha);
    }
}
