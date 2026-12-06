package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubIssueFiltersBuilder {

    private OptionalNull<String> assignee;
    private String createdBy;
    private List<GitHubIssueFieldValueFilter> issueFieldValues;
    private List<String> labels;
    private String mentioned;
    private OptionalNull<String> milestone;
    private OptionalNull<String> milestoneNumber;
    private Instant since;
    private List<GitHubIssueState> states;
    private String type;
    private Boolean viewerSubscribed;

    private GitHubIssueFiltersBuilder() {}

    public static GitHubIssueFiltersBuilder builder() {
        return new GitHubIssueFiltersBuilder();
    }

    public static GitHubIssueFiltersBuilder builder(final GitHubIssueFilters from) {
        return new GitHubIssueFiltersBuilder()
                .assignee(from.assignee())
                .createdBy(from.createdBy())
                .issueFieldValues(from.issueFieldValues())
                .labels(from.labels())
                .mentioned(from.mentioned())
                .milestone(from.milestone())
                .milestoneNumber(from.milestoneNumber())
                .since(from.since())
                .states(from.states())
                .type(from.type())
                .viewerSubscribed(from.viewerSubscribed());
    }

    public GitHubIssueFiltersBuilder assignee(final OptionalNull<String> assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubIssueFiltersBuilder createdBy(final String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitHubIssueFiltersBuilder issueFieldValues(final List<GitHubIssueFieldValueFilter> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubIssueFiltersBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubIssueFiltersBuilder mentioned(final String mentioned) {
        this.mentioned = mentioned;
        return this;
    }

    public GitHubIssueFiltersBuilder milestone(final OptionalNull<String> milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubIssueFiltersBuilder milestoneNumber(final OptionalNull<String> milestoneNumber) {
        this.milestoneNumber = milestoneNumber;
        return this;
    }

    public GitHubIssueFiltersBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubIssueFiltersBuilder states(final List<GitHubIssueState> states) {
        this.states = states;
        return this;
    }

    public GitHubIssueFiltersBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubIssueFiltersBuilder viewerSubscribed(final Boolean viewerSubscribed) {
        this.viewerSubscribed = viewerSubscribed;
        return this;
    }

    public GitHubIssueFilters build() {
        return new GitHubIssueFilters(assignee, createdBy, issueFieldValues, labels, mentioned, milestone, milestoneNumber, since, states, type, viewerSubscribed);
    }
}
