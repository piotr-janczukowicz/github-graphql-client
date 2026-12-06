package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteIssueFieldInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFieldIdIsNull() {
        final GitHubDeleteIssueFieldInputBuilder builder = GitHubDeleteIssueFieldInputBuilder.builder(
                        ModelCatalogFixtures.deleteIssueFieldInput())
                .fieldId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fieldId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeleteIssueFieldInput input =
                GitHubDeleteIssueFieldInputBuilder.builder().fieldId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fieldId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeleteIssueFieldInput input = GitHubDeleteIssueFieldInputBuilder.builder()
                .clientMutationId("x")
                .fieldId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("fieldId", "x"));
    }
}
