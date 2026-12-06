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
class GitHubRemoveAssigneesFromAssignableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAssignableIdIsNull() {
        final GitHubRemoveAssigneesFromAssignableInputBuilder builder =
                GitHubRemoveAssigneesFromAssignableInputBuilder.builder(
                                ModelCatalogFixtures.removeAssigneesFromAssignableInput())
                        .assignableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assignableId");
    }

    @Test
    void constructor_shouldRefuseNull_whenAssigneeIdsIsNull() {
        final GitHubRemoveAssigneesFromAssignableInputBuilder builder =
                GitHubRemoveAssigneesFromAssignableInputBuilder.builder(
                                ModelCatalogFixtures.removeAssigneesFromAssignableInput())
                        .assigneeIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assigneeIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRemoveAssigneesFromAssignableInput input = GitHubRemoveAssigneesFromAssignableInputBuilder.builder()
                .assignableId("x")
                .assigneeIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("assignableId", "x"), entry("assigneeIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRemoveAssigneesFromAssignableInput input = GitHubRemoveAssigneesFromAssignableInputBuilder.builder()
                .assignableId("x")
                .assigneeIds(List.of("x"))
                .clientMutationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assignableId", "x"), entry("assigneeIds", List.of("x")), entry("clientMutationId", "x"));
    }
}
