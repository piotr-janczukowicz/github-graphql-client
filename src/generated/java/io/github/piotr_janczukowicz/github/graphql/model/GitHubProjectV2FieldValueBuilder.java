package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitHubProjectV2FieldValueBuilder {

    private LocalDate date;
    private String iterationId;
    private List<String> multiSelectOptionIds;
    private Double number;
    private String singleSelectOptionId;
    private String text;

    private GitHubProjectV2FieldValueBuilder() {}

    public static GitHubProjectV2FieldValueBuilder builder() {
        return new GitHubProjectV2FieldValueBuilder();
    }

    public static GitHubProjectV2FieldValueBuilder builder(final GitHubProjectV2FieldValue from) {
        return new GitHubProjectV2FieldValueBuilder()
                .date(from.date())
                .iterationId(from.iterationId())
                .multiSelectOptionIds(from.multiSelectOptionIds())
                .number(from.number())
                .singleSelectOptionId(from.singleSelectOptionId())
                .text(from.text());
    }

    public GitHubProjectV2FieldValueBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitHubProjectV2FieldValueBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitHubProjectV2FieldValueBuilder multiSelectOptionIds(final List<String> multiSelectOptionIds) {
        this.multiSelectOptionIds = multiSelectOptionIds;
        return this;
    }

    public GitHubProjectV2FieldValueBuilder number(final Double number) {
        this.number = number;
        return this;
    }

    public GitHubProjectV2FieldValueBuilder singleSelectOptionId(final String singleSelectOptionId) {
        this.singleSelectOptionId = singleSelectOptionId;
        return this;
    }

    public GitHubProjectV2FieldValueBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubProjectV2FieldValue build() {
        return new GitHubProjectV2FieldValue(date, iterationId, multiSelectOptionIds, number, singleSelectOptionId, text);
    }
}
