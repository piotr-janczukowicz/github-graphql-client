package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryPropertyConditionTargetSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"exclude\":[{\"name\": \"x\"}]" + "," + "\"include\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryPropertyConditionTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exclude(GitHubPropertyTargetDefinitionSelector::name));
        values.add(selector.include(GitHubPropertyTargetDefinitionSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryPropertyConditionTargetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryPropertyConditionTargetSelectorImpl::new,
                GitHubRepositoryPropertyConditionTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"));
    }
}
