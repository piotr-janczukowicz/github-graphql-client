package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubProjectV2IterationTest {

    private static GitHubProjectV2IterationBuilder valid() {
        return GitHubProjectV2IterationBuilder.builder(ModelCatalogFixtures.projectV2Iteration());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("duration", valid().duration(null)),
                Arguments.of("startDate", valid().startDate(null)),
                Arguments.of("title", valid().title(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubProjectV2IterationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubProjectV2Iteration input = GitHubProjectV2IterationBuilder.builder()
                .duration(1)
                .startDate(LocalDate.of(2024, 5, 1))
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("duration", 1), entry("startDate", "2024-05-01"), entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubProjectV2Iteration input = GitHubProjectV2IterationBuilder.builder()
                .duration(1)
                .id("x")
                .startDate(LocalDate.of(2024, 5, 1))
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("duration", 1), entry("id", "x"), entry("startDate", "2024-05-01"), entry("title", "x"));
    }
}
