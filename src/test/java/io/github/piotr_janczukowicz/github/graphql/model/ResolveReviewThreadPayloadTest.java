package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class ResolveReviewThreadPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenThreadIdIsNull() {
        final ResolveReviewThreadPayloadBuilder builder = ResolveReviewThreadPayloadBuilder.builder(
                        ModelCatalogFixtures.resolveReviewThreadPayload())
                .threadId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("threadId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final ResolveReviewThreadPayload input =
                ResolveReviewThreadPayloadBuilder.builder().threadId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("threadId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final ResolveReviewThreadPayload input = ResolveReviewThreadPayloadBuilder.builder()
                .clientMutationId("x")
                .resolutionReason(PullRequestReviewThreadResolutionReason.ADDRESSED)
                .threadId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("resolutionReason", "ADDRESSED"), entry("threadId", "x"));
    }
}
