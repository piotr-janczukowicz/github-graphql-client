package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CopilotCodeReviewParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"reviewDraftPullRequests\":true" + "," + "\"reviewOnPush\":true" + "}";

    private static List<Object> readWithArguments(final CopilotCodeReviewParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reviewDraftPullRequests());
        values.add(selector.reviewOnPush());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CopilotCodeReviewParametersSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                CopilotCodeReviewParametersSelectorImpl::new,
                CopilotCodeReviewParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true);
    }
}
