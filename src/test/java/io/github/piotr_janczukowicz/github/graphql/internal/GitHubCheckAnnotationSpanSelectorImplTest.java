package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationPositionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckAnnotationSpanSelectorImplTest {

    private static final String RESPONSE = "{" + "\"end\":{\"column\": 1}" + "," + "\"start\":{\"column\": 1}" + "}";

    private static List<Object> readWithArguments(final GitHubCheckAnnotationSpanSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.end(GitHubCheckAnnotationPositionSelector::column));
        values.add(selector.start(GitHubCheckAnnotationPositionSelector::column));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCheckAnnotationSpanSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCheckAnnotationSpanSelectorImpl::new,
                GitHubCheckAnnotationSpanSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
