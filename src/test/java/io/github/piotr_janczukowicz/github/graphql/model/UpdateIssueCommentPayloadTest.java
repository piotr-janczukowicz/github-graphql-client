package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateIssueCommentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final UpdateIssueCommentPayloadBuilder builder = UpdateIssueCommentPayloadBuilder.builder(
                        ModelCatalogFixtures.updateIssueCommentPayload())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final UpdateIssueCommentPayloadBuilder builder = UpdateIssueCommentPayloadBuilder.builder(
                        ModelCatalogFixtures.updateIssueCommentPayload())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateIssueCommentPayload input =
                UpdateIssueCommentPayloadBuilder.builder().body("x").id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("body", "x"), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateIssueCommentPayload input = UpdateIssueCommentPayloadBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("body", "x"), entry("clientMutationId", "x"), entry("id", "x"));
    }
}
