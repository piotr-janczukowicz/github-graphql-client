package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class SetIssueFieldValuePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueFieldsIsNull() {
        final SetIssueFieldValuePayloadBuilder builder = SetIssueFieldValuePayloadBuilder.builder(
                        ModelCatalogFixtures.setIssueFieldValuePayload())
                .issueFields(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueFields");
    }

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final SetIssueFieldValuePayloadBuilder builder = SetIssueFieldValuePayloadBuilder.builder(
                        ModelCatalogFixtures.setIssueFieldValuePayload())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final SetIssueFieldValuePayload input = SetIssueFieldValuePayloadBuilder.builder()
                .issueFields(List.of(IssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build()))
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("issueFields", List.of(Map.ofEntries(entry("fieldId", "x")))), entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final SetIssueFieldValuePayload input = SetIssueFieldValuePayloadBuilder.builder()
                .clientMutationId("x")
                .issueFields(List.of(IssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build()))
                .issueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("issueFields", List.of(Map.ofEntries(entry("fieldId", "x")))),
                        entry("issueId", "x"));
    }
}
