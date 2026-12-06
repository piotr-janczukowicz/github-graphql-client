package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCheckSuiteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenHeadShaIsNull() {
        final GitHubCreateCheckSuiteInputBuilder builder = GitHubCreateCheckSuiteInputBuilder.builder(
                        ModelCatalogFixtures.createCheckSuiteInput())
                .headSha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headSha");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubCreateCheckSuiteInputBuilder builder = GitHubCreateCheckSuiteInputBuilder.builder(
                        ModelCatalogFixtures.createCheckSuiteInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateCheckSuiteInput input = GitHubCreateCheckSuiteInputBuilder.builder()
                .headSha("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("headSha", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateCheckSuiteInput input = GitHubCreateCheckSuiteInputBuilder.builder()
                .clientMutationId("x")
                .headSha("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("headSha", "x"), entry("repositoryId", "x"));
    }
}
