package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class RemoveEnterpriseSupportEntitlementPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final RemoveEnterpriseSupportEntitlementPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final RemoveEnterpriseSupportEntitlementPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                RemoveEnterpriseSupportEntitlementPayloadSelectorImpl::new,
                RemoveEnterpriseSupportEntitlementPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
