package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlameRangeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitAssociatedPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitAuthorBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCheckSuitesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitHistoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubmoduleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubCommitSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"abbreviatedOid\":\"x\"" + "," + "\"additions\":1" + ","
            + "\"associatedPullRequests\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"author\":{\"avatarUrl\": \"x\"}" + "," + "\"authoredByCommitter\":true" + ","
            + "\"authoredDate\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"authors\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"blame\":{\"ranges\": [{\"age\": 1}]}" + "," + "\"changedFiles\":1" + ","
            + "\"changedFilesIfAvailable\":1" + ","
            + "\"checkSuites\":{\"nodes\": [{\"conclusion\": \"ACTION_REQUIRED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"commitResourcePath\":\"x\"" + "," + "\"commitUrl\":\"x\"" + ","
            + "\"committedDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"committedViaWeb\":true" + ","
            + "\"committer\":{\"avatarUrl\": \"x\"}" + "," + "\"deletions\":1" + ","
            + "\"deployments\":{\"nodes\": [{\"commitOid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"file\":{\"extension\": \"x\"}" + ","
            + "\"history\":{\"nodes\": [{\"abbreviatedOid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"message\":\"x\"" + "," + "\"messageBody\":\"x\"" + ","
            + "\"messageBodyHTML\":\"x\"" + "," + "\"messageHeadline\":\"x\"" + "," + "\"messageHeadlineHTML\":\"x\""
            + "," + "\"oid\":\"x\"" + "," + "\"onBehalfOf\":{\"anyPinnableItems\": true}" + ","
            + "\"parents\":{\"nodes\": [{\"abbreviatedOid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pushedDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"repository\":{\"allowUpdateBranch\": true}"
            + "," + "\"resourcePath\":\"x\"" + "," + "\"signature\":{\"email\": \"x\"}" + ","
            + "\"status\":{\"id\": \"x\"}" + "," + "\"statusCheckRollup\":{\"id\": \"x\"}" + ","
            + "\"submodules\":{\"nodes\": [{\"branch\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"tarballUrl\":\"x\"" + "," + "\"tree\":{\"abbreviatedOid\": \"x\"}" + ","
            + "\"treeResourcePath\":\"x\"" + "," + "\"treeUrl\":\"x\"" + "," + "\"url\":\"x\"" + ","
            + "\"viewerCanSubscribe\":true" + "," + "\"viewerSubscription\":\"IGNORED\"" + "," + "\"zipballUrl\":\"x\""
            + "}";

    private static List<Object> readWithArguments(final GitHubCommitSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.abbreviatedOid());
        values.add(selector.additions());
        values.add(selector.associatedPullRequests(
                Paging.first(1),
                GitHubCommitAssociatedPullRequestsFilterBuilder.builder()
                        .orderBy(GitHubPullRequestOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubPullRequestOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubPullRequestSelector::activeLockReason));
        values.add(selector.author(GitHubGitActorSelector::avatarUrl));
        values.add(selector.authoredByCommitter());
        values.add(selector.authoredDate());
        values.add(selector.authors(Paging.first(1), GitHubGitActorSelector::avatarUrl));
        values.add(selector.blame("x", child -> child.ranges(GitHubBlameRangeSelector::age)));
        values.add(selector.changedFiles());
        values.add(selector.changedFilesIfAvailable());
        values.add(selector.checkSuites(
                Paging.first(1),
                GitHubCommitCheckSuitesFilterBuilder.builder()
                        .filterBy(GitHubCheckSuiteFilterBuilder.builder().build())
                        .build(),
                GitHubCheckSuiteSelector::conclusion));
        values.add(selector.comments(Paging.first(1), GitHubCommitCommentSelector::authorAssociation));
        values.add(selector.commitResourcePath());
        values.add(selector.commitUrl());
        values.add(selector.committedDate());
        values.add(selector.committedViaWeb());
        values.add(selector.committer(GitHubGitActorSelector::avatarUrl));
        values.add(selector.deletions());
        values.add(selector.deployments(
                Paging.first(1),
                GitHubCommitDeploymentsFilterBuilder.builder()
                        .environments(List.of("x"))
                        .orderBy(GitHubDeploymentOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubDeploymentOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubDeploymentSelector::commitOid));
        values.add(selector.file("x", GitHubTreeEntrySelector::extension));
        values.add(selector.history(
                Paging.first(1),
                GitHubCommitHistoryFilterBuilder.builder()
                        .author(GitHubCommitAuthorBuilder.builder().build())
                        .path("x")
                        .since(OffsetDateTime.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .until(OffsetDateTime.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitHubCommitSelector::abbreviatedOid));
        values.add(selector.id());
        values.add(selector.message());
        values.add(selector.messageBody());
        values.add(selector.messageBodyHTML());
        values.add(selector.messageHeadline());
        values.add(selector.messageHeadlineHTML());
        values.add(selector.oid());
        values.add(selector.onBehalfOf(GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.parents(Paging.first(1), GitHubCommitSelector::abbreviatedOid));
        values.add(selector.pushedDate());
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.signature(GitHubGitSignatureSelector::email));
        values.add(selector.status(GitHubStatusSelector::id));
        values.add(selector.statusCheckRollup(GitHubStatusCheckRollupSelector::id));
        values.add(selector.submodules(Paging.first(1), GitHubSubmoduleSelector::branch));
        values.add(selector.tarballUrl());
        values.add(selector.tree(GitHubTreeSelector::abbreviatedOid));
        values.add(selector.treeResourcePath());
        values.add(selector.treeUrl());
        values.add(selector.url());
        values.add(selector.viewerCanSubscribe());
        values.add(selector.viewerSubscription());
        values.add(selector.zipballUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubCommitSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.associatedPullRequests(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        values.add(selector.checkSuites(Paging.first(1), GitHubCheckSuiteSelector::conclusion));
        values.add(selector.deployments(Paging.first(1), GitHubDeploymentSelector::commitOid));
        values.add(selector.history(Paging.first(1), GitHubCommitSelector::abbreviatedOid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCommitSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCommitSelectorImpl::new, GitHubCommitSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        1,
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        List.of(1),
                        1,
                        1,
                        new Connection<>(List.of(GitHubCheckConclusionState.ACTION_REQUIRED), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        1,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        GitHubSubscriptionState.IGNORED,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubCommitSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCommitSelectorImpl::new, GitHubCommitSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubCheckConclusionState.ACTION_REQUIRED), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
