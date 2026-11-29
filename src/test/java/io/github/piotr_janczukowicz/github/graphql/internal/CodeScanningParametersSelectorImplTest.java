package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CodeScanningToolSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeScanningParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"codeScanningTools\":[{\"alertsThreshold\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final CodeScanningParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.codeScanningTools(CodeScanningToolSelector::alertsThreshold));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CodeScanningParametersSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                CodeScanningParametersSelectorImpl::new,
                CodeScanningParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
