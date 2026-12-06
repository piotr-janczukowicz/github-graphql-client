package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNodeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddCommentPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"commentEdge\":{\"cursor\": \"x\"}" + ","
                    + "\"subject\":{\"id\": \"x\"}" + "," + "\"timelineEdge\":{\"cursor\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubAddCommentPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.commentEdge(GitHubIssueCommentEdgeSelector::cursor));
        values.add(selector.subject(GitHubNodeSelector::id));
        values.add(selector.timelineEdge(GitHubIssueTimelineItemEdgeSelector::cursor));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAddCommentPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAddCommentPayloadSelectorImpl::new,
                GitHubAddCommentPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
