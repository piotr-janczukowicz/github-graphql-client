package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubProjectV2SingleSelectFieldOptionInputTest {

    private static GitHubProjectV2SingleSelectFieldOptionInputBuilder valid() {
        return GitHubProjectV2SingleSelectFieldOptionInputBuilder.builder(
                ModelCatalogFixtures.projectV2SingleSelectFieldOptionInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("color", valid().color(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("name", valid().name(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubProjectV2SingleSelectFieldOptionInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubProjectV2SingleSelectFieldOptionInput input =
                GitHubProjectV2SingleSelectFieldOptionInputBuilder.builder()
                        .color(GitHubProjectV2SingleSelectFieldOptionColor.BLUE)
                        .description("x")
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("color", "BLUE"), entry("description", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubProjectV2SingleSelectFieldOptionInput input =
                GitHubProjectV2SingleSelectFieldOptionInputBuilder.builder()
                        .color(GitHubProjectV2SingleSelectFieldOptionColor.BLUE)
                        .description("x")
                        .id("x")
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("color", "BLUE"), entry("description", "x"), entry("id", "x"), entry("name", "x"));
    }
}
