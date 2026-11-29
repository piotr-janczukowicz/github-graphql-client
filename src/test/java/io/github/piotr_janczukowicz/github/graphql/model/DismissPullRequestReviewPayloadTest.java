package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class DismissPullRequestReviewPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final DismissPullRequestReviewPayloadBuilder builder = DismissPullRequestReviewPayloadBuilder.builder(
                        ModelCatalogFixtures.dismissPullRequestReviewPayload())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenPullRequestReviewIdIsNull() {
        final DismissPullRequestReviewPayloadBuilder builder = DismissPullRequestReviewPayloadBuilder.builder(
                        ModelCatalogFixtures.dismissPullRequestReviewPayload())
                .pullRequestReviewId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestReviewId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final DismissPullRequestReviewPayload input = DismissPullRequestReviewPayloadBuilder.builder()
                .message("x")
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("message", "x"), entry("pullRequestReviewId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final DismissPullRequestReviewPayload input = DismissPullRequestReviewPayloadBuilder.builder()
                .clientMutationId("x")
                .message("x")
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("message", "x"), entry("pullRequestReviewId", "x"));
    }
}
