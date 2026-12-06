package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryNameConditionTargetSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"exclude\":[\"x\"]" + "," + "\"include\":[\"x\"]" + "," + "\"protected\":true" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryNameConditionTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exclude());
        values.add(selector.include());
        values.add(selector.isProtected());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryNameConditionTargetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryNameConditionTargetSelectorImpl::new,
                GitHubRepositoryNameConditionTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"), true);
    }
}
