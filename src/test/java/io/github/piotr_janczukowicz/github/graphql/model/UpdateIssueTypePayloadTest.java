package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateIssueTypePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueTypeIdIsNull() {
        final UpdateIssueTypePayloadBuilder builder = UpdateIssueTypePayloadBuilder.builder(
                        ModelCatalogFixtures.updateIssueTypePayload())
                .issueTypeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueTypeId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateIssueTypePayload input =
                UpdateIssueTypePayloadBuilder.builder().issueTypeId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueTypeId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateIssueTypePayload input = UpdateIssueTypePayloadBuilder.builder()
                .clientMutationId("x")
                .color(IssueTypeColor.BLUE)
                .description("x")
                .isEnabled(true)
                .issueTypeId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("color", "BLUE"),
                        entry("description", "x"),
                        entry("isEnabled", true),
                        entry("issueTypeId", "x"),
                        entry("name", "x"));
    }
}
