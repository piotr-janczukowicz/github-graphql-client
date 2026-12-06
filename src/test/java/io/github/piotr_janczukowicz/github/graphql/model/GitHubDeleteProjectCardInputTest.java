package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteProjectCardInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCardIdIsNull() {
        final GitHubDeleteProjectCardInputBuilder builder = GitHubDeleteProjectCardInputBuilder.builder(
                        ModelCatalogFixtures.deleteProjectCardInput())
                .cardId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cardId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeleteProjectCardInput input =
                GitHubDeleteProjectCardInputBuilder.builder().cardId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("cardId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeleteProjectCardInput input = GitHubDeleteProjectCardInputBuilder.builder()
                .cardId("x")
                .clientMutationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("cardId", "x"), entry("clientMutationId", "x"));
    }
}
