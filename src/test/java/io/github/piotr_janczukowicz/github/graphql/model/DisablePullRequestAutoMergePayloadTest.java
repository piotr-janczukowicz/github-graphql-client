package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class DisablePullRequestAutoMergePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final DisablePullRequestAutoMergePayloadBuilder builder = DisablePullRequestAutoMergePayloadBuilder.builder(
                        ModelCatalogFixtures.disablePullRequestAutoMergePayload())
                .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final DisablePullRequestAutoMergePayload input = DisablePullRequestAutoMergePayloadBuilder.builder()
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final DisablePullRequestAutoMergePayload input = DisablePullRequestAutoMergePayloadBuilder.builder()
                .clientMutationId("x")
                .includeStack(true)
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("includeStack", true), entry("pullRequestId", "x"));
    }
}
