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
class GitHubIssueFieldSingleSelectOptionInputTest {

    private static GitHubIssueFieldSingleSelectOptionInputBuilder valid() {
        return GitHubIssueFieldSingleSelectOptionInputBuilder.builder(
                ModelCatalogFixtures.issueFieldSingleSelectOptionInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("color", valid().color(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("priority", valid().priority(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubIssueFieldSingleSelectOptionInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubIssueFieldSingleSelectOptionInput input = GitHubIssueFieldSingleSelectOptionInputBuilder.builder()
                .color(GitHubIssueFieldSingleSelectOptionColor.BLUE)
                .name("x")
                .priority(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("color", "BLUE"), entry("name", "x"), entry("priority", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubIssueFieldSingleSelectOptionInput input = GitHubIssueFieldSingleSelectOptionInputBuilder.builder()
                .color(GitHubIssueFieldSingleSelectOptionColor.BLUE)
                .description("x")
                .name("x")
                .priority(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("color", "BLUE"), entry("description", "x"), entry("name", "x"), entry("priority", 1));
    }
}
