package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class CommitAuthorEmailPatternParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOperatorIsNull() {
        final CommitAuthorEmailPatternParametersInputBuilder builder =
                CommitAuthorEmailPatternParametersInputBuilder.builder(
                                ModelCatalogFixtures.commitAuthorEmailPatternParametersInput())
                        .operator(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operator");
    }

    @Test
    void constructor_shouldRefuseNull_whenPatternIsNull() {
        final CommitAuthorEmailPatternParametersInputBuilder builder =
                CommitAuthorEmailPatternParametersInputBuilder.builder(
                                ModelCatalogFixtures.commitAuthorEmailPatternParametersInput())
                        .pattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pattern");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CommitAuthorEmailPatternParametersInput input = CommitAuthorEmailPatternParametersInputBuilder.builder()
                .operator("x")
                .pattern("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("operator", "x"), entry("pattern", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CommitAuthorEmailPatternParametersInput input = CommitAuthorEmailPatternParametersInputBuilder.builder()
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
