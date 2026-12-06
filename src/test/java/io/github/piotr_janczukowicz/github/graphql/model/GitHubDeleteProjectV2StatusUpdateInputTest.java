package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteProjectV2StatusUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusUpdateIdIsNull() {
        final GitHubDeleteProjectV2StatusUpdateInputBuilder builder =
                GitHubDeleteProjectV2StatusUpdateInputBuilder.builder(
                                ModelCatalogFixtures.deleteProjectV2StatusUpdateInput())
                        .statusUpdateId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("statusUpdateId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeleteProjectV2StatusUpdateInput input = GitHubDeleteProjectV2StatusUpdateInputBuilder.builder()
                .statusUpdateId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("statusUpdateId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeleteProjectV2StatusUpdateInput input = GitHubDeleteProjectV2StatusUpdateInputBuilder.builder()
                .clientMutationId("x")
                .statusUpdateId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("statusUpdateId", "x"));
    }
}
