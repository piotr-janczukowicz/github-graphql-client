package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddPullRequestReviewPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"pullRequestReview\":{\"authorAssociation\": \"COLLABORATOR\"}"
                    + "," + "\"reviewEdge\":{\"cursor\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubAddPullRequestReviewPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.pullRequestReview(GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.reviewEdge(GitHubPullRequestReviewEdgeSelector::cursor));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAddPullRequestReviewPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAddPullRequestReviewPayloadSelectorImpl::new,
                GitHubAddPullRequestReviewPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubCommentAuthorAssociation.COLLABORATOR, "x");
    }
}
