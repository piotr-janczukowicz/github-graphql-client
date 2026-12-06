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
class GitHubUpdateIssueFieldInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubUpdateIssueFieldInputBuilder builder = GitHubUpdateIssueFieldInputBuilder.builder(
                        ModelCatalogFixtures.updateIssueFieldInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateIssueFieldInput input =
                GitHubUpdateIssueFieldInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateIssueFieldInput input = GitHubUpdateIssueFieldInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .id("x")
                .name("x")
                .options(List.of(GitHubIssueFieldSingleSelectOptionInputBuilder.builder()
                        .color(GitHubIssueFieldSingleSelectOptionColor.BLUE)
                        .name("x")
                        .priority(1)
                        .build()))
                .visibility(GitHubIssueFieldVisibility.ALL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry(
                                "options",
                                List.of(Map.ofEntries(
                                        entry("color", "BLUE"), entry("name", "x"), entry("priority", 1)))),
                        entry("visibility", "ALL"));
    }
}
