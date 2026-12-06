package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubRepositoryRuleInputBuilder builder = GitHubRepositoryRuleInputBuilder.builder(
                        ModelCatalogFixtures.repositoryRuleInput())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRepositoryRuleInput input = GitHubRepositoryRuleInputBuilder.builder()
                .type(GitHubRepositoryRuleType.AUTHORIZATION)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("type", "AUTHORIZATION"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRepositoryRuleInput input = GitHubRepositoryRuleInputBuilder.builder()
                .id("x")
                .parameters(GitHubRuleParametersInputBuilder.builder().build())
                .type(GitHubRepositoryRuleType.AUTHORIZATION)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"), entry("parameters", Map.ofEntries()), entry("type", "AUTHORIZATION"));
    }
}
