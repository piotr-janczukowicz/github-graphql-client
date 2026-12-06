package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteBranchProtectionRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchProtectionRuleIdIsNull() {
        final GitHubDeleteBranchProtectionRuleInputBuilder builder =
                GitHubDeleteBranchProtectionRuleInputBuilder.builder(
                                ModelCatalogFixtures.deleteBranchProtectionRuleInput())
                        .branchProtectionRuleId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branchProtectionRuleId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeleteBranchProtectionRuleInput input = GitHubDeleteBranchProtectionRuleInputBuilder.builder()
                .branchProtectionRuleId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("branchProtectionRuleId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeleteBranchProtectionRuleInput input = GitHubDeleteBranchProtectionRuleInputBuilder.builder()
                .branchProtectionRuleId("x")
                .clientMutationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("branchProtectionRuleId", "x"), entry("clientMutationId", "x"));
    }
}
