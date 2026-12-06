package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSuggestedReviewerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"isAuthor\":true" + "," + "\"isCommenter\":true" + ","
            + "\"reviewer\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubSuggestedReviewerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.isAuthor());
        values.add(selector.isCommenter());
        values.add(selector.reviewer(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSuggestedReviewerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSuggestedReviewerSelectorImpl::new,
                GitHubSuggestedReviewerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true);
    }
}
