package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"owner\":{\"__typename\": \"App\", \"clientId\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.owner(child -> child.on(GitHubAppSelector.class, GitHubAppSelector::clientId)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelectorImpl::new,
                        GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
