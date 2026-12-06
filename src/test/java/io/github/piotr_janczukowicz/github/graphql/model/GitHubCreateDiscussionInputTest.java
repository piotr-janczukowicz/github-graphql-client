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
class GitHubCreateDiscussionInputTest {

    private static GitHubCreateDiscussionInputBuilder valid() {
        return GitHubCreateDiscussionInputBuilder.builder(ModelCatalogFixtures.createDiscussionInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("body", valid().body(null)),
                Arguments.of("categoryId", valid().categoryId(null)),
                Arguments.of("repositoryId", valid().repositoryId(null)),
                Arguments.of("title", valid().title(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateDiscussionInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateDiscussionInput input = GitHubCreateDiscussionInputBuilder.builder()
                .body("x")
                .categoryId("x")
                .repositoryId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"), entry("categoryId", "x"), entry("repositoryId", "x"), entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateDiscussionInput input = GitHubCreateDiscussionInputBuilder.builder()
                .body("x")
                .categoryId("x")
                .clientMutationId("x")
                .repositoryId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("categoryId", "x"),
                        entry("clientMutationId", "x"),
                        entry("repositoryId", "x"),
                        entry("title", "x"));
    }
}
