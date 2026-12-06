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
class GitHubPropertyTargetDefinitionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubPropertyTargetDefinitionInputBuilder builder = GitHubPropertyTargetDefinitionInputBuilder.builder(
                        ModelCatalogFixtures.propertyTargetDefinitionInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPropertyValuesIsNull() {
        final GitHubPropertyTargetDefinitionInputBuilder builder = GitHubPropertyTargetDefinitionInputBuilder.builder(
                        ModelCatalogFixtures.propertyTargetDefinitionInput())
                .propertyValues(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("propertyValues");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubPropertyTargetDefinitionInput input = GitHubPropertyTargetDefinitionInputBuilder.builder()
                .name("x")
                .propertyValues(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("propertyValues", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubPropertyTargetDefinitionInput input = GitHubPropertyTargetDefinitionInputBuilder.builder()
                .name("x")
                .propertyValues(List.of("x"))
                .source("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("name", "x"), entry("propertyValues", List.of("x")), entry("source", "x"));
    }
}
