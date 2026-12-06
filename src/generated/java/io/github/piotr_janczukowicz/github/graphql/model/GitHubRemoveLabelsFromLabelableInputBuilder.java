package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveLabelsFromLabelableInputBuilder {

    private String clientMutationId;
    private List<String> labelIds;
    private String labelableId;

    private GitHubRemoveLabelsFromLabelableInputBuilder() {}

    public static GitHubRemoveLabelsFromLabelableInputBuilder builder() {
        return new GitHubRemoveLabelsFromLabelableInputBuilder();
    }

    public static GitHubRemoveLabelsFromLabelableInputBuilder builder(final GitHubRemoveLabelsFromLabelableInput from) {
        return new GitHubRemoveLabelsFromLabelableInputBuilder()
                .clientMutationId(from.clientMutationId())
                .labelIds(from.labelIds())
                .labelableId(from.labelableId());
    }

    public GitHubRemoveLabelsFromLabelableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveLabelsFromLabelableInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitHubRemoveLabelsFromLabelableInputBuilder labelableId(final String labelableId) {
        this.labelableId = labelableId;
        return this;
    }

    public GitHubRemoveLabelsFromLabelableInput build() {
        return new GitHubRemoveLabelsFromLabelableInput(clientMutationId, labelIds, labelableId);
    }
}
