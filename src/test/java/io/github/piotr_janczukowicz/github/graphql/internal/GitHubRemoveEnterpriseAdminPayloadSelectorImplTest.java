package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveEnterpriseAdminPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"admin\":{\"anyPinnableItems\": true}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"enterprise\":{\"avatarUrl\": \"x\"}" + "," + "\"message\":\"x\""
            + "," + "\"viewer\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubRemoveEnterpriseAdminPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.admin(GitHubUserSelector::anyPinnableItems));
        values.add(selector.clientMutationId());
        values.add(selector.enterprise(GitHubEnterpriseSelector::avatarUrl));
        values.add(selector.message());
        values.add(selector.viewer(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRemoveEnterpriseAdminPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRemoveEnterpriseAdminPayloadSelectorImpl::new,
                GitHubRemoveEnterpriseAdminPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x", true);
    }
}
