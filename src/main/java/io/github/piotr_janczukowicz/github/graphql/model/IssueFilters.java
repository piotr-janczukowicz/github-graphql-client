package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueFilters(
        @Nullable String assignee,
        @Nullable String createdBy,
        @Nullable List<IssueFieldValueFilter> issueFieldValues,
        @Nullable List<String> labels,
        @Nullable String mentioned,
        @Nullable String milestone,
        @Nullable String milestoneNumber,
        @Nullable Instant since,
        @Nullable List<IssueState> states,
        @Nullable String type,
        @Nullable Boolean viewerSubscribed) {
    public IssueFilters {
        issueFieldValues = ListUtils.copy(issueFieldValues);
        labels = ListUtils.copy(labels);
        states = ListUtils.copy(states);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assignee", assignee)
                .value("createdBy", createdBy)
                .values("issueFieldValues", issueFieldValues, IssueFieldValueFilter::toVariable)
                .value("labels", labels)
                .value("mentioned", mentioned)
                .value("milestone", milestone)
                .value("milestoneNumber", milestoneNumber)
                .value("since", since, Object::toString)
                .values("states", states, IssueState::value)
                .value("type", type)
                .value("viewerSubscribed", viewerSubscribed)
                .build();
    }
}
