package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseProfileInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubUpdateEnterpriseProfileInputBuilder builder = GitHubUpdateEnterpriseProfileInputBuilder.builder(
                        ModelCatalogFixtures.updateEnterpriseProfileInput())
                .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnterpriseProfileInput input = GitHubUpdateEnterpriseProfileInputBuilder.builder()
                .enterpriseId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnterpriseProfileInput input = GitHubUpdateEnterpriseProfileInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .enterpriseId("x")
                .location("x")
                .name("x")
                .securityContactEmail("x")
                .websiteUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("enterpriseId", "x"),
                        entry("location", "x"),
                        entry("name", "x"),
                        entry("securityContactEmail", "x"),
                        entry("websiteUrl", "x"));
    }
}
