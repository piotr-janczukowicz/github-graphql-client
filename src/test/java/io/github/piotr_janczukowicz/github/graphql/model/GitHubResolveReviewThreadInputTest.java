package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubResolveReviewThreadInputTest {

    @Test
    void constructor_shouldRefuseNull_whenThreadIdIsNull() {
        final GitHubResolveReviewThreadInputBuilder builder = GitHubResolveReviewThreadInputBuilder.builder(
                        ModelCatalogFixtures.resolveReviewThreadInput())
                .threadId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("threadId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubResolveReviewThreadInput input =
                GitHubResolveReviewThreadInputBuilder.builder().threadId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("threadId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubResolveReviewThreadInput input = GitHubResolveReviewThreadInputBuilder.builder()
                .clientMutationId("x")
                .resolutionReason(GitHubPullRequestReviewThreadResolutionReason.ADDRESSED)
                .threadId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("resolutionReason", "ADDRESSED"), entry("threadId", "x"));
    }
}
