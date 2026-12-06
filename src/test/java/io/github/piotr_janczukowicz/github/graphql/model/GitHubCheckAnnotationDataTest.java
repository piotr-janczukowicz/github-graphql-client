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
class GitHubCheckAnnotationDataTest {

    private static GitHubCheckAnnotationDataBuilder valid() {
        return GitHubCheckAnnotationDataBuilder.builder(ModelCatalogFixtures.checkAnnotationData());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("annotationLevel", valid().annotationLevel(null)),
                Arguments.of("location", valid().location(null)),
                Arguments.of("message", valid().message(null)),
                Arguments.of("path", valid().path(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCheckAnnotationDataBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCheckAnnotationData input = GitHubCheckAnnotationDataBuilder.builder()
                .annotationLevel(GitHubCheckAnnotationLevel.FAILURE)
                .location(GitHubCheckAnnotationRangeBuilder.builder()
                        .endLine(1)
                        .startLine(1)
                        .build())
                .message("x")
                .path("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("annotationLevel", "FAILURE"),
                        entry("location", Map.ofEntries(entry("endLine", 1), entry("startLine", 1))),
                        entry("message", "x"),
                        entry("path", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCheckAnnotationData input = GitHubCheckAnnotationDataBuilder.builder()
                .annotationLevel(GitHubCheckAnnotationLevel.FAILURE)
                .location(GitHubCheckAnnotationRangeBuilder.builder()
                        .endLine(1)
                        .startLine(1)
                        .build())
                .message("x")
                .path("x")
                .rawDetails("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("annotationLevel", "FAILURE"),
                        entry("location", Map.ofEntries(entry("endLine", 1), entry("startLine", 1))),
                        entry("message", "x"),
                        entry("path", "x"),
                        entry("rawDetails", "x"),
                        entry("title", "x"));
    }
}
