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
class GitHubOrganizationPropertyConditionTargetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenExcludeIsNull() {
        final GitHubOrganizationPropertyConditionTargetInputBuilder builder =
                GitHubOrganizationPropertyConditionTargetInputBuilder.builder(
                                ModelCatalogFixtures.organizationPropertyConditionTargetInput())
                        .exclude(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("exclude");
    }

    @Test
    void constructor_shouldRefuseNull_whenIncludeIsNull() {
        final GitHubOrganizationPropertyConditionTargetInputBuilder builder =
                GitHubOrganizationPropertyConditionTargetInputBuilder.builder(
                                ModelCatalogFixtures.organizationPropertyConditionTargetInput())
                        .include(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("include");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubOrganizationPropertyConditionTargetInput input =
                GitHubOrganizationPropertyConditionTargetInputBuilder.builder()
                        .exclude(List.of(GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder()
                                .name("x")
                                .propertyValues(List.of("x"))
                                .build()))
                        .include(List.of(GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder()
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
