package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateIssueFieldInputBuilder {

    private String clientMutationId;
    private GitHubIssueFieldDataType dataType;
    private String description;
    private String name;
    private List<GitHubIssueFieldSingleSelectOptionInput> options;
    private String ownerId;
    private GitHubIssueFieldVisibility visibility;

    private GitHubCreateIssueFieldInputBuilder() {}

    public static GitHubCreateIssueFieldInputBuilder builder() {
        return new GitHubCreateIssueFieldInputBuilder();
    }

    public static GitHubCreateIssueFieldInputBuilder builder(final GitHubCreateIssueFieldInput from) {
        return new GitHubCreateIssueFieldInputBuilder()
                .clientMutationId(from.clientMutationId())
                .dataType(from.dataType())
                .description(from.description())
                .name(from.name())
                .options(from.options())
                .ownerId(from.ownerId())
                .visibility(from.visibility());
    }

    public GitHubCreateIssueFieldInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateIssueFieldInputBuilder dataType(final GitHubIssueFieldDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubCreateIssueFieldInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateIssueFieldInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateIssueFieldInputBuilder options(final List<GitHubIssueFieldSingleSelectOptionInput> options) {
        this.options = options;
        return this;
    }

    public GitHubCreateIssueFieldInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateIssueFieldInputBuilder visibility(final GitHubIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateIssueFieldInput build() {
        return new GitHubCreateIssueFieldInput(clientMutationId, dataType, description, name, options, ownerId, visibility);
    }
}
