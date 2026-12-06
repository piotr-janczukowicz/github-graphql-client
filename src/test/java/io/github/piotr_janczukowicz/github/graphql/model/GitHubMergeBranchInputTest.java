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
class GitHubMergeBranchInputTest {

    private static GitHubMergeBranchInputBuilder valid() {
        return GitHubMergeBranchInputBuilder.builder(ModelCatalogFixtures.mergeBranchInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("base", valid().base(null)),
                Arguments.of("head", valid().head(null)),
                Arguments.of("repositoryId", valid().repositoryId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubMergeBranchInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubMergeBranchInput input = GitHubMergeBranchInputBuilder.builder()
                .base("x")
                .head("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("base", "x"), entry("head", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubMergeBranchInput input = GitHubMergeBranchInputBuilder.builder()
                .authorEmail("x")
                .base("x")
                .clientMutationId("x")
                .commitMessage("x")
                .head("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("authorEmail", "x"),
                        entry("base", "x"),
                        entry("clientMutationId", "x"),
                        entry("commitMessage", "x"),
                        entry("head", "x"),
                        entry("repositoryId", "x"));
    }
}
