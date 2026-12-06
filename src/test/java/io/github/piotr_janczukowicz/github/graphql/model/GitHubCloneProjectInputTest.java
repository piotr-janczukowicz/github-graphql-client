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
class GitHubCloneProjectInputTest {

    private static GitHubCloneProjectInputBuilder valid() {
        return GitHubCloneProjectInputBuilder.builder(ModelCatalogFixtures.cloneProjectInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("includeWorkflows", valid().includeWorkflows(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("sourceId", valid().sourceId(null)),
                Arguments.of("targetOwnerId", valid().targetOwnerId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCloneProjectInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCloneProjectInput input = GitHubCloneProjectInputBuilder.builder()
                .includeWorkflows(true)
                .name("x")
                .sourceId("x")
                .targetOwnerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("includeWorkflows", true),
                        entry("name", "x"),
                        entry("sourceId", "x"),
                        entry("targetOwnerId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCloneProjectInput input = GitHubCloneProjectInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .includeWorkflows(true)
                .name("x")
                .isPublic(true)
                .sourceId("x")
                .targetOwnerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("includeWorkflows", true),
                        entry("name", "x"),
                        entry("public", true),
                        entry("sourceId", "x"),
                        entry("targetOwnerId", "x"));
    }
}
