package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"enterprise\":{\"avatarUrl\": \"x\"}" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadSelectorImpl::new,
                        GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingPayloadSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
