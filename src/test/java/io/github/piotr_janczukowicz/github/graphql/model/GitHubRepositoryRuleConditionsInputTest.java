package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleConditionsInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRepositoryRuleConditionsInput input =
                GitHubRepositoryRuleConditionsInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRepositoryRuleConditionsInput input = GitHubRepositoryRuleConditionsInputBuilder.builder()
                .organizationProperty(GitHubOrganizationPropertyConditionTargetInputBuilder.builder()
                        .exclude(List.of(GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder()
                                .name("x")
                                .propertyValues(List.of("x"))
                                .build()))
                        .include(List.of(GitHubOrganizationPropertyTargetDefinitionInputBuilder.builder()
                                .name("x")
                                .propertyValues(List.of("x"))
                                .build()))
                        .build())
                .refName(GitHubRefNameConditionTargetInputBuilder.builder()
                        .exclude(List.of("x"))
                        .include(List.of("x"))
                        .build())
                .repositoryId(GitHubRepositoryIdConditionTargetInputBuilder.builder()
                        .repositoryIds(List.of("x"))
                        .build())
                .repositoryName(GitHubRepositoryNameConditionTargetInputBuilder.builder()
                        .exclude(List.of("x"))
                        .include(List.of("x"))
                        .build())
                .repositoryProperty(GitHubRepositoryPropertyConditionTargetInputBuilder.builder()
                        .exclude(List.of(GitHubPropertyTargetDefinitionInputBuilder.builder()
                                .name("x")
                                .propertyValues(List.of("x"))
                                .build()))
                        .include(List.of(GitHubPropertyTargetDefinitionInputBuilder.builder()
                                .name("x")
                                .propertyValues(List.of("x"))
                                .build()))
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry(
                                "organizationProperty",
                                Map.ofEntries(
                                        entry(
                                                "exclude",
                                                List.of(Map.ofEntries(
                                                        entry("name", "x"), entry("propertyValues", List.of("x"))))),
                                        entry(
                                                "include",
                                                List.of(Map.ofEntries(
                                                        entry("name", "x"), entry("propertyValues", List.of("x"))))))),
                        entry("refName", Map.ofEntries(entry("exclude", List.of("x")), entry("include", List.of("x")))),
                        entry("repositoryId", Map.ofEntries(entry("repositoryIds", List.of("x")))),
                        entry(
                                "repositoryName",
                                Map.ofEntries(entry("exclude", List.of("x")), entry("include", List.of("x")))),
                        entry(
                                "repositoryProperty",
                                Map.ofEntries(
                                        entry(
                                                "exclude",
                                                List.of(Map.ofEntries(
                                                        entry("name", "x"), entry("propertyValues", List.of("x"))))),
                                        entry(
                                                "include",
                                                List.of(Map.ofEntries(
                                                        entry("name", "x"), entry("propertyValues", List.of("x"))))))));
    }
}
