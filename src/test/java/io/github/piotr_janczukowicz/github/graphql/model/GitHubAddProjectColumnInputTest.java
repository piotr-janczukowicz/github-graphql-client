package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddProjectColumnInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubAddProjectColumnInputBuilder builder = GitHubAddProjectColumnInputBuilder.builder(
                        ModelCatalogFixtures.addProjectColumnInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitHubAddProjectColumnInputBuilder builder = GitHubAddProjectColumnInputBuilder.builder(
                        ModelCatalogFixtures.addProjectColumnInput())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddProjectColumnInput input = GitHubAddProjectColumnInputBuilder.builder()
                .name("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddProjectColumnInput input = GitHubAddProjectColumnInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("name", "x"), entry("projectId", "x"));
    }
}
