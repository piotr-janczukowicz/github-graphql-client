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
class GitHubCopyProjectV2InputTest {

    private static GitHubCopyProjectV2InputBuilder valid() {
        return GitHubCopyProjectV2InputBuilder.builder(ModelCatalogFixtures.copyProjectV2Input());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ownerId", valid().ownerId(null)),
                Arguments.of("projectId", valid().projectId(null)),
                Arguments.of("title", valid().title(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCopyProjectV2InputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCopyProjectV2Input input = GitHubCopyProjectV2InputBuilder.builder()
                .ownerId("x")
                .projectId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ownerId", "x"), entry("projectId", "x"), entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCopyProjectV2Input input = GitHubCopyProjectV2InputBuilder.builder()
                .clientMutationId("x")
                .includeDraftIssues(true)
                .ownerId("x")
                .projectId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("includeDraftIssues", true),
                        entry("ownerId", "x"),
                        entry("projectId", "x"),
                        entry("title", "x"));
    }
}
