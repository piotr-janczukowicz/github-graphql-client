package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleParametersInputBuilder {

    private GitHubBranchNamePatternParametersInput branchNamePattern;
    private GitHubCodeCoverageParametersInput codeCoverage;
    private GitHubCodeQualityParametersInput codeQuality;
    private GitHubCodeScanningParametersInput codeScanning;
    private GitHubCommitAuthorEmailPatternParametersInput commitAuthorEmailPattern;
    private GitHubCommitMessagePatternParametersInput commitMessagePattern;
    private GitHubCommitterEmailPatternParametersInput committerEmailPattern;
    private GitHubCopilotCodeReviewParametersInput copilotCodeReview;
    private GitHubFileExtensionRestrictionParametersInput fileExtensionRestriction;
    private GitHubFilePathRestrictionParametersInput filePathRestriction;
    private GitHubMaxFilePathLengthParametersInput maxFilePathLength;
    private GitHubMaxFileSizeParametersInput maxFileSize;
    private GitHubMergeQueueParametersInput mergeQueue;
    private GitHubPullRequestParametersInput pullRequest;
    private GitHubRequiredDeploymentsParametersInput requiredDeployments;
    private GitHubRequiredStatusChecksParametersInput requiredStatusChecks;
    private GitHubTagNamePatternParametersInput tagNamePattern;
    private GitHubUpdateParametersInput update;
    private GitHubWorkflowsParametersInput workflows;

    private GitHubRuleParametersInputBuilder() {}

    public static GitHubRuleParametersInputBuilder builder() {
        return new GitHubRuleParametersInputBuilder();
    }

    public static GitHubRuleParametersInputBuilder builder(final GitHubRuleParametersInput from) {
        return new GitHubRuleParametersInputBuilder()
                .branchNamePattern(from.branchNamePattern())
                .codeCoverage(from.codeCoverage())
                .codeQuality(from.codeQuality())
                .codeScanning(from.codeScanning())
                .commitAuthorEmailPattern(from.commitAuthorEmailPattern())
                .commitMessagePattern(from.commitMessagePattern())
                .committerEmailPattern(from.committerEmailPattern())
                .copilotCodeReview(from.copilotCodeReview())
                .fileExtensionRestriction(from.fileExtensionRestriction())
                .filePathRestriction(from.filePathRestriction())
                .maxFilePathLength(from.maxFilePathLength())
                .maxFileSize(from.maxFileSize())
                .mergeQueue(from.mergeQueue())
                .pullRequest(from.pullRequest())
                .requiredDeployments(from.requiredDeployments())
                .requiredStatusChecks(from.requiredStatusChecks())
                .tagNamePattern(from.tagNamePattern())
                .update(from.update())
                .workflows(from.workflows());
    }

    public GitHubRuleParametersInputBuilder branchNamePattern(final GitHubBranchNamePatternParametersInput branchNamePattern) {
        this.branchNamePattern = branchNamePattern;
        return this;
    }

    public GitHubRuleParametersInputBuilder codeCoverage(final GitHubCodeCoverageParametersInput codeCoverage) {
        this.codeCoverage = codeCoverage;
        return this;
    }

    public GitHubRuleParametersInputBuilder codeQuality(final GitHubCodeQualityParametersInput codeQuality) {
        this.codeQuality = codeQuality;
        return this;
    }

    public GitHubRuleParametersInputBuilder codeScanning(final GitHubCodeScanningParametersInput codeScanning) {
        this.codeScanning = codeScanning;
        return this;
    }

    public GitHubRuleParametersInputBuilder commitAuthorEmailPattern(final GitHubCommitAuthorEmailPatternParametersInput commitAuthorEmailPattern) {
        this.commitAuthorEmailPattern = commitAuthorEmailPattern;
        return this;
    }

    public GitHubRuleParametersInputBuilder commitMessagePattern(final GitHubCommitMessagePatternParametersInput commitMessagePattern) {
        this.commitMessagePattern = commitMessagePattern;
        return this;
    }

    public GitHubRuleParametersInputBuilder committerEmailPattern(final GitHubCommitterEmailPatternParametersInput committerEmailPattern) {
        this.committerEmailPattern = committerEmailPattern;
        return this;
    }

    public GitHubRuleParametersInputBuilder copilotCodeReview(final GitHubCopilotCodeReviewParametersInput copilotCodeReview) {
        this.copilotCodeReview = copilotCodeReview;
        return this;
    }

    public GitHubRuleParametersInputBuilder fileExtensionRestriction(final GitHubFileExtensionRestrictionParametersInput fileExtensionRestriction) {
        this.fileExtensionRestriction = fileExtensionRestriction;
        return this;
    }

    public GitHubRuleParametersInputBuilder filePathRestriction(final GitHubFilePathRestrictionParametersInput filePathRestriction) {
        this.filePathRestriction = filePathRestriction;
        return this;
    }

    public GitHubRuleParametersInputBuilder maxFilePathLength(final GitHubMaxFilePathLengthParametersInput maxFilePathLength) {
        this.maxFilePathLength = maxFilePathLength;
        return this;
    }

    public GitHubRuleParametersInputBuilder maxFileSize(final GitHubMaxFileSizeParametersInput maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitHubRuleParametersInputBuilder mergeQueue(final GitHubMergeQueueParametersInput mergeQueue) {
        this.mergeQueue = mergeQueue;
        return this;
    }

    public GitHubRuleParametersInputBuilder pullRequest(final GitHubPullRequestParametersInput pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubRuleParametersInputBuilder requiredDeployments(final GitHubRequiredDeploymentsParametersInput requiredDeployments) {
        this.requiredDeployments = requiredDeployments;
        return this;
    }

    public GitHubRuleParametersInputBuilder requiredStatusChecks(final GitHubRequiredStatusChecksParametersInput requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubRuleParametersInputBuilder tagNamePattern(final GitHubTagNamePatternParametersInput tagNamePattern) {
        this.tagNamePattern = tagNamePattern;
        return this;
    }

    public GitHubRuleParametersInputBuilder update(final GitHubUpdateParametersInput update) {
        this.update = update;
        return this;
    }

    public GitHubRuleParametersInputBuilder workflows(final GitHubWorkflowsParametersInput workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubRuleParametersInput build() {
        return new GitHubRuleParametersInput(branchNamePattern, codeCoverage, codeQuality, codeScanning, commitAuthorEmailPattern, commitMessagePattern, committerEmailPattern, copilotCodeReview, fileExtensionRestriction, filePathRestriction, maxFilePathLength, maxFileSize, mergeQueue, pullRequest, requiredDeployments, requiredStatusChecks, tagNamePattern, update, workflows);
    }
}
