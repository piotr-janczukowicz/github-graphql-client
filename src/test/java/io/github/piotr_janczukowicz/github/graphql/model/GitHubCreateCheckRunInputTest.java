package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateCheckRunInputTest {

    private static GitHubCreateCheckRunInputBuilder valid() {
        return GitHubCreateCheckRunInputBuilder.builder(ModelCatalogFixtures.createCheckRunInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("repositoryId", valid().repositoryId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateCheckRunInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateCheckRunInput input = GitHubCreateCheckRunInputBuilder.builder()
                .headSha("x")
                .name("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("headSha", "x"), entry("name", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateCheckRunInput input = GitHubCreateCheckRunInputBuilder.builder()
                .actions(List.of(GitHubCheckRunActionBuilder.builder()
                        .description("x")
                        .identifier("x")
                        .label("x")
                        .build()))
                .clientMutationId("x")
                .completedAt(Instant.parse("2024-05-01T10:15:30Z"))
                .conclusion(GitHubCheckConclusionState.ACTION_REQUIRED)
                .detailsUrl("x")
                .externalId("x")
                .headSha("x")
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
                        entry("clientMutationId", "x"),
                        entry("completedAt", "2024-05-01T10:15:30Z"),
                        entry("conclusion", "ACTION_REQUIRED"),
                        entry("detailsUrl", "x"),
                        entry("externalId", "x"),
                        entry("headSha", "x"),
                        entry("name", "x"),
                        entry("output", Map.ofEntries(entry("summary", "x"), entry("title", "x"))),
                        entry("repositoryId", "x"),
                        entry("startedAt", "2024-05-01T10:15:30Z"),
                        entry("status", "COMPLETED"));
    }
}
