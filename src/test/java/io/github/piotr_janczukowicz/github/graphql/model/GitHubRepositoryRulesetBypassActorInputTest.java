package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetBypassActorInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBypassModeIsNull() {
        final GitHubRepositoryRulesetBypassActorInputBuilder builder =
                GitHubRepositoryRulesetBypassActorInputBuilder.builder(
                                ModelCatalogFixtures.repositoryRulesetBypassActorInput())
                        .bypassMode(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("bypassMode");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRepositoryRulesetBypassActorInput input = GitHubRepositoryRulesetBypassActorInputBuilder.builder()
                .bypassMode(GitHubRepositoryRulesetBypassActorBypassMode.ALWAYS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("bypassMode", "ALWAYS"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRepositoryRulesetBypassActorInput input = GitHubRepositoryRulesetBypassActorInputBuilder.builder()
                .actorId("x")
                .bypassMode(GitHubRepositoryRulesetBypassActorBypassMode.ALWAYS)
                .deployKey(true)
                .enterpriseOwner(true)
                .enterpriseRole(true)
                .enterpriseRoleDatabaseId(BigInteger.ONE)
                .organizationAdmin(true)
                .repositoryRoleDatabaseId(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("actorId", "x"),
                        entry("bypassMode", "ALWAYS"),
                        entry("deployKey", true),
                        entry("enterpriseOwner", true),
                        entry("enterpriseRole", true),
                        entry("enterpriseRoleDatabaseId", "1"),
                        entry("organizationAdmin", true),
                        entry("repositoryRoleDatabaseId", 1));
    }
}
