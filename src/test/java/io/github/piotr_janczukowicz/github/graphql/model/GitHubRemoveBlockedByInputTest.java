package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveBlockedByInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBlockingIssueIdIsNull() {
        final GitHubRemoveBlockedByInputBuilder builder = GitHubRemoveBlockedByInputBuilder.builder(
                        ModelCatalogFixtures.removeBlockedByInput())
                .blockingIssueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("blockingIssueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubRemoveBlockedByInputBuilder builder = GitHubRemoveBlockedByInputBuilder.builder(
                        ModelCatalogFixtures.removeBlockedByInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRemoveBlockedByInput input = GitHubRemoveBlockedByInputBuilder.builder()
                .blockingIssueId("x")
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("blockingIssueId", "x"), entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRemoveBlockedByInput input = GitHubRemoveBlockedByInputBuilder.builder()
                .blockingIssueId("x")
                .clientMutationId("x")
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("blockingIssueId", "x"), entry("clientMutationId", "x"), entry("issueId", "x"));
    }
}
