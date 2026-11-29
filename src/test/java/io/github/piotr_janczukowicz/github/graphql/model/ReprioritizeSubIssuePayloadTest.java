package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class ReprioritizeSubIssuePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final ReprioritizeSubIssuePayloadBuilder builder = ReprioritizeSubIssuePayloadBuilder.builder(
                        ModelCatalogFixtures.reprioritizeSubIssuePayload())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSubIssueIdIsNull() {
        final ReprioritizeSubIssuePayloadBuilder builder = ReprioritizeSubIssuePayloadBuilder.builder(
                        ModelCatalogFixtures.reprioritizeSubIssuePayload())
                .subIssueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subIssueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final ReprioritizeSubIssuePayload input = ReprioritizeSubIssuePayloadBuilder.builder()
                .issueId("x")
                .subIssueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"), entry("subIssueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final ReprioritizeSubIssuePayload input = ReprioritizeSubIssuePayloadBuilder.builder()
                .afterId("x")
                .beforeId("x")
                .clientMutationId("x")
                .issueId("x")
                .subIssueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("afterId", "x"),
                        entry("beforeId", "x"),
                        entry("clientMutationId", "x"),
                        entry("issueId", "x"),
                        entry("subIssueId", "x"));
    }
}
