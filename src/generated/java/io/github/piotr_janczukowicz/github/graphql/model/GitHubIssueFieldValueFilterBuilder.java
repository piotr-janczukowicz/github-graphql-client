package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueFieldValueFilterBuilder {

    private String dateValue;
    private String fieldId;
    private String fieldName;
    private List<String> multiSelectOptionIds;
    private List<String> multiSelectOptionValues;
    private Double numberValue;
    private String singleSelectOptionId;
    private String singleSelectOptionValue;
    private String textValue;

    private GitHubIssueFieldValueFilterBuilder() {}

    public static GitHubIssueFieldValueFilterBuilder builder() {
        return new GitHubIssueFieldValueFilterBuilder();
    }

    public static GitHubIssueFieldValueFilterBuilder builder(final GitHubIssueFieldValueFilter from) {
        return new GitHubIssueFieldValueFilterBuilder()
                .dateValue(from.dateValue())
                .fieldId(from.fieldId())
                .fieldName(from.fieldName())
                .multiSelectOptionIds(from.multiSelectOptionIds())
                .multiSelectOptionValues(from.multiSelectOptionValues())
                .numberValue(from.numberValue())
                .singleSelectOptionId(from.singleSelectOptionId())
                .singleSelectOptionValue(from.singleSelectOptionValue())
                .textValue(from.textValue());
    }

    public GitHubIssueFieldValueFilterBuilder dateValue(final String dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder fieldName(final String fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder multiSelectOptionIds(final List<String> multiSelectOptionIds) {
        this.multiSelectOptionIds = multiSelectOptionIds;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder multiSelectOptionValues(final List<String> multiSelectOptionValues) {
        this.multiSelectOptionValues = multiSelectOptionValues;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder singleSelectOptionId(final String singleSelectOptionId) {
        this.singleSelectOptionId = singleSelectOptionId;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder singleSelectOptionValue(final String singleSelectOptionValue) {
        this.singleSelectOptionValue = singleSelectOptionValue;
        return this;
    }

    public GitHubIssueFieldValueFilterBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitHubIssueFieldValueFilter build() {
        return new GitHubIssueFieldValueFilter(dateValue, fieldId, fieldName, multiSelectOptionIds, multiSelectOptionValues, numberValue, singleSelectOptionId, singleSelectOptionValue, textValue);
    }
}
