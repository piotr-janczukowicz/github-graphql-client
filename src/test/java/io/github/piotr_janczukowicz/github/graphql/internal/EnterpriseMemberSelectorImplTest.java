package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseUserAccountSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class EnterpriseMemberSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"avatarUrl\":\"x\"" + "," + "\"__typename\":\"EnterpriseUserAccount\"" + "}";

    private static List<Object> readWithArguments(final EnterpriseMemberSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(EnterpriseUserAccountSelector.class, EnterpriseUserAccountSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final EnterpriseMemberSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, EnterpriseMemberSelectorImpl::new, EnterpriseMemberSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
