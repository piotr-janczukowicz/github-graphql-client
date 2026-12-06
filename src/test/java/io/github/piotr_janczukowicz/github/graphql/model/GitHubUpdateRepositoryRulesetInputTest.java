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
class GitHubUpdateRepositoryRulesetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryRulesetIdIsNull() {
        final GitHubUpdateRepositoryRulesetInputBuilder builder = GitHubUpdateRepositoryRulesetInputBuilder.builder(
                        ModelCatalogFixtures.updateRepositoryRulesetInput())
                .repositoryRulesetId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryRulesetId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateRepositoryRulesetInput input = GitHubUpdateRepositoryRulesetInputBuilder.builder()
                .repositoryRulesetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryRulesetId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateRepositoryRulesetInput input = GitHubUpdateRepositoryRulesetInputBuilder.builder()
                .bypassActors(List.of(GitHubRepositoryRulesetBypassActorInputBuilder.builder()
                        .bypassMode(GitHubRepositoryRulesetBypassActorBypassMode.ALWAYS)
                        .build()))
                .clientMutationId("x")
                .conditions(GitHubRepositoryRuleConditionsInputBuilder.builder().build())
                .enforcement(GitHubRuleEnforcement.ACTIVE)
                .name("x")
                .repositoryRulesetId("x")
                .rules(List.of(GitHubRepositoryRuleInputBuilder.builder()
                        .type(GitHubRepositoryRuleType.AUTHORIZATION)
                        .build()))
                .target(GitHubRepositoryRulesetTarget.BRANCH)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("bypassActors", List.of(Map.ofEntries(entry("bypassMode", "ALWAYS")))),
                        entry("clientMutationId", "x"),
                        entry("conditions", Map.ofEntries()),
                        entry("enforcement", "ACTIVE"),
                        entry("name", "x"),
                        entry("repositoryRulesetId", "x"),
                        entry("rules", List.of(Map.ofEntries(entry("type", "AUTHORIZATION")))),
                        entry("target", "BRANCH"));
    }
}
