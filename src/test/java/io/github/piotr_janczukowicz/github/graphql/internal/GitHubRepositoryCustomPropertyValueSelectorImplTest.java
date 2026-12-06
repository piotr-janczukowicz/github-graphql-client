package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryCustomPropertyValueSelectorImplTest {

    private static final String RESPONSE = "{" + "\"propertyName\":\"x\"" + "," + "\"value\":\"text\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryCustomPropertyValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.propertyName());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryCustomPropertyValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryCustomPropertyValueSelectorImpl::new,
                GitHubRepositoryCustomPropertyValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubCustomPropertyValue.of("text"));
    }
}
