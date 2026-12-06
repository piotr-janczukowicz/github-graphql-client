package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubClearLabelsFromLabelableInputBuilder {

    private String clientMutationId;
    private String labelableId;

    private GitHubClearLabelsFromLabelableInputBuilder() {}

    public static GitHubClearLabelsFromLabelableInputBuilder builder() {
        return new GitHubClearLabelsFromLabelableInputBuilder();
    }

    public static GitHubClearLabelsFromLabelableInputBuilder builder(final GitHubClearLabelsFromLabelableInput from) {
        return new GitHubClearLabelsFromLabelableInputBuilder()
                .clientMutationId(from.clientMutationId())
                .labelableId(from.labelableId());
    }

    public GitHubClearLabelsFromLabelableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubClearLabelsFromLabelableInputBuilder labelableId(final String labelableId) {
        this.labelableId = labelableId;
        return this;
    }

    public GitHubClearLabelsFromLabelableInput build() {
        return new GitHubClearLabelsFromLabelableInput(clientMutationId, labelableId);
    }
}
