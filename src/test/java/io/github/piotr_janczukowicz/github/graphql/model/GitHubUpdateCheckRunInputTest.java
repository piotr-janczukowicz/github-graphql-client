package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateCheckRunInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCheckRunIdIsNull() {
        final GitHubUpdateCheckRunInputBuilder builder = GitHubUpdateCheckRunInputBuilder.builder(
                        ModelCatalogFixtures.updateCheckRunInput())
                .checkRunId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("checkRunId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubUpdateCheckRunInputBuilder builder = GitHubUpdateCheckRunInputBuilder.builder(
                        ModelCatalogFixtures.updateCheckRunInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateCheckRunInput input = GitHubUpdateCheckRunInputBuilder.builder()
                .checkRunId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("checkRunId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateCheckRunInput input = GitHubUpdateCheckRunInputBuilder.builder()
                .actions(List.of(GitHubCheckRunActionBuilder.builder()
                        .description("x")
                        .identifier("x")
                        .label("x")
                        .build()))
                .checkRunId("x")
                .clientMutationId("x")
                .completedAt(Instant.parse("2024-05-01T10:15:30Z"))
                .conclusion(GitHubCheckConclusionState.ACTION_REQUIRED)
                .detailsUrl("x")
                .externalId("x")
                .name("x")
                .output(GitHubCheckRunOutputBuilder.builder()
                        .summary("x")
                        .title("x")
                        .build())
                .repositoryId("x")
                .startedAt(Instant.parse("2024-05-01T10:15:30Z"))
                .status(GitHubRequestableCheckStatusState.COMPLETED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry(
                                "actions",
                                List.of(Map.ofEntries(
                                        entry("description", "x"), entry("identifier", "x"), entry("label", "x")))),
                        entry("checkRunId", "x"),
                        entry("clientMutationId", "x"),
                        entry("completedAt", "2024-05-01T10:15:30Z"),
                        entry("conclusion", "ACTION_REQUIRED"),
                        entry("detailsUrl", "x"),
                        entry("externalId", "x"),
                        entry("name", "x"),
                        entry("output", Map.ofEntries(entry("summary", "x"), entry("title", "x"))),
                        entry("repositoryId", "x"),
                        entry("startedAt", "2024-05-01T10:15:30Z"),
                        entry("status", "COMPLETED"));
    }
}
