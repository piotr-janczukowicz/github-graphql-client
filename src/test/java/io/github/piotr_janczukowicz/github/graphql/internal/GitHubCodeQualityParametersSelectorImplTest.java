package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeQualitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeQualityParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"severity\":\"ALL\"" + "}";

    private static List<Object> readWithArguments(final GitHubCodeQualityParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.severity());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCodeQualityParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCodeQualityParametersSelectorImpl::new,
                GitHubCodeQualityParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubCodeQualitySeverity.ALL);
    }
}
