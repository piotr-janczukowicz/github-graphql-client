package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeCoverageParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"maxCoverageDrop\":1.5" + "," + "\"minimumCoverage\":1.5" + "}";

    private static List<Object> readWithArguments(final GitHubCodeCoverageParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.maxCoverageDrop());
        values.add(selector.minimumCoverage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCodeCoverageParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCodeCoverageParametersSelectorImpl::new,
                GitHubCodeCoverageParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5);
    }
}
