package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryCopilotCodeReviewEffortSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"configured\":\"ADAPTIVE\"" + "," + "\"effective\":\"ADAPTIVE\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryCopilotCodeReviewEffortSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.configured());
        values.add(selector.effective());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryCopilotCodeReviewEffortSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryCopilotCodeReviewEffortSelectorImpl::new,
                GitHubRepositoryCopilotCodeReviewEffortSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubCopilotCodeReviewEffortLevel.ADAPTIVE, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE);
    }
}
