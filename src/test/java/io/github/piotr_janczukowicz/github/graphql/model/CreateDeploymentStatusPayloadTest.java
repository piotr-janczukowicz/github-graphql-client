package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class CreateDeploymentStatusPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenDeploymentIdIsNull() {
        final CreateDeploymentStatusPayloadBuilder builder = CreateDeploymentStatusPayloadBuilder.builder(
                        ModelCatalogFixtures.createDeploymentStatusPayload())
                .deploymentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("deploymentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final CreateDeploymentStatusPayloadBuilder builder = CreateDeploymentStatusPayloadBuilder.builder(
                        ModelCatalogFixtures.createDeploymentStatusPayload())
                .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateDeploymentStatusPayload input = CreateDeploymentStatusPayloadBuilder.builder()
                .deploymentId("x")
                .state(DeploymentStatusState.ERROR)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("deploymentId", "x"), entry("state", "ERROR"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateDeploymentStatusPayload input = CreateDeploymentStatusPayloadBuilder.builder()
                .autoInactive(true)
                .clientMutationId("x")
                .deploymentId("x")
                .description("x")
                .environment("x")
                .environmentUrl("x")
                .logUrl("x")
                .state(DeploymentStatusState.ERROR)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("autoInactive", true),
                        entry("clientMutationId", "x"),
                        entry("deploymentId", "x"),
                        entry("description", "x"),
                        entry("environment", "x"),
                        entry("environmentUrl", "x"),
                        entry("logUrl", "x"),
                        entry("state", "ERROR"));
    }
}
