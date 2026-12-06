package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSamlDigestAlgorithm;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"identityProvider\":{\"digestMethod\": \"SHA1\"}" + "}";

    private static List<Object> readWithArguments(
            final GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.identityProvider(GitHubEnterpriseIdentityProviderSelector::digestMethod));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesPayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesPayloadSelectorImpl::new,
                        GitHubRegenerateEnterpriseIdentityProviderRecoveryCodesPayloadSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubSamlDigestAlgorithm.SHA1);
    }
}
