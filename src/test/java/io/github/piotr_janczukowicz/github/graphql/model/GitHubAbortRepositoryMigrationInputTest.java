package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAbortRepositoryMigrationInputTest {

    @Test
    void constructor_shouldRefuseNull_whenMigrationIdIsNull() {
        final GitHubAbortRepositoryMigrationInputBuilder builder = GitHubAbortRepositoryMigrationInputBuilder.builder(
                        ModelCatalogFixtures.abortRepositoryMigrationInput())
                .migrationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("migrationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAbortRepositoryMigrationInput input = GitHubAbortRepositoryMigrationInputBuilder.builder()
                .migrationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("migrationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAbortRepositoryMigrationInput input = GitHubAbortRepositoryMigrationInputBuilder.builder()
                .clientMutationId("x")
                .migrationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("migrationId", "x"));
    }
}
