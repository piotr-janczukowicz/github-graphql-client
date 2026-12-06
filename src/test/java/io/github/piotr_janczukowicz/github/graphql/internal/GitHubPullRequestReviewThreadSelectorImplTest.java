package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiffSide;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadResolutionReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSubjectType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestReviewThreadSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"diffSide\":\"LEFT\"" + "," + "\"id\":\"x\"" + "," + "\"isCollapsed\":true" + ","
            + "\"isOutdated\":true" + "," + "\"isResolved\":true" + "," + "\"line\":1" + "," + "\"originalLine\":1"
            + "," + "\"originalStartLine\":1" + "," + "\"path\":\"x\"" + ","
            + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resolutionReason\":\"ADDRESSED\"" + ","
            + "\"resolvedBy\":{\"anyPinnableItems\": true}" + "," + "\"startDiffSide\":\"LEFT\"" + ","
            + "\"startLine\":1" + "," + "\"subjectType\":\"FILE\"" + "," + "\"viewerCanReply\":true" + ","
            + "\"viewerCanResolve\":true" + "," + "\"viewerCanUnresolve\":true" + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestReviewThreadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comments(
                Paging.first(1),
                GitHubPullRequestReviewThreadCommentsFilterBuilder.builder()
                        .skip(1)
                        .build(),
                GitHubPullRequestReviewCommentSelector::authorAssociation));
        values.add(selector.diffSide());
        values.add(selector.id());
        values.add(selector.isCollapsed());
        values.add(selector.isOutdated());
        values.add(selector.isResolved());
        values.add(selector.line());
        values.add(selector.originalLine());
        values.add(selector.originalStartLine());
        values.add(selector.path());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resolutionReason());
        values.add(selector.resolvedBy(GitHubUserSelector::anyPinnableItems));
        values.add(selector.startDiffSide());
        values.add(selector.startLine());
        values.add(selector.subjectType());
        values.add(selector.viewerCanReply());
        values.add(selector.viewerCanResolve());
        values.add(selector.viewerCanUnresolve());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubPullRequestReviewThreadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comments(Paging.first(1), GitHubPullRequestReviewCommentSelector::authorAssociation));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestReviewThreadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestReviewThreadSelectorImpl::new,
                GitHubPullRequestReviewThreadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        GitHubDiffSide.LEFT,
                        "x",
                        true,
                        true,
                        true,
                        1,
                        1,
                        1,
                        "x",
                        GitHubLockReason.OFF_TOPIC,
                        true,
                        GitHubPullRequestReviewThreadResolutionReason.ADDRESSED,
                        true,
                        GitHubDiffSide.LEFT,
                        1,
                        GitHubPullRequestReviewThreadSubjectType.FILE,
                        true,
                        true,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubPullRequestReviewThreadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestReviewThreadSelectorImpl::new,
                GitHubPullRequestReviewThreadSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null));
    }
}
