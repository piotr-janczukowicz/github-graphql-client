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
class GitHubRepositoryPropertyConditionTargetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenExcludeIsNull() {
        final GitHubRepositoryPropertyConditionTargetInputBuilder builder =
                GitHubRepositoryPropertyConditionTargetInputBuilder.builder(
                                ModelCatalogFixtures.repositoryPropertyConditionTargetInput())
                        .exclude(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("exclude");
    }

    @Test
    void constructor_shouldRefuseNull_whenIncludeIsNull() {
        final GitHubRepositoryPropertyConditionTargetInputBuilder builder =
                GitHubRepositoryPropertyConditionTargetInputBuilder.builder(
                                ModelCatalogFixtures.repositoryPropertyConditionTargetInput())
                        .include(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("include");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRepositoryPropertyConditionTargetInput input =
                GitHubRepositoryPropertyConditionTargetInputBuilder.builder()
                        .exclude(List.of(GitHubPropertyTargetDefinitionInputBuilder.builder()
                                .name("x")
                                .propertyValues(List.of("x"))
                                .build()))
                        .include(List.of(GitHubPropertyTargetDefinitionInputBuilder.builder()
                                .name("x")
                                .propertyValues(List.of("x"))
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry(
                                "exclude",
                                List.of(Map.ofEntries(entry("name", "x"), entry("propertyValues", List.of("x"))))),
                        entry(
                                "include",
                                List.of(Map.ofEntries(entry("name", "x"), entry("propertyValues", List.of("x"))))));
    }
}
