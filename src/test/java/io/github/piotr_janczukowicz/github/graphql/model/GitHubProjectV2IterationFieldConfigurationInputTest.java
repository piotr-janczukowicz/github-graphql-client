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
class GitHubProjectV2IterationFieldConfigurationInputTest {

    private static GitHubProjectV2IterationFieldConfigurationInputBuilder valid() {
        return GitHubProjectV2IterationFieldConfigurationInputBuilder.builder(
                ModelCatalogFixtures.projectV2IterationFieldConfigurationInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("duration", valid().duration(null)),
                Arguments.of("iterations", valid().iterations(null)),
                Arguments.of("startDate", valid().startDate(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubProjectV2IterationFieldConfigurationInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubProjectV2IterationFieldConfigurationInput input =
                GitHubProjectV2IterationFieldConfigurationInputBuilder.builder()
                        .duration(1)
                        .iterations(List.of(GitHubProjectV2IterationBuilder.builder()
                                .duration(1)
                                .startDate(LocalDate.of(2024, 5, 1))
                                .title("x")
                                .build()))
                        .startDate(LocalDate.of(2024, 5, 1))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("duration", 1),
                        entry(
                                "iterations",
                                List.of(Map.ofEntries(
                                        entry("duration", 1), entry("startDate", "2024-05-01"), entry("title", "x")))),
                        entry("startDate", "2024-05-01"));
    }
}
