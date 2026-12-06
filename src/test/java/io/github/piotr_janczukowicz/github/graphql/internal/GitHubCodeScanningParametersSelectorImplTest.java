package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeScanningToolSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeScanningParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"codeScanningTools\":[{\"alertsThreshold\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitHubCodeScanningParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.codeScanningTools(GitHubCodeScanningToolSelector::alertsThreshold));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCodeScanningParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCodeScanningParametersSelectorImpl::new,
                GitHubCodeScanningParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
