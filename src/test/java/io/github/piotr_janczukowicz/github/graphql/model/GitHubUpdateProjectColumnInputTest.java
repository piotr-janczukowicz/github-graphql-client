package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectColumnInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubUpdateProjectColumnInputBuilder builder = GitHubUpdateProjectColumnInputBuilder.builder(
                        ModelCatalogFixtures.updateProjectColumnInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectColumnIdIsNull() {
        final GitHubUpdateProjectColumnInputBuilder builder = GitHubUpdateProjectColumnInputBuilder.builder(
                        ModelCatalogFixtures.updateProjectColumnInput())
                .projectColumnId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectColumnId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectColumnInput input = GitHubUpdateProjectColumnInputBuilder.builder()
                .name("x")
                .projectColumnId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("projectColumnId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectColumnInput input = GitHubUpdateProjectColumnInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .projectColumnId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("name", "x"), entry("projectColumnId", "x"));
    }
}
