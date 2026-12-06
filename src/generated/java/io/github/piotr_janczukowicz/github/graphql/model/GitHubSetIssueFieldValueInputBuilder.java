package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetIssueFieldValueInputBuilder {

    private String clientMutationId;
    private List<GitHubIssueFieldCreateOrUpdateInput> issueFields;
    private String issueId;

    private GitHubSetIssueFieldValueInputBuilder() {}

    public static GitHubSetIssueFieldValueInputBuilder builder() {
        return new GitHubSetIssueFieldValueInputBuilder();
    }

    public static GitHubSetIssueFieldValueInputBuilder builder(final GitHubSetIssueFieldValueInput from) {
        return new GitHubSetIssueFieldValueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueFields(from.issueFields())
                .issueId(from.issueId());
    }

    public GitHubSetIssueFieldValueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetIssueFieldValueInputBuilder issueFields(final List<GitHubIssueFieldCreateOrUpdateInput> issueFields) {
        this.issueFields = issueFields;
        return this;
    }

    public GitHubSetIssueFieldValueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubSetIssueFieldValueInput build() {
        return new GitHubSetIssueFieldValueInput(clientMutationId, issueFields, issueId);
    }
}
