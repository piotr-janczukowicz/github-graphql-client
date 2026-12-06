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
class GitHubUpdateRefsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRefUpdatesIsNull() {
        final GitHubUpdateRefsInputBuilder builder = GitHubUpdateRefsInputBuilder.builder(
                        ModelCatalogFixtures.updateRefsInput())
                .refUpdates(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("refUpdates");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubUpdateRefsInputBuilder builder = GitHubUpdateRefsInputBuilder.builder(
                        ModelCatalogFixtures.updateRefsInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateRefsInput input = GitHubUpdateRefsInputBuilder.builder()
                .refUpdates(List.of(
                        GitHubRefUpdateBuilder.builder().afterOid("x").name("x").build()))
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("refUpdates", List.of(Map.ofEntries(entry("afterOid", "x"), entry("name", "x")))),
                        entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateRefsInput input = GitHubUpdateRefsInputBuilder.builder()
                .clientMutationId("x")
                .refUpdates(List.of(
                        GitHubRefUpdateBuilder.builder().afterOid("x").name("x").build()))
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("refUpdates", List.of(Map.ofEntries(entry("afterOid", "x"), entry("name", "x")))),
                        entry("repositoryId", "x"));
    }
}
