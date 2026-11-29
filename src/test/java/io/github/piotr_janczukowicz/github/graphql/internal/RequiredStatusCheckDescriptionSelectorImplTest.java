package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.AppSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class RequiredStatusCheckDescriptionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"app\":{\"clientId\": \"x\"}" + "," + "\"context\":\"x\"" + "}";

    private static List<Object> readWithArguments(final RequiredStatusCheckDescriptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.app(AppSelector::clientId));
        values.add(selector.context());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final RequiredStatusCheckDescriptionSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                RequiredStatusCheckDescriptionSelectorImpl::new,
                RequiredStatusCheckDescriptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
