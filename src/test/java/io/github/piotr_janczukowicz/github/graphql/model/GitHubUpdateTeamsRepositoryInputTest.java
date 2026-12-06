package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateTeamsRepositoryInputTest {

    private static GitHubUpdateTeamsRepositoryInputBuilder valid() {
        return GitHubUpdateTeamsRepositoryInputBuilder.builder(ModelCatalogFixtures.updateTeamsRepositoryInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("permission", valid().permission(null)),
                Arguments.of("repositoryId", valid().repositoryId(null)),
                Arguments.of("teamIds", valid().teamIds(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUpdateTeamsRepositoryInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateTeamsRepositoryInput input = GitHubUpdateTeamsRepositoryInputBuilder.builder()
                .permission(GitHubRepositoryPermission.ADMIN)
                .repositoryId("x")
                .teamIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("permission", "ADMIN"), entry("repositoryId", "x"), entry("teamIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateTeamsRepositoryInput input = GitHubUpdateTeamsRepositoryInputBuilder.builder()
                .clientMutationId("x")
                .permission(GitHubRepositoryPermission.ADMIN)
                .repositoryId("x")
                .teamIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("permission", "ADMIN"),
                        entry("repositoryId", "x"),
                        entry("teamIds", List.of("x")));
    }
}
