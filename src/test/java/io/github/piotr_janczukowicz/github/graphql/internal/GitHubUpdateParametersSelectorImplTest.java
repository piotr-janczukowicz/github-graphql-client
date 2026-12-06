package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"updateAllowsFetchAndMerge\":true" + "}";

    private static List<Object> readWithArguments(final GitHubUpdateParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.updateAllowsFetchAndMerge());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateParametersSelectorImpl::new,
                GitHubUpdateParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
