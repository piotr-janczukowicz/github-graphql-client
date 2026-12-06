package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCommitMessageTest {

    @Test
    void constructor_shouldRefuseNull_whenHeadlineIsNull() {
        final GitHubCommitMessageBuilder builder = GitHubCommitMessageBuilder.builder(
                        ModelCatalogFixtures.commitMessage())
                .headline(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headline");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCommitMessage input =
                GitHubCommitMessageBuilder.builder().headline("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("headline", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCommitMessage input =
                GitHubCommitMessageBuilder.builder().body("x").headline("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("body", "x"), entry("headline", "x"));
    }
}
