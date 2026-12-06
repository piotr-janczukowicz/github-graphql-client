package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddProjectCardInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectColumnIdIsNull() {
        final GitHubAddProjectCardInputBuilder builder = GitHubAddProjectCardInputBuilder.builder(
                        ModelCatalogFixtures.addProjectCardInput())
                .projectColumnId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectColumnId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddProjectCardInput input =
                GitHubAddProjectCardInputBuilder.builder().projectColumnId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectColumnId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddProjectCardInput input = GitHubAddProjectCardInputBuilder.builder()
                .clientMutationId("x")
                .contentId("x")
                .note("x")
                .projectColumnId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("contentId", "x"),
                        entry("note", "x"),
                        entry("projectColumnId", "x"));
    }
}
