package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectV2FieldInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFieldIdIsNull() {
        final GitHubUpdateProjectV2FieldInputBuilder builder = GitHubUpdateProjectV2FieldInputBuilder.builder(
                        ModelCatalogFixtures.updateProjectV2FieldInput())
                .fieldId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fieldId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectV2FieldInput input =
                GitHubUpdateProjectV2FieldInputBuilder.builder().fieldId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fieldId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectV2FieldInput input = GitHubUpdateProjectV2FieldInputBuilder.builder()
                .clientMutationId("x")
                .fieldId("x")
                .iterationConfiguration(GitHubProjectV2IterationFieldConfigurationInputBuilder.builder()
                        .duration(1)
                        .iterations(List.of(GitHubProjectV2IterationBuilder.builder()
                                .duration(1)
                                .startDate(LocalDate.of(2024, 5, 1))
                                .title("x")
                                .build()))
                        .startDate(LocalDate.of(2024, 5, 1))
                        .build())
                .multiSelectOptions(List.of(GitHubProjectV2MultiSelectFieldOptionInputBuilder.builder()
                        .color(GitHubProjectV2SingleSelectFieldOptionColor.BLUE)
                        .description("x")
                        .name("x")
                        .build()))
                .name("x")
                .singleSelectOptions(List.of(GitHubProjectV2SingleSelectFieldOptionInputBuilder.builder()
                        .color(GitHubProjectV2SingleSelectFieldOptionColor.BLUE)
                        .description("x")
                        .name("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fieldId", "x"),
                        entry(
                                "iterationConfiguration",
                                Map.ofEntries(
                                        entry("duration", 1),
                                        entry(
                                                "iterations",
                                                List.of(Map.ofEntries(
                                                        entry("duration", 1),
                                                        entry("startDate", "2024-05-01"),
                                                        entry("title", "x")))),
                                        entry("startDate", "2024-05-01"))),
                        entry(
                                "multiSelectOptions",
                                List.of(Map.ofEntries(
                                        entry("color", "BLUE"), entry("description", "x"), entry("name", "x")))),
                        entry("name", "x"),
                        entry(
                                "singleSelectOptions",
                                List.of(Map.ofEntries(
                                        entry("color", "BLUE"), entry("description", "x"), entry("name", "x")))));
    }
}
