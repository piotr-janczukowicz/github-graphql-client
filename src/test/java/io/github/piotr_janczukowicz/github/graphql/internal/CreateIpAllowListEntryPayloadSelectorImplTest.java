package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.IpAllowListEntrySelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CreateIpAllowListEntryPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"ipAllowListEntry\":{\"allowListValue\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final CreateIpAllowListEntryPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.ipAllowListEntry(IpAllowListEntrySelector::allowListValue));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CreateIpAllowListEntryPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                CreateIpAllowListEntryPayloadSelectorImpl::new,
                CreateIpAllowListEntryPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
