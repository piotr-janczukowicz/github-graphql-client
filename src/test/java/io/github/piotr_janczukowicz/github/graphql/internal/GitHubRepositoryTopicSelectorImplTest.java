package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryTopicSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"topic\":{\"id\": \"x\"}" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryTopicSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.resourcePath());
        values.add(selector.topic(GitHubTopicSelector::id));
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryTopicSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryTopicSelectorImpl::new,
                GitHubRepositoryTopicSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
