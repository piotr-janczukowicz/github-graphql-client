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
class GitHubUpdateRepositoryCustomPropertyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryCustomPropertyIdIsNull() {
        final GitHubUpdateRepositoryCustomPropertyInputBuilder builder =
                GitHubUpdateRepositoryCustomPropertyInputBuilder.builder(
                                ModelCatalogFixtures.updateRepositoryCustomPropertyInput())
                        .repositoryCustomPropertyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryCustomPropertyId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateRepositoryCustomPropertyInput input =
                GitHubUpdateRepositoryCustomPropertyInputBuilder.builder()
                        .repositoryCustomPropertyId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryCustomPropertyId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateRepositoryCustomPropertyInput input =
                GitHubUpdateRepositoryCustomPropertyInputBuilder.builder()
                        .allowedValues(List.of("x"))
                        .clientMutationId("x")
                        .defaultValue("x")
                        .description("x")
                        .regex("x")
                        .repositoryCustomPropertyId("x")
                        .requireExplicitValues(true)
                        .required(true)
                        .valuesEditableBy(GitHubRepositoryCustomPropertyValuesEditableBy.ORG_ACTORS)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowedValues", List.of("x")),
                        entry("clientMutationId", "x"),
                        entry("defaultValue", "x"),
                        entry("description", "x"),
                        entry("regex", "x"),
                        entry("repositoryCustomPropertyId", "x"),
                        entry("requireExplicitValues", true),
                        entry("required", true),
                        entry("valuesEditableBy", "ORG_ACTORS"));
    }
}
