package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubHovercardSelectorImplTest {

    private static final String RESPONSE = "{" + "\"contexts\":[{\"message\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitHubHovercardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contexts(GitHubHovercardContextSelector::message));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubHovercardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubHovercardSelectorImpl::new, GitHubHovercardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
