package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class CreateProjectV2FieldPayloadTest {

    private static CreateProjectV2FieldPayloadBuilder valid() {
        return CreateProjectV2FieldPayloadBuilder.builder(ModelCatalogFixtures.createProjectV2FieldPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("dataType", valid().dataType(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("projectId", valid().projectId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateProjectV2FieldPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateProjectV2FieldPayload input = CreateProjectV2FieldPayloadBuilder.builder()
                .dataType(ProjectV2CustomFieldType.DATE)
                .name("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("dataType", "DATE"), entry("name", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateProjectV2FieldPayload input = CreateProjectV2FieldPayloadBuilder.builder()
                .clientMutationId("x")
                .dataType(ProjectV2CustomFieldType.DATE)
                .iterationConfiguration(ProjectV2IterationFieldConfigurationInputBuilder.builder()
                        .duration(1)
                        .iterations(List.of(ProjectV2IterationBuilder.builder()
                                .duration(1)
                                .startDate(LocalDate.of(2024, 5, 1))
                                .title("x")
                                .build()))
                        .startDate(LocalDate.of(2024, 5, 1))
                        .build())
                .multiSelectOptions(List.of(ProjectV2MultiSelectFieldOptionInputBuilder.builder()
                        .color(ProjectV2SingleSelectFieldOptionColor.BLUE)
                        .description("x")
                        .name("x")
                        .build()))
                .name("x")
                .projectId("x")
                .singleSelectOptions(List.of(ProjectV2SingleSelectFieldOptionInputBuilder.builder()
                        .color(ProjectV2SingleSelectFieldOptionColor.BLUE)
                        .description("x")
                        .name("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("dataType", "DATE"),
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
                        entry("projectId", "x"),
                        entry(
                                "singleSelectOptions",
                                List.of(Map.ofEntries(
                                        entry("color", "BLUE"), entry("description", "x"), entry("name", "x")))));
    }
}
