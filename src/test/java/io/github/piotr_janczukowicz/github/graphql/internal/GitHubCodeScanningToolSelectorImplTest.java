package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeScanningToolSelectorImplTest {

    private static final String RESPONSE = "{" + "\"alertsThreshold\":\"x\"" + "," + "\"securityAlertsThreshold\":\"x\""
            + "," + "\"tool\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubCodeScanningToolSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.alertsThreshold());
        values.add(selector.securityAlertsThreshold());
        values.add(selector.tool());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCodeScanningToolSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCodeScanningToolSelectorImpl::new,
                GitHubCodeScanningToolSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
