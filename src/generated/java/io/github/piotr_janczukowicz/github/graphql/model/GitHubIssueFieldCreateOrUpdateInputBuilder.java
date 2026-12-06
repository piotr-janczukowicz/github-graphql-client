package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueFieldCreateOrUpdateInputBuilder {

    private GitHubIssueEventConfidenceLevel confidence;
    private String dateValue;
    private Boolean delete;
    private String fieldId;
    private List<String> multiSelectOptionIds;
    private Double numberValue;
    private String rationale;
    private String singleSelectOptionId;
    private Boolean suggest;
    private String textValue;

    private GitHubIssueFieldCreateOrUpdateInputBuilder() {}

    public static GitHubIssueFieldCreateOrUpdateInputBuilder builder() {
        return new GitHubIssueFieldCreateOrUpdateInputBuilder();
    }

    public static GitHubIssueFieldCreateOrUpdateInputBuilder builder(final GitHubIssueFieldCreateOrUpdateInput from) {
        return new GitHubIssueFieldCreateOrUpdateInputBuilder()
                .confidence(from.confidence())
                .dateValue(from.dateValue())
                .delete(from.delete())
                .fieldId(from.fieldId())
                .multiSelectOptionIds(from.multiSelectOptionIds())
                .numberValue(from.numberValue())
                .rationale(from.rationale())
                .singleSelectOptionId(from.singleSelectOptionId())
                .suggest(from.suggest())
                .textValue(from.textValue());
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder confidence(final GitHubIssueEventConfidenceLevel confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder dateValue(final String dateValue) {
        this.dateValue = dateValue;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder delete(final Boolean delete) {
        this.delete = delete;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder multiSelectOptionIds(final List<String> multiSelectOptionIds) {
        this.multiSelectOptionIds = multiSelectOptionIds;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder numberValue(final Double numberValue) {
        this.numberValue = numberValue;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder singleSelectOptionId(final String singleSelectOptionId) {
        this.singleSelectOptionId = singleSelectOptionId;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInputBuilder textValue(final String textValue) {
        this.textValue = textValue;
        return this;
    }

    public GitHubIssueFieldCreateOrUpdateInput build() {
        return new GitHubIssueFieldCreateOrUpdateInput(confidence, dateValue, delete, fieldId, multiSelectOptionIds, numberValue, rationale, singleSelectOptionId, suggest, textValue);
    }
}
