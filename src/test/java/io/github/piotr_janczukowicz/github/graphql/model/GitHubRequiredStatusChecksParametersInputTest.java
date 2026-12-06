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
class GitHubRequiredStatusChecksParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRequiredStatusChecksIsNull() {
        final GitHubRequiredStatusChecksParametersInputBuilder builder =
                GitHubRequiredStatusChecksParametersInputBuilder.builder(
                                ModelCatalogFixtures.requiredStatusChecksParametersInput())
                        .requiredStatusChecks(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("requiredStatusChecks");
    }

    @Test
    void constructor_shouldRefuseNull_whenStrictRequiredStatusChecksPolicyIsNull() {
        final GitHubRequiredStatusChecksParametersInputBuilder builder =
                GitHubRequiredStatusChecksParametersInputBuilder.builder(
                                ModelCatalogFixtures.requiredStatusChecksParametersInput())
                        .strictRequiredStatusChecksPolicy(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("strictRequiredStatusChecksPolicy");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRequiredStatusChecksParametersInput input =
                GitHubRequiredStatusChecksParametersInputBuilder.builder()
                        .requiredStatusChecks(List.of(GitHubStatusCheckConfigurationInputBuilder.builder()
                                .context("x")
                                .build()))
                        .strictRequiredStatusChecksPolicy(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("requiredStatusChecks", List.of(Map.ofEntries(entry("context", "x")))),
                        entry("strictRequiredStatusChecksPolicy", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRequiredStatusChecksParametersInput input =
                GitHubRequiredStatusChecksParametersInputBuilder.builder()
                        .doNotEnforceOnCreate(true)
                        .requiredStatusChecks(List.of(GitHubStatusCheckConfigurationInputBuilder.builder()
                                .context("x")
                                .build()))
                        .strictRequiredStatusChecksPolicy(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("doNotEnforceOnCreate", true),
                        entry("requiredStatusChecks", List.of(Map.ofEntries(entry("context", "x")))),
                        entry("strictRequiredStatusChecksPolicy", true));
    }
}
