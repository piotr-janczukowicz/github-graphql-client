package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiffSide;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSubjectType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestThreadCommentsFilterBuilder;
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
class GitHubPullRequestThreadSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"diffSide\":\"LEFT\"" + "," + "\"id\":\"x\"" + "," + "\"isCollapsed\":true" + ","
            + "\"isOutdated\":true" + "," + "\"isResolved\":true" + "," + "\"line\":1" + "," + "\"path\":\"x\"" + ","
            + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resolvedBy\":{\"anyPinnableItems\": true}" + ","
            + "\"startDiffSide\":\"LEFT\"" + "," + "\"startLine\":1" + "," + "\"subjectType\":\"FILE\"" + ","
            + "\"viewerCanReply\":true" + "," + "\"viewerCanResolve\":true" + "," + "\"viewerCanUnresolve\":true" + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestThreadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comments(
                Paging.first(1),
                GitHubPullRequestThreadCommentsFilterBuilder.builder().skip(1).build(),
                GitHubPullRequestReviewCommentSelector::authorAssociation));
        values.add(selector.diffSide());
        values.add(selector.id());
        values.add(selector.isCollapsed());
        values.add(selector.isOutdated());
        values.add(selector.isResolved());
        values.add(selector.line());
        values.add(selector.path());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resolvedBy(GitHubUserSelector::anyPinnableItems));
        values.add(selector.startDiffSide());
        values.add(selector.startLine());
        values.add(selector.subjectType());
        values.add(selector.viewerCanReply());
        values.add(selector.viewerCanResolve());
        values.add(selector.viewerCanUnresolve());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubPullRequestThreadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comments(Paging.first(1), GitHubPullRequestReviewCommentSelector::authorAssociation));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestThreadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestThreadSelectorImpl::new,
                GitHubPullRequestThreadSelectorImplTest::readWithArguments);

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
                        "x",
                        GitHubLockReason.OFF_TOPIC,
                        true,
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
        final GitHubPullRequestThreadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestThreadSelectorImpl::new,
                GitHubPullRequestThreadSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null));
    }
}
