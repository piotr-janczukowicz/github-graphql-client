package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveEnterpriseSupportEntitlementPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"message\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubRemoveEnterpriseSupportEntitlementPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.message());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRemoveEnterpriseSupportEntitlementPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRemoveEnterpriseSupportEntitlementPayloadSelectorImpl::new,
                GitHubRemoveEnterpriseSupportEntitlementPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
