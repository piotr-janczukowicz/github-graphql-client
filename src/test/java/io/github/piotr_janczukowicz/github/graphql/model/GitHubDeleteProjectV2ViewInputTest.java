package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteProjectV2ViewInputTest {

    @Test
    void constructor_shouldRefuseNull_whenViewIdIsNull() {
        final GitHubDeleteProjectV2ViewInputBuilder builder = GitHubDeleteProjectV2ViewInputBuilder.builder(
                        ModelCatalogFixtures.deleteProjectV2ViewInput())
                .viewId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("viewId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeleteProjectV2ViewInput input =
                GitHubDeleteProjectV2ViewInputBuilder.builder().viewId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("viewId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeleteProjectV2ViewInput input = GitHubDeleteProjectV2ViewInputBuilder.builder()
                .clientMutationId("x")
                .viewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("viewId", "x"));
    }
}
