package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueStateUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final IssueStateUpdateInputBuilder builder = IssueStateUpdateInputBuilder.builder(
                        ModelCatalogFixtures.issueStateUpdateInput())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final IssueStateUpdateInput input =
                IssueStateUpdateInputBuilder.builder().value(IssueState.CLOSED).build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("value", "CLOSED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final IssueStateUpdateInput input = IssueStateUpdateInputBuilder.builder()
                .confidence(IssueEventConfidenceLevel.HIGH)
                .duplicateIssueId("x")
                .rationale("x")
                .stateReason(IssueClosedStateReason.COMPLETED)
                .suggest(true)
                .value(IssueState.CLOSED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("confidence", "HIGH"),
                        entry("duplicateIssueId", "x"),
                        entry("rationale", "x"),
                        entry("stateReason", "COMPLETED"),
                        entry("suggest", true),
                        entry("value", "CLOSED"));
    }
}
