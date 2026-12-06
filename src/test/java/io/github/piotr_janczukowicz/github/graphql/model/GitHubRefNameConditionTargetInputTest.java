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
class GitHubRefNameConditionTargetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenExcludeIsNull() {
        final GitHubRefNameConditionTargetInputBuilder builder = GitHubRefNameConditionTargetInputBuilder.builder(
                        ModelCatalogFixtures.refNameConditionTargetInput())
                .exclude(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("exclude");
    }

    @Test
    void constructor_shouldRefuseNull_whenIncludeIsNull() {
        final GitHubRefNameConditionTargetInputBuilder builder = GitHubRefNameConditionTargetInputBuilder.builder(
                        ModelCatalogFixtures.refNameConditionTargetInput())
                .include(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("include");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRefNameConditionTargetInput input = GitHubRefNameConditionTargetInputBuilder.builder()
                .exclude(List.of("x"))
                .include(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("exclude", List.of("x")), entry("include", List.of("x")));
    }
}
