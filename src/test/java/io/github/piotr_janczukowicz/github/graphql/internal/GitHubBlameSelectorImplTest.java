package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlameRangeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBlameSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ranges\":[{\"age\": 1}]" + "}";

    private static List<Object> readWithArguments(final GitHubBlameSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ranges(GitHubBlameRangeSelector::age));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubBlameSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubBlameSelectorImpl::new, GitHubBlameSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1));
    }
}
