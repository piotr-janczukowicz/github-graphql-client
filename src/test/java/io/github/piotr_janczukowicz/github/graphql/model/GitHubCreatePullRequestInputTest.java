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
class GitHubCreatePullRequestInputTest {

    private static GitHubCreatePullRequestInputBuilder valid() {
        return GitHubCreatePullRequestInputBuilder.builder(ModelCatalogFixtures.createPullRequestInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("baseRefName", valid().baseRefName(null)),
                Arguments.of("headRefName", valid().headRefName(null)),
                Arguments.of("repositoryId", valid().repositoryId(null)),
                Arguments.of("title", valid().title(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreatePullRequestInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreatePullRequestInput input = GitHubCreatePullRequestInputBuilder.builder()
                .baseRefName("x")
                .headRefName("x")
                .repositoryId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("baseRefName", "x"),
                        entry("headRefName", "x"),
                        entry("repositoryId", "x"),
                        entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreatePullRequestInput input = GitHubCreatePullRequestInputBuilder.builder()
                .baseRefName("x")
                .body("x")
                .clientMutationId("x")
                .draft(true)
                .headRefName("x")
                .headRepositoryId("x")
                .maintainerCanModify(true)
                .repositoryId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("baseRefName", "x"),
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("draft", true),
                        entry("headRefName", "x"),
                        entry("headRepositoryId", "x"),
                        entry("maintainerCanModify", true),
                        entry("repositoryId", "x"),
                        entry("title", "x"));
    }
}
