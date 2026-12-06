package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEpssSelectorImplTest {

    private static final String RESPONSE = "{" + "\"percentage\":1.5" + "," + "\"percentile\":1.5" + "}";

    private static List<Object> readWithArguments(final GitHubEpssSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.percentage());
        values.add(selector.percentile());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEpssSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubEpssSelectorImpl::new, GitHubEpssSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5);
    }
}
