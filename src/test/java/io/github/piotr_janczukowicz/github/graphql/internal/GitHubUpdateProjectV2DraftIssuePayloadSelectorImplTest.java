package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDraftIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectV2DraftIssuePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"draftIssue\":{\"body\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubUpdateProjectV2DraftIssuePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.draftIssue(GitHubDraftIssueSelector::body));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateProjectV2DraftIssuePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateProjectV2DraftIssuePayloadSelectorImpl::new,
                GitHubUpdateProjectV2DraftIssuePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
