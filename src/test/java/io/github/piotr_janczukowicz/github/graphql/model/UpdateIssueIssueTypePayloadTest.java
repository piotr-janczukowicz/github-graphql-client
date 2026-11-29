package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateIssueIssueTypePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final UpdateIssueIssueTypePayloadBuilder builder = UpdateIssueIssueTypePayloadBuilder.builder(
                        ModelCatalogFixtures.updateIssueIssueTypePayload())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateIssueIssueTypePayload input =
                UpdateIssueIssueTypePayloadBuilder.builder().issueId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateIssueIssueTypePayload input = UpdateIssueIssueTypePayloadBuilder.builder()
                .clientMutationId("x")
                .issueId("x")
                .issueTypeId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("issueId", "x"), entry("issueTypeId", "x"));
    }
}
