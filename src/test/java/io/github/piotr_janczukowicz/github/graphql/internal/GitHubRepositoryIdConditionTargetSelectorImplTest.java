package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryIdConditionTargetSelectorImplTest {

    private static final String RESPONSE = "{" + "\"repositoryIds\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryIdConditionTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.repositoryIds());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryIdConditionTargetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryIdConditionTargetSelectorImpl::new,
                GitHubRepositoryIdConditionTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
