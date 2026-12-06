package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateUserListInputTest {

    @Test
    void constructor_shouldRefuseNull_whenListIdIsNull() {
        final GitHubUpdateUserListInputBuilder builder = GitHubUpdateUserListInputBuilder.builder(
                        ModelCatalogFixtures.updateUserListInput())
                .listId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("listId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateUserListInput input =
                GitHubUpdateUserListInputBuilder.builder().listId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("listId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateUserListInput input = GitHubUpdateUserListInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .isPrivate(true)
                .listId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("isPrivate", true),
                        entry("listId", "x"),
                        entry("name", "x"));
    }
}
