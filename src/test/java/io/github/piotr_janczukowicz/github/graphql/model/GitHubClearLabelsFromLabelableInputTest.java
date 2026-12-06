package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubClearLabelsFromLabelableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenLabelableIdIsNull() {
        final GitHubClearLabelsFromLabelableInputBuilder builder = GitHubClearLabelsFromLabelableInputBuilder.builder(
                        ModelCatalogFixtures.clearLabelsFromLabelableInput())
                .labelableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("labelableId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubClearLabelsFromLabelableInput input = GitHubClearLabelsFromLabelableInputBuilder.builder()
                .labelableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("labelableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubClearLabelsFromLabelableInput input = GitHubClearLabelsFromLabelableInputBuilder.builder()
                .clientMutationId("x")
                .labelableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("labelableId", "x"));
    }
}
