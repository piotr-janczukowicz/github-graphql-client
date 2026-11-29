package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CheckAnnotationPositionSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CheckAnnotationSpanSelectorImplTest {

    private static final String RESPONSE = "{" + "\"end\":{\"column\": 1}" + "," + "\"start\":{\"column\": 1}" + "}";

    private static List<Object> readWithArguments(final CheckAnnotationSpanSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.end(CheckAnnotationPositionSelector::column));
        values.add(selector.start(CheckAnnotationPositionSelector::column));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CheckAnnotationSpanSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, CheckAnnotationSpanSelectorImpl::new, CheckAnnotationSpanSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
