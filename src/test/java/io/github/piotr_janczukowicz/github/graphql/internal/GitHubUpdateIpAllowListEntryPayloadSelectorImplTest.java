package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIpAllowListEntryPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"ipAllowListEntry\":{\"allowListValue\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubUpdateIpAllowListEntryPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.ipAllowListEntry(GitHubIpAllowListEntrySelector::allowListValue));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateIpAllowListEntryPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateIpAllowListEntryPayloadSelectorImpl::new,
                GitHubUpdateIpAllowListEntryPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
