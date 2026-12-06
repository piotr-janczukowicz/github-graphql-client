package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteRepositoryRulesetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryRulesetIdIsNull() {
        final GitHubDeleteRepositoryRulesetInputBuilder builder = GitHubDeleteRepositoryRulesetInputBuilder.builder(
                        ModelCatalogFixtures.deleteRepositoryRulesetInput())
                .repositoryRulesetId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryRulesetId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeleteRepositoryRulesetInput input = GitHubDeleteRepositoryRulesetInputBuilder.builder()
                .repositoryRulesetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryRulesetId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeleteRepositoryRulesetInput input = GitHubDeleteRepositoryRulesetInputBuilder.builder()
                .clientMutationId("x")
                .repositoryRulesetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("repositoryRulesetId", "x"));
    }
}
