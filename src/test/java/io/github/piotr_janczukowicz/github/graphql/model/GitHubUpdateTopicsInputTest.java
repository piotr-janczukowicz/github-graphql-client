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
class GitHubUpdateTopicsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubUpdateTopicsInputBuilder builder = GitHubUpdateTopicsInputBuilder.builder(
                        ModelCatalogFixtures.updateTopicsInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTopicNamesIsNull() {
        final GitHubUpdateTopicsInputBuilder builder = GitHubUpdateTopicsInputBuilder.builder(
                        ModelCatalogFixtures.updateTopicsInput())
                .topicNames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("topicNames");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateTopicsInput input = GitHubUpdateTopicsInputBuilder.builder()
                .repositoryId("x")
                .topicNames(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"), entry("topicNames", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateTopicsInput input = GitHubUpdateTopicsInputBuilder.builder()
                .clientMutationId("x")
                .repositoryId("x")
                .topicNames(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("repositoryId", "x"), entry("topicNames", List.of("x")));
    }
}
