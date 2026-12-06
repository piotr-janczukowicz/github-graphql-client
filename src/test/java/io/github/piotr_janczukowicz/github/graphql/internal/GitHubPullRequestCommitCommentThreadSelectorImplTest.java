package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestCommitCommentThreadSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"commit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"path\":\"x\"" + ","
            + "\"position\":1" + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"repository\":{\"allowUpdateBranch\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestCommitCommentThreadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comments(Paging.first(1), GitHubCommitCommentSelector::authorAssociation));
        values.add(selector.commit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.id());
        values.add(selector.path());
        values.add(selector.position());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestCommitCommentThreadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestCommitCommentThreadSelectorImpl::new,
                GitHubPullRequestCommitCommentThreadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        "x",
                        "x",
                        "x",
                        1,
                        GitHubLockReason.OFF_TOPIC,
                        true);
    }
}
