package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMinimizeCommentInputBuilder {

    private GitHubReportedContentClassifiers classifier;
    private String clientMutationId;
    private String subjectId;

    private GitHubMinimizeCommentInputBuilder() {}

    public static GitHubMinimizeCommentInputBuilder builder() {
        return new GitHubMinimizeCommentInputBuilder();
    }

    public static GitHubMinimizeCommentInputBuilder builder(final GitHubMinimizeCommentInput from) {
        return new GitHubMinimizeCommentInputBuilder()
                .classifier(from.classifier())
                .clientMutationId(from.clientMutationId())
                .subjectId(from.subjectId());
    }

    public GitHubMinimizeCommentInputBuilder classifier(final GitHubReportedContentClassifiers classifier) {
        this.classifier = classifier;
        return this;
    }

    public GitHubMinimizeCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMinimizeCommentInputBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubMinimizeCommentInput build() {
        return new GitHubMinimizeCommentInput(classifier, clientMutationId, subjectId);
    }
}
