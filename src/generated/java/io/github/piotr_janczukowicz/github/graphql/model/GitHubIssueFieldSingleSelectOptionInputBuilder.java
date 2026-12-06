package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueFieldSingleSelectOptionInputBuilder {

    private GitHubIssueFieldSingleSelectOptionColor color;
    private String description;
    private String name;
    private Integer priority;

    private GitHubIssueFieldSingleSelectOptionInputBuilder() {}

    public static GitHubIssueFieldSingleSelectOptionInputBuilder builder() {
        return new GitHubIssueFieldSingleSelectOptionInputBuilder();
    }

    public static GitHubIssueFieldSingleSelectOptionInputBuilder builder(final GitHubIssueFieldSingleSelectOptionInput from) {
        return new GitHubIssueFieldSingleSelectOptionInputBuilder()
                .color(from.color())
                .description(from.description())
                .name(from.name())
                .priority(from.priority());
    }

    public GitHubIssueFieldSingleSelectOptionInputBuilder color(final GitHubIssueFieldSingleSelectOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubIssueFieldSingleSelectOptionInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIssueFieldSingleSelectOptionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueFieldSingleSelectOptionInputBuilder priority(final Integer priority) {
        this.priority = priority;
        return this;
    }

    public GitHubIssueFieldSingleSelectOptionInput build() {
        return new GitHubIssueFieldSingleSelectOptionInput(color, description, name, priority);
    }
}
