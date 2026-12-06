package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeploymentReviewSelectorImplTest {

    private static final String RESPONSE = "{" + "\"comment\":\"x\"" + "," + "\"databaseId\":1" + ","
            + "\"environments\":{\"nodes\": [{\"databaseId\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"state\":\"APPROVED\"" + "," + "\"user\":{\"anyPinnableItems\": true}"
            + "}";

    private static List<Object> readWithArguments(final GitHubDeploymentReviewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.comment());
        values.add(selector.databaseId());
        values.add(selector.environments(Paging.first(1), GitHubEnvironmentSelector::databaseId));
        values.add(selector.id());
        values.add(selector.state());
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDeploymentReviewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDeploymentReviewSelectorImpl::new,
                GitHubDeploymentReviewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        1,
                        new Connection<>(List.of(1), false, null),
                        "x",
                        GitHubDeploymentReviewState.APPROVED,
                        true);
    }
}
