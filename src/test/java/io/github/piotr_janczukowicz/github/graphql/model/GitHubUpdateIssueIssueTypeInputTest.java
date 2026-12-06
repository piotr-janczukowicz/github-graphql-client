package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIssueIssueTypeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubUpdateIssueIssueTypeInputBuilder builder = GitHubUpdateIssueIssueTypeInputBuilder.builder(
                        ModelCatalogFixtures.updateIssueIssueTypeInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateIssueIssueTypeInput input =
                GitHubUpdateIssueIssueTypeInputBuilder.builder().issueId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateIssueIssueTypeInput input = GitHubUpdateIssueIssueTypeInputBuilder.builder()
                .clientMutationId("x")
                .issueId("x")
                .issueTypeId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("issueId", "x"), entry("issueTypeId", "x"));
    }
}
