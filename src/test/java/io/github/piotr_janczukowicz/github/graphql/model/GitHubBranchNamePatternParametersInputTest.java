package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBranchNamePatternParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOperatorIsNull() {
        final GitHubBranchNamePatternParametersInputBuilder builder =
                GitHubBranchNamePatternParametersInputBuilder.builder(
                                ModelCatalogFixtures.branchNamePatternParametersInput())
                        .operator(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operator");
    }

    @Test
    void constructor_shouldRefuseNull_whenPatternIsNull() {
        final GitHubBranchNamePatternParametersInputBuilder builder =
                GitHubBranchNamePatternParametersInputBuilder.builder(
                                ModelCatalogFixtures.branchNamePatternParametersInput())
                        .pattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pattern");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubBranchNamePatternParametersInput input = GitHubBranchNamePatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("operator", "x"), entry("pattern", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubBranchNamePatternParametersInput input = GitHubBranchNamePatternParametersInputBuilder.builder()
                .name("x")
                .negate(true)
                .operator("x")
                .pattern("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"), entry("negate", true), entry("operator", "x"), entry("pattern", "x"));
    }
}
