package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectCardImportTest {

    @Test
    void constructor_shouldRefuseNull_whenNumberIsNull() {
        final GitHubProjectCardImportBuilder builder = GitHubProjectCardImportBuilder.builder(
                        ModelCatalogFixtures.projectCardImport())
                .number(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("number");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIsNull() {
        final GitHubProjectCardImportBuilder builder = GitHubProjectCardImportBuilder.builder(
                        ModelCatalogFixtures.projectCardImport())
                .repository(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repository");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubProjectCardImport input = GitHubProjectCardImportBuilder.builder()
                .number(1)
                .repository("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("number", 1), entry("repository", "x"));
    }
}
