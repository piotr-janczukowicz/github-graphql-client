package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RuleParametersInput(
        @Nullable BranchNamePatternParametersInput branchNamePattern,
        @Nullable CodeCoverageParametersInput codeCoverage,
        @Nullable CodeQualityParametersInput codeQuality,
        @Nullable CodeScanningParametersInput codeScanning,
        @Nullable CommitAuthorEmailPatternParametersInput commitAuthorEmailPattern,
        @Nullable CommitMessagePatternParametersInput commitMessagePattern,
        @Nullable CommitterEmailPatternParametersInput committerEmailPattern,
        @Nullable CopilotCodeReviewParametersInput copilotCodeReview,
        @Nullable FileExtensionRestrictionParametersInput fileExtensionRestriction,
        @Nullable FilePathRestrictionParametersInput filePathRestriction,
        @Nullable MaxFilePathLengthParametersInput maxFilePathLength,
        @Nullable MaxFileSizeParametersInput maxFileSize,
        @Nullable MergeQueueParametersInput mergeQueue,
        @Nullable PullRequestParametersInput pullRequest,
        @Nullable RequiredDeploymentsParametersInput requiredDeployments,
        @Nullable RequiredStatusChecksParametersInput requiredStatusChecks,
        @Nullable TagNamePatternParametersInput tagNamePattern,
        @Nullable UpdateParametersInput update,
        @Nullable WorkflowsParametersInput workflows) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("branchNamePattern", branchNamePattern, BranchNamePatternParametersInput::toVariable)
                .value("codeCoverage", codeCoverage, CodeCoverageParametersInput::toVariable)
                .value("codeQuality", codeQuality, CodeQualityParametersInput::toVariable)
                .value("codeScanning", codeScanning, CodeScanningParametersInput::toVariable)
                .value(
                        "commitAuthorEmailPattern",
                        commitAuthorEmailPattern,
                        CommitAuthorEmailPatternParametersInput::toVariable)
                .value("commitMessagePattern", commitMessagePattern, CommitMessagePatternParametersInput::toVariable)
                .value("committerEmailPattern", committerEmailPattern, CommitterEmailPatternParametersInput::toVariable)
                .value("copilotCodeReview", copilotCodeReview, CopilotCodeReviewParametersInput::toVariable)
                .value(
                        "fileExtensionRestriction",
                        fileExtensionRestriction,
                        FileExtensionRestrictionParametersInput::toVariable)
                .value("filePathRestriction", filePathRestriction, FilePathRestrictionParametersInput::toVariable)
                .value("maxFilePathLength", maxFilePathLength, MaxFilePathLengthParametersInput::toVariable)
                .value("maxFileSize", maxFileSize, MaxFileSizeParametersInput::toVariable)
                .value("mergeQueue", mergeQueue, MergeQueueParametersInput::toVariable)
                .value("pullRequest", pullRequest, PullRequestParametersInput::toVariable)
                .value("requiredDeployments", requiredDeployments, RequiredDeploymentsParametersInput::toVariable)
                .value("requiredStatusChecks", requiredStatusChecks, RequiredStatusChecksParametersInput::toVariable)
                .value("tagNamePattern", tagNamePattern, TagNamePatternParametersInput::toVariable)
                .value("update", update, UpdateParametersInput::toVariable)
                .value("workflows", workflows, WorkflowsParametersInput::toVariable)
                .build();
    }
}
