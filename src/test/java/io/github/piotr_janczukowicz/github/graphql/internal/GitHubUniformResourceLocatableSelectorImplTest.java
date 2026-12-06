package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUniformResourceLocatableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"resourcePath\":\"x\"" + "," + "\"url\":\"x\"" + ","
            + "\"avatarUrl\":\"x\"" + "," + "\"__typename\":\"Bot\"" + "}";

    private static List<Object> readWithArguments(final GitHubUniformResourceLocatableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.resourcePath());
        values.add(selector.url());
        values.add(selector.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUniformResourceLocatableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUniformResourceLocatableSelectorImpl::new,
                GitHubUniformResourceLocatableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
