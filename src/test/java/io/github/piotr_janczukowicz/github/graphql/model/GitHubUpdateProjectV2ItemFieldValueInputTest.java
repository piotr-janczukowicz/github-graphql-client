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
class GitHubUpdateProjectV2ItemFieldValueInputTest {

    private static GitHubUpdateProjectV2ItemFieldValueInputBuilder valid() {
        return GitHubUpdateProjectV2ItemFieldValueInputBuilder.builder(
                ModelCatalogFixtures.updateProjectV2ItemFieldValueInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fieldId", valid().fieldId(null)),
                Arguments.of("itemId", valid().itemId(null)),
                Arguments.of("projectId", valid().projectId(null)),
                Arguments.of("value", valid().value(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUpdateProjectV2ItemFieldValueInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectV2ItemFieldValueInput input = GitHubUpdateProjectV2ItemFieldValueInputBuilder.builder()
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .value(GitHubProjectV2FieldValueBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fieldId", "x"),
                        entry("itemId", "x"),
                        entry("projectId", "x"),
                        entry("value", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectV2ItemFieldValueInput input = GitHubUpdateProjectV2ItemFieldValueInputBuilder.builder()
                .clientMutationId("x")
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .value(GitHubProjectV2FieldValueBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fieldId", "x"),
                        entry("itemId", "x"),
                        entry("projectId", "x"),
                        entry("value", Map.ofEntries()));
    }
}
