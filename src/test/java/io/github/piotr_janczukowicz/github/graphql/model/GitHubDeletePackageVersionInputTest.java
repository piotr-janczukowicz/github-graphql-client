package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeletePackageVersionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPackageVersionIdIsNull() {
        final GitHubDeletePackageVersionInputBuilder builder = GitHubDeletePackageVersionInputBuilder.builder(
                        ModelCatalogFixtures.deletePackageVersionInput())
                .packageVersionId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packageVersionId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDeletePackageVersionInput input = GitHubDeletePackageVersionInputBuilder.builder()
                .packageVersionId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("packageVersionId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDeletePackageVersionInput input = GitHubDeletePackageVersionInputBuilder.builder()
                .clientMutationId("x")
                .packageVersionId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("packageVersionId", "x"));
    }
}
