package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRequiredDeploymentsParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"requiredDeploymentEnvironments\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitHubRequiredDeploymentsParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.requiredDeploymentEnvironments());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRequiredDeploymentsParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRequiredDeploymentsParametersSelectorImpl::new,
                GitHubRequiredDeploymentsParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
