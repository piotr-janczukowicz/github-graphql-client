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
class GitHubCreateAttributionInvitationInputTest {

    private static GitHubCreateAttributionInvitationInputBuilder valid() {
        return GitHubCreateAttributionInvitationInputBuilder.builder(
                ModelCatalogFixtures.createAttributionInvitationInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ownerId", valid().ownerId(null)),
                Arguments.of("sourceId", valid().sourceId(null)),
                Arguments.of("targetId", valid().targetId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateAttributionInvitationInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateAttributionInvitationInput input = GitHubCreateAttributionInvitationInputBuilder.builder()
                .ownerId("x")
                .sourceId("x")
                .targetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ownerId", "x"), entry("sourceId", "x"), entry("targetId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateAttributionInvitationInput input = GitHubCreateAttributionInvitationInputBuilder.builder()
                .clientMutationId("x")
                .ownerId("x")
                .sourceId("x")
                .targetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("ownerId", "x"),
                        entry("sourceId", "x"),
                        entry("targetId", "x"));
    }
}
