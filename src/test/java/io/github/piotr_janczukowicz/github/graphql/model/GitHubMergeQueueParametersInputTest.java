package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubMergeQueueParametersInputTest {

    private static GitHubMergeQueueParametersInputBuilder valid() {
        return GitHubMergeQueueParametersInputBuilder.builder(ModelCatalogFixtures.mergeQueueParametersInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("checkResponseTimeoutMinutes", valid().checkResponseTimeoutMinutes(null)),
                Arguments.of("groupingStrategy", valid().groupingStrategy(null)),
                Arguments.of("maxEntriesToBuild", valid().maxEntriesToBuild(null)),
                Arguments.of("maxEntriesToMerge", valid().maxEntriesToMerge(null)),
                Arguments.of("mergeMethod", valid().mergeMethod(null)),
                Arguments.of("minEntriesToMerge", valid().minEntriesToMerge(null)),
                Arguments.of("minEntriesToMergeWaitMinutes", valid().minEntriesToMergeWaitMinutes(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubMergeQueueParametersInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubMergeQueueParametersInput input = GitHubMergeQueueParametersInputBuilder.builder()
                .checkResponseTimeoutMinutes(1)
                .groupingStrategy(GitHubMergeQueueGroupingStrategy.ALLGREEN)
                .maxEntriesToBuild(1)
                .maxEntriesToMerge(1)
                .mergeMethod(GitHubMergeQueueMergeMethod.MERGE)
                .minEntriesToMerge(1)
                .minEntriesToMergeWaitMinutes(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("checkResponseTimeoutMinutes", 1),
                        entry("groupingStrategy", "ALLGREEN"),
                        entry("maxEntriesToBuild", 1),
                        entry("maxEntriesToMerge", 1),
                        entry("mergeMethod", "MERGE"),
                        entry("minEntriesToMerge", 1),
                        entry("minEntriesToMergeWaitMinutes", 1));
    }
}
