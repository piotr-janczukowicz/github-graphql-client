package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"enterprise\":{\"avatarUrl\": \"x\"}" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.enterprise(EnterpriseSelector::avatarUrl));
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelectorImpl selector =
                SelectorReads.mapped(
                        RESPONSE,
                        UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelectorImpl::new,
                        UpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
