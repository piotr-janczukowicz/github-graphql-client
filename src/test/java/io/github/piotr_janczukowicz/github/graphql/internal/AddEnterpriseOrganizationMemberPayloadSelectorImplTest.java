package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.UserSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class AddEnterpriseOrganizationMemberPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"users\":[{\"anyPinnableItems\": true}]" + "}";

    private static List<Object> readWithArguments(final AddEnterpriseOrganizationMemberPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.users(UserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final AddEnterpriseOrganizationMemberPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                AddEnterpriseOrganizationMemberPayloadSelectorImpl::new,
                AddEnterpriseOrganizationMemberPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(true));
    }
}
