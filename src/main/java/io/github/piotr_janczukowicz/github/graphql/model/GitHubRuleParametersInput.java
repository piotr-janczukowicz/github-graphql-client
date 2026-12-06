package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRuleParametersInput(
        @Nullable GitHubBranchNamePatternParametersInput branchNamePattern,
        @Nullable GitHubCodeCoverageParametersInput codeCoverage,
        @Nullable GitHubCodeQualityParametersInput codeQuality,
        @Nullable GitHubCodeScanningParametersInput codeScanning,
        @Nullable GitHubCommitAuthorEmailPatternParametersInput commitAuthorEmailPattern,
        @Nullable GitHubCommitMessagePatternParametersInput commitMessagePattern,
        @Nullable GitHubCommitterEmailPatternParametersInput committerEmailPattern,
        @Nullable GitHubCopilotCodeReviewParametersInput copilotCodeReview,
        @Nullable GitHubFileExtensionRestrictionParametersInput fileExtensionRestriction,
        @Nullable GitHubFilePathRestrictionParametersInput filePathRestriction,
        @Nullable GitHubMaxFilePathLengthParametersInput maxFilePathLength,
        @Nullable GitHubMaxFileSizeParametersInput maxFileSize,
        @Nullable GitHubMergeQueueParametersInput mergeQueue,
        @Nullable GitHubPullRequestParametersInput pullRequest,
        @Nullable GitHubRequiredDeploymentsParametersInput requiredDeployments,
        @Nullable GitHubRequiredStatusChecksParametersInput requiredStatusChecks,
        @Nullable GitHubTagNamePatternParametersInput tagNamePattern,
        @Nullable GitHubUpdateParametersInput update,
        @Nullable GitHubWorkflowsParametersInput workflows) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("branchNamePattern", branchNamePattern, GitHubBranchNamePatternParametersInput::toVariable)
                .value("codeCoverage", codeCoverage, GitHubCodeCoverageParametersInput::toVariable)
                .value("codeQuality", codeQuality, GitHubCodeQualityParametersInput::toVariable)
                .value("codeScanning", codeScanning, GitHubCodeScanningParametersInput::toVariable)
                .value(
                        "commitAuthorEmailPattern",
                        commitAuthorEmailPattern,
                        GitHubCommitAuthorEmailPatternParametersInput::toVariable)
                .value(
                        "commitMessagePattern",
                        commitMessagePattern,
                        GitHubCommitMessagePatternParametersInput::toVariable)
                .value(
                        "committerEmailPattern",
                        committerEmailPattern,
                        GitHubCommitterEmailPatternParametersInput::toVariable)
                .value("copilotCodeReview", copilotCodeReview, GitHubCopilotCodeReviewParametersInput::toVariable)
                .value(
                        "fileExtensionRestriction",
                        fileExtensionRestriction,
                        GitHubFileExtensionRestrictionParametersInput::toVariable)
                .value("filePathRestriction", filePathRestriction, GitHubFilePathRestrictionParametersInput::toVariable)
                .value("maxFilePathLength", maxFilePathLength, GitHubMaxFilePathLengthParametersInput::toVariable)
                .value("maxFileSize", maxFileSize, GitHubMaxFileSizeParametersInput::toVariable)
                .value("mergeQueue", mergeQueue, GitHubMergeQueueParametersInput::toVariable)
                .value("pullRequest", pullRequest, GitHubPullRequestParametersInput::toVariable)
                .value("requiredDeployments", requiredDeployments, GitHubRequiredDeploymentsParametersInput::toVariable)
                .value(
                        "requiredStatusChecks",
                        requiredStatusChecks,
                        GitHubRequiredStatusChecksParametersInput::toVariable)
                .value("tagNamePattern", tagNamePattern, GitHubTagNamePatternParametersInput::toVariable)
                .value("update", update, GitHubUpdateParametersInput::toVariable)
                .value("workflows", workflows, GitHubWorkflowsParametersInput::toVariable)
                .build();
    }
}
