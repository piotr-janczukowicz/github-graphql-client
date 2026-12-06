package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddPullRequestReviewCommentPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"comment\":{\"authorAssociation\": \"COLLABORATOR\"}" + ","
                    + "\"commentEdge\":{\"cursor\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubAddPullRequestReviewCommentPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.comment(GitHubPullRequestReviewCommentSelector::authorAssociation));
        values.add(selector.commentEdge(GitHubPullRequestReviewCommentEdgeSelector::cursor));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAddPullRequestReviewCommentPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAddPullRequestReviewCommentPayloadSelectorImpl::new,
                GitHubAddPullRequestReviewCommentPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubCommentAuthorAssociation.COLLABORATOR, "x");
    }
}
