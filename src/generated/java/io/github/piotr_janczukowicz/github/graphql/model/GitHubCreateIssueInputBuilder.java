package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateIssueInputBuilder {

    private GitHubAgentAssignmentInput agentAssignment;
    private List<String> assigneeIds;
    private String body;
    private String clientMutationId;
    private List<GitHubIssueFieldCreateOrUpdateInput> issueFields;
    private String issueTemplate;
    private String issueTypeId;
    private List<String> labelIds;
    private String milestoneId;
    private String parentIssueId;
    private List<String> projectIds;
    private List<String> projectV2Ids;
    private String repositoryId;
    private String statusId;
    private String title;

    private GitHubCreateIssueInputBuilder() {}

    public static GitHubCreateIssueInputBuilder builder() {
        return new GitHubCreateIssueInputBuilder();
    }

    public static GitHubCreateIssueInputBuilder builder(final GitHubCreateIssueInput from) {
        return new GitHubCreateIssueInputBuilder()
                .agentAssignment(from.agentAssignment())
                .assigneeIds(from.assigneeIds())
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .issueFields(from.issueFields())
                .issueTemplate(from.issueTemplate())
                .issueTypeId(from.issueTypeId())
                .labelIds(from.labelIds())
                .milestoneId(from.milestoneId())
                .parentIssueId(from.parentIssueId())
                .projectIds(from.projectIds())
                .projectV2Ids(from.projectV2Ids())
                .repositoryId(from.repositoryId())
                .statusId(from.statusId())
                .title(from.title());
    }

    public GitHubCreateIssueInputBuilder agentAssignment(final GitHubAgentAssignmentInput agentAssignment) {
        this.agentAssignment = agentAssignment;
        return this;
    }

    public GitHubCreateIssueInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitHubCreateIssueInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateIssueInputBuilder issueFields(final List<GitHubIssueFieldCreateOrUpdateInput> issueFields) {
        this.issueFields = issueFields;
        return this;
    }

    public GitHubCreateIssueInputBuilder issueTemplate(final String issueTemplate) {
        this.issueTemplate = issueTemplate;
        return this;
    }

    public GitHubCreateIssueInputBuilder issueTypeId(final String issueTypeId) {
        this.issueTypeId = issueTypeId;
        return this;
    }

    public GitHubCreateIssueInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitHubCreateIssueInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitHubCreateIssueInputBuilder parentIssueId(final String parentIssueId) {
        this.parentIssueId = parentIssueId;
        return this;
    }

    public GitHubCreateIssueInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitHubCreateIssueInputBuilder projectV2Ids(final List<String> projectV2Ids) {
        this.projectV2Ids = projectV2Ids;
        return this;
    }

    public GitHubCreateIssueInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateIssueInputBuilder statusId(final String statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitHubCreateIssueInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateIssueInput build() {
        return new GitHubCreateIssueInput(agentAssignment, assigneeIds, body, clientMutationId, issueFields, issueTemplate, issueTypeId, labelIds, milestoneId, parentIssueId, projectIds, projectV2Ids, repositoryId, statusId, title);
    }
}
