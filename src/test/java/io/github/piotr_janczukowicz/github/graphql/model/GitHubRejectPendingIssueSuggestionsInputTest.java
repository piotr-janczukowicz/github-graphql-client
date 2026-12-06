package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubRejectPendingIssueSuggestionsInputTest {

    private static GitHubRejectPendingIssueSuggestionsInputBuilder valid() {
        return GitHubRejectPendingIssueSuggestionsInputBuilder.builder(
                ModelCatalogFixtures.rejectPendingIssueSuggestionsInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("actorId", valid().actorId(null)),
                Arguments.of("issueId", valid().issueId(null)),
                Arguments.of("suggestions", valid().suggestions(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubRejectPendingIssueSuggestionsInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRejectPendingIssueSuggestionsInput input = GitHubRejectPendingIssueSuggestionsInputBuilder.builder()
                .actorId("x")
                .issueId("x")
                .suggestions(List.of(GitHubPendingIssueSuggestionRefBuilder.builder()
                        .kind(GitHubPendingIssueSuggestionKind.ASSIGNEE)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("actorId", "x"),
                        entry("issueId", "x"),
                        entry("suggestions", List.of(Map.ofEntries(entry("kind", "ASSIGNEE")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRejectPendingIssueSuggestionsInput input = GitHubRejectPendingIssueSuggestionsInputBuilder.builder()
                .actorId("x")
                .clientMutationId("x")
                .issueId("x")
                .suggestions(List.of(GitHubPendingIssueSuggestionRefBuilder.builder()
                        .kind(GitHubPendingIssueSuggestionKind.ASSIGNEE)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("actorId", "x"),
                        entry("clientMutationId", "x"),
                        entry("issueId", "x"),
                        entry("suggestions", List.of(Map.ofEntries(entry("kind", "ASSIGNEE")))));
    }
}
