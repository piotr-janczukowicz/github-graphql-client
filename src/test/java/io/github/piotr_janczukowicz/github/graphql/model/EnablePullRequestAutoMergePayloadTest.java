package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class EnablePullRequestAutoMergePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final EnablePullRequestAutoMergePayloadBuilder builder = EnablePullRequestAutoMergePayloadBuilder.builder(
                        ModelCatalogFixtures.enablePullRequestAutoMergePayload())
                .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final EnablePullRequestAutoMergePayload input = EnablePullRequestAutoMergePayloadBuilder.builder()
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final EnablePullRequestAutoMergePayload input = EnablePullRequestAutoMergePayloadBuilder.builder()
                .authorEmail("x")
                .clientMutationId("x")
                .commitBody("x")
                .commitHeadline("x")
                .expectedHeadOid("x")
                .includeStack(true)
                .mergeMethod(PullRequestMergeMethod.MERGE)
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("authorEmail", "x"),
                        entry("clientMutationId", "x"),
                        entry("commitBody", "x"),
                        entry("commitHeadline", "x"),
                        entry("expectedHeadOid", "x"),
                        entry("includeStack", true),
                        entry("mergeMethod", "MERGE"),
                        entry("pullRequestId", "x"));
    }
}
