package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateIssueFieldInputBuilder {

    private String clientMutationId;
    private String description;
    private String id;
    private String name;
    private List<GitHubIssueFieldSingleSelectOptionInput> options;
    private GitHubIssueFieldVisibility visibility;

    private GitHubUpdateIssueFieldInputBuilder() {}

    public static GitHubUpdateIssueFieldInputBuilder builder() {
        return new GitHubUpdateIssueFieldInputBuilder();
    }

    public static GitHubUpdateIssueFieldInputBuilder builder(final GitHubUpdateIssueFieldInput from) {
        return new GitHubUpdateIssueFieldInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .id(from.id())
                .name(from.name())
                .options(from.options())
                .visibility(from.visibility());
    }

    public GitHubUpdateIssueFieldInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIssueFieldInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateIssueFieldInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateIssueFieldInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateIssueFieldInputBuilder options(final List<GitHubIssueFieldSingleSelectOptionInput> options) {
        this.options = options;
        return this;
    }

    public GitHubUpdateIssueFieldInputBuilder visibility(final GitHubIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateIssueFieldInput build() {
        return new GitHubUpdateIssueFieldInput(clientMutationId, description, id, name, options, visibility);
    }
}
