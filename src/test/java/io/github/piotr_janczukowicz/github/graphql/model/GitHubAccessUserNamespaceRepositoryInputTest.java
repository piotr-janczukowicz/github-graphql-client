package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAccessUserNamespaceRepositoryInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubAccessUserNamespaceRepositoryInputBuilder builder =
                GitHubAccessUserNamespaceRepositoryInputBuilder.builder(
                                ModelCatalogFixtures.accessUserNamespaceRepositoryInput())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubAccessUserNamespaceRepositoryInputBuilder builder =
                GitHubAccessUserNamespaceRepositoryInputBuilder.builder(
                                ModelCatalogFixtures.accessUserNamespaceRepositoryInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAccessUserNamespaceRepositoryInput input = GitHubAccessUserNamespaceRepositoryInputBuilder.builder()
                .enterpriseId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAccessUserNamespaceRepositoryInput input = GitHubAccessUserNamespaceRepositoryInputBuilder.builder()
                .clientMutationId("x")
                .enterpriseId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("enterpriseId", "x"), entry("repositoryId", "x"));
    }
}
