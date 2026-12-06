package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLabelUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenLabelIdIsNull() {
        final GitHubLabelUpdateInputBuilder builder = GitHubLabelUpdateInputBuilder.builder(
                        ModelCatalogFixtures.labelUpdateInput())
                .labelId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("labelId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubLabelUpdateInput input =
                GitHubLabelUpdateInputBuilder.builder().labelId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("labelId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubLabelUpdateInput input = GitHubLabelUpdateInputBuilder.builder()
                .confidence(GitHubIssueEventConfidenceLevel.HIGH)
                .labelId("x")
                .rationale("x")
                .suggest(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("confidence", "HIGH"),
                        entry("labelId", "x"),
                        entry("rationale", "x"),
                        entry("suggest", true));
    }
}
