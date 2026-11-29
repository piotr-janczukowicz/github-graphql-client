package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestReviewEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.PullRequestReviewSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class AddPullRequestReviewPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"pullRequestReview\":{\"authorAssociation\": \"COLLABORATOR\"}"
                    + "," + "\"reviewEdge\":{\"cursor\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final AddPullRequestReviewPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.pullRequestReview(PullRequestReviewSelector::authorAssociation));
        values.add(selector.reviewEdge(PullRequestReviewEdgeSelector::cursor));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final AddPullRequestReviewPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                AddPullRequestReviewPayloadSelectorImpl::new,
                AddPullRequestReviewPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", CommentAuthorAssociation.COLLABORATOR, "x");
    }
}
