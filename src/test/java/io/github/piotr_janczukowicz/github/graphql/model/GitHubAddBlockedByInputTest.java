package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddBlockedByInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBlockingIssueIdIsNull() {
        final GitHubAddBlockedByInputBuilder builder = GitHubAddBlockedByInputBuilder.builder(
                        ModelCatalogFixtures.addBlockedByInput())
                .blockingIssueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("blockingIssueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubAddBlockedByInputBuilder builder = GitHubAddBlockedByInputBuilder.builder(
                        ModelCatalogFixtures.addBlockedByInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddBlockedByInput input = GitHubAddBlockedByInputBuilder.builder()
                .blockingIssueId("x")
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("blockingIssueId", "x"), entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddBlockedByInput input = GitHubAddBlockedByInputBuilder.builder()
                .blockingIssueId("x")
                .clientMutationId("x")
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("blockingIssueId", "x"), entry("clientMutationId", "x"), entry("issueId", "x"));
    }
}
