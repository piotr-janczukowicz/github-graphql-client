package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRequiredStatusChecksParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"doNotEnforceOnCreate\":true" + "," + "\"requiredStatusChecks\":[{\"context\": \"x\"}]" + ","
                    + "\"strictRequiredStatusChecksPolicy\":true" + "}";

    private static List<Object> readWithArguments(final GitHubRequiredStatusChecksParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.doNotEnforceOnCreate());
        values.add(selector.requiredStatusChecks(GitHubStatusCheckConfigurationSelector::context));
        values.add(selector.strictRequiredStatusChecksPolicy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRequiredStatusChecksParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRequiredStatusChecksParametersSelectorImpl::new,
                GitHubRequiredStatusChecksParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of("x"), true);
    }
}
