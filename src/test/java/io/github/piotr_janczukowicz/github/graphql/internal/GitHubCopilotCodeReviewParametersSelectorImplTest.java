package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotCodeReviewParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"reviewDraftPullRequests\":true" + "," + "\"reviewOnPush\":true" + "}";

    private static List<Object> readWithArguments(final GitHubCopilotCodeReviewParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reviewDraftPullRequests());
        values.add(selector.reviewOnPush());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCopilotCodeReviewParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCopilotCodeReviewParametersSelectorImpl::new,
                GitHubCopilotCodeReviewParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true);
    }
}
