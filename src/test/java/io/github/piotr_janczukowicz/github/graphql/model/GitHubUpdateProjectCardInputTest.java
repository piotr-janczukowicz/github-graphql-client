package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateProjectCardInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectCardIdIsNull() {
        final GitHubUpdateProjectCardInputBuilder builder = GitHubUpdateProjectCardInputBuilder.builder(
                        ModelCatalogFixtures.updateProjectCardInput())
                .projectCardId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectCardId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateProjectCardInput input =
                GitHubUpdateProjectCardInputBuilder.builder().projectCardId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectCardId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateProjectCardInput input = GitHubUpdateProjectCardInputBuilder.builder()
                .clientMutationId("x")
                .isArchived(true)
                .note("x")
                .projectCardId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("isArchived", true),
                        entry("note", "x"),
                        entry("projectCardId", "x"));
    }
}
