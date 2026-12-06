package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateProjectV2StatusUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubCreateProjectV2StatusUpdateInputBuilder builder =
                GitHubCreateProjectV2StatusUpdateInputBuilder.builder(
                                ModelCatalogFixtures.createProjectV2StatusUpdateInput())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateProjectV2StatusUpdateInput input = GitHubCreateProjectV2StatusUpdateInputBuilder.builder()
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateProjectV2StatusUpdateInput input = GitHubCreateProjectV2StatusUpdateInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .projectId("x")
                .startDate(LocalDate.of(2024, 5, 1))
                .status(GitHubProjectV2StatusUpdateStatus.AT_RISK)
                .targetDate(LocalDate.of(2024, 5, 1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("projectId", "x"),
                        entry("startDate", "2024-05-01"),
                        entry("status", "AT_RISK"),
                        entry("targetDate", "2024-05-01"));
    }
}
