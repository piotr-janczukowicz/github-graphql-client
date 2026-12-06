package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMaxFilePathLengthParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"maxFilePathLength\":1" + "}";

    private static List<Object> readWithArguments(final GitHubMaxFilePathLengthParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.maxFilePathLength());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubMaxFilePathLengthParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubMaxFilePathLengthParametersSelectorImpl::new,
                GitHubMaxFilePathLengthParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1);
    }
}
