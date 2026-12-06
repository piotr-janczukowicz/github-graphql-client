package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnvironmentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"databaseId\":1" + "," + "\"id\":\"x\"" + "," + "\"isPinned\":true"
            + "," + "\"latestCompletedDeployment\":{\"commitOid\": \"x\"}" + "," + "\"name\":\"x\"" + ","
            + "\"pinnedPosition\":1" + ","
            + "\"protectionRules\":{\"nodes\": [{\"databaseId\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubEnvironmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.isPinned());
        values.add(selector.latestCompletedDeployment(GitHubDeploymentSelector::commitOid));
        values.add(selector.name());
        values.add(selector.pinnedPosition());
        values.add(selector.protectionRules(Paging.first(1), GitHubDeploymentProtectionRuleSelector::databaseId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnvironmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubEnvironmentSelectorImpl::new, GitHubEnvironmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", true, "x", "x", 1, new Connection<>(List.of(1), false, null));
    }
}
