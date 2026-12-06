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
class GitHubDraftPullRequestReviewCommentTest {

    private static GitHubDraftPullRequestReviewCommentBuilder valid() {
        return GitHubDraftPullRequestReviewCommentBuilder.builder(ModelCatalogFixtures.draftPullRequestReviewComment());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("body", valid().body(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("position", valid().position(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDraftPullRequestReviewCommentBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDraftPullRequestReviewComment input = GitHubDraftPullRequestReviewCommentBuilder.builder()
                .body("x")
                .path("x")
                .position(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("body", "x"), entry("path", "x"), entry("position", 1));
    }
}
