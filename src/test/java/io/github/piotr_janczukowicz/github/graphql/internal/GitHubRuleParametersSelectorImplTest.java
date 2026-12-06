package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchNamePatternParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRuleParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"name\":\"x\"" + "," + "\"__typename\":\"BranchNamePatternParameters\"" + "}";

    private static List<Object> readWithArguments(final GitHubRuleParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitHubBranchNamePatternParametersSelector.class, GitHubBranchNamePatternParametersSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRuleParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRuleParametersSelectorImpl::new,
                GitHubRuleParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
