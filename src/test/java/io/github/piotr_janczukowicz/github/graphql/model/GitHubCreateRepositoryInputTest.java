package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateRepositoryInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepositoryInputBuilder builder = GitHubCreateRepositoryInputBuilder.builder(
                        ModelCatalogFixtures.createRepositoryInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenVisibilityIsNull() {
        final GitHubCreateRepositoryInputBuilder builder = GitHubCreateRepositoryInputBuilder.builder(
                        ModelCatalogFixtures.createRepositoryInput())
                .visibility(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("visibility");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateRepositoryInput input = GitHubCreateRepositoryInputBuilder.builder()
                .name("x")
                .visibility(GitHubRepositoryVisibility.INTERNAL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("visibility", "INTERNAL"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateRepositoryInput input = GitHubCreateRepositoryInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .hasIssuesEnabled(true)
                .hasWikiEnabled(true)
                .homepageUrl("x")
                .name("x")
                .ownerId("x")
                .teamId("x")
                .template(true)
                .visibility(GitHubRepositoryVisibility.INTERNAL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("hasIssuesEnabled", true),
                        entry("hasWikiEnabled", true),
                        entry("homepageUrl", "x"),
                        entry("name", "x"),
                        entry("ownerId", "x"),
                        entry("teamId", "x"),
                        entry("template", true),
                        entry("visibility", "INTERNAL"));
    }
}
