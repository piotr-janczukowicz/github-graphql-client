package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueDependenciesSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"blockedBy\":1" + "," + "\"blocking\":1" + ","
            + "\"totalBlockedBy\":1" + "," + "\"totalBlocking\":1" + "}";

    private static List<Object> readWithArguments(final GitHubIssueDependenciesSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blockedBy());
        values.add(selector.blocking());
        values.add(selector.totalBlockedBy());
        values.add(selector.totalBlocking());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueDependenciesSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueDependenciesSummarySelectorImpl::new,
                GitHubIssueDependenciesSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1);
    }
}
