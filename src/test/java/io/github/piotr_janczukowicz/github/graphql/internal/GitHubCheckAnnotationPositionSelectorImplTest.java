package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckAnnotationPositionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"column\":1" + "," + "\"line\":1" + "}";

    private static List<Object> readWithArguments(final GitHubCheckAnnotationPositionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.column());
        values.add(selector.line());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCheckAnnotationPositionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCheckAnnotationPositionSelectorImpl::new,
                GitHubCheckAnnotationPositionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
