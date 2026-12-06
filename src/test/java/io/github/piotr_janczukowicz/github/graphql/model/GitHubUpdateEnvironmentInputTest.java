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
class GitHubUpdateEnvironmentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentIdIsNull() {
        final GitHubUpdateEnvironmentInputBuilder builder = GitHubUpdateEnvironmentInputBuilder.builder(
                        ModelCatalogFixtures.updateEnvironmentInput())
                .environmentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnvironmentInput input =
                GitHubUpdateEnvironmentInputBuilder.builder().environmentId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("environmentId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnvironmentInput input = GitHubUpdateEnvironmentInputBuilder.builder()
                .clientMutationId("x")
                .environmentId("x")
                .preventSelfReview(true)
                .reviewers(List.of("x"))
                .waitTimer(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("environmentId", "x"),
                        entry("preventSelfReview", true),
                        entry("reviewers", List.of("x")),
                        entry("waitTimer", 1));
    }
}
