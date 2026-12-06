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
class GitHubRevokeMigratorRoleInputTest {

    private static GitHubRevokeMigratorRoleInputBuilder valid() {
        return GitHubRevokeMigratorRoleInputBuilder.builder(ModelCatalogFixtures.revokeMigratorRoleInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("actor", valid().actor(null)),
                Arguments.of("actorType", valid().actorType(null)),
                Arguments.of("organizationId", valid().organizationId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubRevokeMigratorRoleInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRevokeMigratorRoleInput input = GitHubRevokeMigratorRoleInputBuilder.builder()
                .actor("x")
                .actorType(GitHubActorType.TEAM)
                .organizationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("actor", "x"), entry("actorType", "TEAM"), entry("organizationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRevokeMigratorRoleInput input = GitHubRevokeMigratorRoleInputBuilder.builder()
                .actor("x")
                .actorType(GitHubActorType.TEAM)
                .clientMutationId("x")
                .organizationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("actor", "x"),
                        entry("actorType", "TEAM"),
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"));
    }
}
