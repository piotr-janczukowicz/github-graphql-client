package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRuleParametersInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRuleParametersInput input =
                GitHubRuleParametersInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRuleParametersInput input = GitHubRuleParametersInputBuilder.builder()
                .branchNamePattern(GitHubBranchNamePatternParametersInputBuilder.builder()
                        .operator("x")
                        .pattern("x")
                        .build())
                .codeCoverage(GitHubCodeCoverageParametersInputBuilder.builder().build())
                .codeQuality(GitHubCodeQualityParametersInputBuilder.builder()
                        .severity(GitHubCodeQualitySeverity.ALL)
                        .build())
                .codeScanning(GitHubCodeScanningParametersInputBuilder.builder()
                        .codeScanningTools(List.of(GitHubCodeScanningToolInputBuilder.builder()
                                .alertsThreshold("x")
                                .securityAlertsThreshold("x")
                                .tool("x")
                                .build()))
                        .build())
                .commitAuthorEmailPattern(GitHubCommitAuthorEmailPatternParametersInputBuilder.builder()
                        .operator("x")
                        .pattern("x")
                        .build())
                .commitMessagePattern(GitHubCommitMessagePatternParametersInputBuilder.builder()
                        .operator("x")
                        .pattern("x")
                        .build())
                .committerEmailPattern(GitHubCommitterEmailPatternParametersInputBuilder.builder()
                        .operator("x")
                        .pattern("x")
                        .build())
                .copilotCodeReview(
                        GitHubCopilotCodeReviewParametersInputBuilder.builder().build())
                .fileExtensionRestriction(GitHubFileExtensionRestrictionParametersInputBuilder.builder()
                        .restrictedFileExtensions(List.of("x"))
                        .build())
                .filePathRestriction(GitHubFilePathRestrictionParametersInputBuilder.builder()
                        .restrictedFilePaths(List.of("x"))
                        .build())
                .maxFilePathLength(GitHubMaxFilePathLengthParametersInputBuilder.builder()
                        .maxFilePathLength(1)
                        .build())
                .maxFileSize(GitHubMaxFileSizeParametersInputBuilder.builder()
                        .maxFileSize(1)
                        .build())
                .mergeQueue(GitHubMergeQueueParametersInputBuilder.builder()
                        .checkResponseTimeoutMinutes(1)
                        .groupingStrategy(GitHubMergeQueueGroupingStrategy.ALLGREEN)
                        .maxEntriesToBuild(1)
                        .maxEntriesToMerge(1)
                        .mergeMethod(GitHubMergeQueueMergeMethod.MERGE)
                        .minEntriesToMerge(1)
                        .minEntriesToMergeWaitMinutes(1)
                        .build())
                .pullRequest(GitHubPullRequestParametersInputBuilder.builder()
                        .dismissStaleReviewsOnPush(true)
                        .requireCodeOwnerReview(true)
                        .requireLastPushApproval(true)
                        .requiredApprovingReviewCount(1)
                        .requiredReviewThreadResolution(true)
                        .build())
                .requiredDeployments(GitHubRequiredDeploymentsParametersInputBuilder.builder()
                        .requiredDeploymentEnvironments(List.of("x"))
                        .build())
                .requiredStatusChecks(GitHubRequiredStatusChecksParametersInputBuilder.builder()
                        .requiredStatusChecks(List.of(GitHubStatusCheckConfigurationInputBuilder.builder()
                                .context("x")
                                .build()))
                        .strictRequiredStatusChecksPolicy(true)
                        .build())
                .tagNamePattern(GitHubTagNamePatternParametersInputBuilder.builder()
                        .operator("x")
                        .pattern("x")
                        .build())
                .update(GitHubUpdateParametersInputBuilder.builder()
                        .updateAllowsFetchAndMerge(true)
                        .build())
                .workflows(GitHubWorkflowsParametersInputBuilder.builder()
                        .workflows(List.of(GitHubWorkflowFileReferenceInputBuilder.builder()
                                .path("x")
                                .repositoryId(1)
                                .build()))
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("branchNamePattern", Map.ofEntries(entry("operator", "x"), entry("pattern", "x"))),
                        entry("codeCoverage", Map.ofEntries()),
                        entry("codeQuality", Map.ofEntries(entry("severity", "ALL"))),
                        entry(
                                "codeScanning",
                                Map.ofEntries(entry(
                                        "codeScanningTools",
                                        List.of(Map.ofEntries(
                                                entry("alertsThreshold", "x"),
                                                entry("securityAlertsThreshold", "x"),
                                                entry("tool", "x")))))),
                        entry("commitAuthorEmailPattern", Map.ofEntries(entry("operator", "x"), entry("pattern", "x"))),
                        entry("commitMessagePattern", Map.ofEntries(entry("operator", "x"), entry("pattern", "x"))),
                        entry("committerEmailPattern", Map.ofEntries(entry("operator", "x"), entry("pattern", "x"))),
                        entry("copilotCodeReview", Map.ofEntries()),
                        entry(
                                "fileExtensionRestriction",
                                Map.ofEntries(entry("restrictedFileExtensions", List.of("x")))),
                        entry("filePathRestriction", Map.ofEntries(entry("restrictedFilePaths", List.of("x")))),
                        entry("maxFilePathLength", Map.ofEntries(entry("maxFilePathLength", 1))),
                        entry("maxFileSize", Map.ofEntries(entry("maxFileSize", 1))),
                        entry(
                                "mergeQueue",
                                Map.ofEntries(
                                        entry("checkResponseTimeoutMinutes", 1),
                                        entry("groupingStrategy", "ALLGREEN"),
                                        entry("maxEntriesToBuild", 1),
                                        entry("maxEntriesToMerge", 1),
                                        entry("mergeMethod", "MERGE"),
                                        entry("minEntriesToMerge", 1),
                                        entry("minEntriesToMergeWaitMinutes", 1))),
                        entry(
                                "pullRequest",
                                Map.ofEntries(
                                        entry("dismissStaleReviewsOnPush", true),
                                        entry("requireCodeOwnerReview", true),
                                        entry("requireLastPushApproval", true),
                                        entry("requiredApprovingReviewCount", 1),
                                        entry("requiredReviewThreadResolution", true))),
                        entry(
                                "requiredDeployments",
                                Map.ofEntries(entry("requiredDeploymentEnvironments", List.of("x")))),
                        entry(
                                "requiredStatusChecks",
                                Map.ofEntries(
                                        entry("requiredStatusChecks", List.of(Map.ofEntries(entry("context", "x")))),
                                        entry("strictRequiredStatusChecksPolicy", true))),
                        entry("tagNamePattern", Map.ofEntries(entry("operator", "x"), entry("pattern", "x"))),
                        entry("update", Map.ofEntries(entry("updateAllowsFetchAndMerge", true))),
                        entry(
                                "workflows",
                                Map.ofEntries(entry(
                                        "workflows",
                                        List.of(Map.ofEntries(entry("path", "x"), entry("repositoryId", 1)))))));
    }
}
