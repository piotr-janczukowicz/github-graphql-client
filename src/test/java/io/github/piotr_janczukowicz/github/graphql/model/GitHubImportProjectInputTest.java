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
class GitHubImportProjectInputTest {

    private static GitHubImportProjectInputBuilder valid() {
        return GitHubImportProjectInputBuilder.builder(ModelCatalogFixtures.importProjectInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("columnImports", valid().columnImports(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("ownerName", valid().ownerName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubImportProjectInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubImportProjectInput input = GitHubImportProjectInputBuilder.builder()
                .columnImports(List.of(GitHubProjectColumnImportBuilder.builder()
                        .columnName("x")
                        .position(1)
                        .build()))
                .name("x")
                .ownerName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("columnImports", List.of(Map.ofEntries(entry("columnName", "x"), entry("position", 1)))),
                        entry("name", "x"),
                        entry("ownerName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubImportProjectInput input = GitHubImportProjectInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .columnImports(List.of(GitHubProjectColumnImportBuilder.builder()
                        .columnName("x")
                        .position(1)
                        .build()))
                .name("x")
                .ownerName("x")
                .isPublic(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("columnImports", List.of(Map.ofEntries(entry("columnName", "x"), entry("position", 1)))),
                        entry("name", "x"),
                        entry("ownerName", "x"),
                        entry("public", true));
    }
}
