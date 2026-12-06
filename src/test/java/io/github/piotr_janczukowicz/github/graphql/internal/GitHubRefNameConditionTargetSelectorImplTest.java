package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRefNameConditionTargetSelectorImplTest {

    private static final String RESPONSE = "{" + "\"exclude\":[\"x\"]" + "," + "\"include\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitHubRefNameConditionTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exclude());
        values.add(selector.include());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRefNameConditionTargetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRefNameConditionTargetSelectorImpl::new,
                GitHubRefNameConditionTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"));
    }
}
