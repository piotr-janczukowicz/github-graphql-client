package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubIssueFilters(
        @Nullable OptionalNull<String> assignee,
        @Nullable String createdBy,
        @Nullable List<GitHubIssueFieldValueFilter> issueFieldValues,
        @Nullable List<String> labels,
        @Nullable String mentioned,
        @Nullable OptionalNull<String> milestone,
        @Nullable OptionalNull<String> milestoneNumber,
        @Nullable Instant since,
        @Nullable List<GitHubIssueState> states,
        @Nullable String type,
        @Nullable Boolean viewerSubscribed) {
    public GitHubIssueFilters {
        issueFieldValues = ListUtils.copy(issueFieldValues);
        labels = ListUtils.copy(labels);
        states = ListUtils.copy(states);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .clearable("assignee", assignee)
                .value("createdBy", createdBy)
                .values("issueFieldValues", issueFieldValues, GitHubIssueFieldValueFilter::toVariable)
                .value("labels", labels)
                .value("mentioned", mentioned)
                .clearable("milestone", milestone)
                .clearable("milestoneNumber", milestoneNumber)
                .value("since", since, Object::toString)
                .values("states", states, GitHubIssueState::value)
                .value("type", type)
                .value("viewerSubscribed", viewerSubscribed)
                .build();
    }
}
