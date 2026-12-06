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
class GitHubRemoveLabelsFromLabelableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenLabelIdsIsNull() {
        final GitHubRemoveLabelsFromLabelableInputBuilder builder = GitHubRemoveLabelsFromLabelableInputBuilder.builder(
                        ModelCatalogFixtures.removeLabelsFromLabelableInput())
                .labelIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("labelIds");
    }

    @Test
    void constructor_shouldRefuseNull_whenLabelableIdIsNull() {
        final GitHubRemoveLabelsFromLabelableInputBuilder builder = GitHubRemoveLabelsFromLabelableInputBuilder.builder(
                        ModelCatalogFixtures.removeLabelsFromLabelableInput())
                .labelableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("labelableId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRemoveLabelsFromLabelableInput input = GitHubRemoveLabelsFromLabelableInputBuilder.builder()
                .labelIds(List.of("x"))
                .labelableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("labelIds", List.of("x")), entry("labelableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRemoveLabelsFromLabelableInput input = GitHubRemoveLabelsFromLabelableInputBuilder.builder()
                .clientMutationId("x")
                .labelIds(List.of("x"))
                .labelableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("labelIds", List.of("x")), entry("labelableId", "x"));
    }
}
