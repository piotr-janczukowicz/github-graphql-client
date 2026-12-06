package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMoveProjectCardInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCardIdIsNull() {
        final GitHubMoveProjectCardInputBuilder builder = GitHubMoveProjectCardInputBuilder.builder(
                        ModelCatalogFixtures.moveProjectCardInput())
                .cardId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cardId");
    }

    @Test
    void constructor_shouldRefuseNull_whenColumnIdIsNull() {
        final GitHubMoveProjectCardInputBuilder builder = GitHubMoveProjectCardInputBuilder.builder(
                        ModelCatalogFixtures.moveProjectCardInput())
                .columnId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("columnId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubMoveProjectCardInput input = GitHubMoveProjectCardInputBuilder.builder()
                .cardId("x")
                .columnId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("cardId", "x"), entry("columnId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubMoveProjectCardInput input = GitHubMoveProjectCardInputBuilder.builder()
                .afterCardId(OptionalNull.of("x"))
                .cardId("x")
                .clientMutationId("x")
                .columnId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("afterCardId", "x"),
                        entry("cardId", "x"),
                        entry("clientMutationId", "x"),
                        entry("columnId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenAfterCardIdIsExplicitlyNull() {
        final GitHubMoveProjectCardInput input = GitHubMoveProjectCardInputBuilder.builder()
                .cardId("x")
                .columnId("x")
                .afterCardId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("afterCardId", null);
    }
}
