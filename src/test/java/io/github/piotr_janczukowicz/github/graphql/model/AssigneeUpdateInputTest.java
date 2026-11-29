package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class AssigneeUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenActorIdIsNull() {
        final AssigneeUpdateInputBuilder builder = AssigneeUpdateInputBuilder.builder(
                        ModelCatalogFixtures.assigneeUpdateInput())
                .actorId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("actorId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final AssigneeUpdateInput input =
                AssigneeUpdateInputBuilder.builder().actorId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("actorId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final AssigneeUpdateInput input = AssigneeUpdateInputBuilder.builder()
                .actorId("x")
                .confidence(IssueEventConfidenceLevel.HIGH)
                .rationale("x")
                .suggest(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("actorId", "x"),
                        entry("confidence", "HIGH"),
                        entry("rationale", "x"),
                        entry("suggest", true));
    }
}
