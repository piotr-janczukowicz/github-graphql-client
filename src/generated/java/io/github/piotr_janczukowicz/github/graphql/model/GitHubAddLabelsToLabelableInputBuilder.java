package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddLabelsToLabelableInputBuilder {

    private String clientMutationId;
    private List<String> labelIds;
    private String labelableId;
    private List<GitHubLabelUpdateInput> labels;

    private GitHubAddLabelsToLabelableInputBuilder() {}

    public static GitHubAddLabelsToLabelableInputBuilder builder() {
        return new GitHubAddLabelsToLabelableInputBuilder();
    }

    public static GitHubAddLabelsToLabelableInputBuilder builder(final GitHubAddLabelsToLabelableInput from) {
        return new GitHubAddLabelsToLabelableInputBuilder()
                .clientMutationId(from.clientMutationId())
                .labelIds(from.labelIds())
                .labelableId(from.labelableId())
                .labels(from.labels());
    }

    public GitHubAddLabelsToLabelableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddLabelsToLabelableInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitHubAddLabelsToLabelableInputBuilder labelableId(final String labelableId) {
        this.labelableId = labelableId;
        return this;
    }

    public GitHubAddLabelsToLabelableInputBuilder labels(final List<GitHubLabelUpdateInput> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAddLabelsToLabelableInput build() {
        return new GitHubAddLabelsToLabelableInput(clientMutationId, labelIds, labelableId, labels);
    }
}
