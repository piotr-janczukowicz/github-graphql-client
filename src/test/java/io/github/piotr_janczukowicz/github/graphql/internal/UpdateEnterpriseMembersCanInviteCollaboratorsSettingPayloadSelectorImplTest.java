package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"enterprise\":{\"avatarUrl\": \"x\"}" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.enterprise(EnterpriseSelector::avatarUrl));
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadSelectorImpl::new,
                UpdateEnterpriseMembersCanInviteCollaboratorsSettingPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
