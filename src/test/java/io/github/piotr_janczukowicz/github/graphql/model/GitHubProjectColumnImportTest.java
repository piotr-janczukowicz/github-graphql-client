package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectColumnImportTest {

    @Test
    void constructor_shouldRefuseNull_whenColumnNameIsNull() {
        final GitHubProjectColumnImportBuilder builder = GitHubProjectColumnImportBuilder.builder(
                        ModelCatalogFixtures.projectColumnImport())
                .columnName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("columnName");
    }

    @Test
    void constructor_shouldRefuseNull_whenPositionIsNull() {
        final GitHubProjectColumnImportBuilder builder = GitHubProjectColumnImportBuilder.builder(
                        ModelCatalogFixtures.projectColumnImport())
                .position(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("position");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubProjectColumnImport input = GitHubProjectColumnImportBuilder.builder()
                .columnName("x")
                .position(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("columnName", "x"), entry("position", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubProjectColumnImport input = GitHubProjectColumnImportBuilder.builder()
                .columnName("x")
                .issues(List.of(GitHubProjectCardImportBuilder.builder()
                        .number(1)
                        .repository("x")
                        .build()))
                .position(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("columnName", "x"),
                        entry("issues", List.of(Map.ofEntries(entry("number", 1), entry("repository", "x")))),
                        entry("position", 1));
    }
}
