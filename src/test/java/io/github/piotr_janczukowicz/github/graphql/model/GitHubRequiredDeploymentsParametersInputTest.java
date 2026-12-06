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
class GitHubRequiredDeploymentsParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRequiredDeploymentEnvironmentsIsNull() {
        final GitHubRequiredDeploymentsParametersInputBuilder builder =
                GitHubRequiredDeploymentsParametersInputBuilder.builder(
                                ModelCatalogFixtures.requiredDeploymentsParametersInput())
                        .requiredDeploymentEnvironments(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("requiredDeploymentEnvironments");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRequiredDeploymentsParametersInput input = GitHubRequiredDeploymentsParametersInputBuilder.builder()
                .requiredDeploymentEnvironments(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("requiredDeploymentEnvironments", List.of("x")));
    }
}
