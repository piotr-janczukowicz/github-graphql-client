package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class RerequestCheckSuitePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCheckSuiteIdIsNull() {
        final RerequestCheckSuitePayloadBuilder builder = RerequestCheckSuitePayloadBuilder.builder(
                        ModelCatalogFixtures.rerequestCheckSuitePayload())
                .checkSuiteId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("checkSuiteId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final RerequestCheckSuitePayloadBuilder builder = RerequestCheckSuitePayloadBuilder.builder(
                        ModelCatalogFixtures.rerequestCheckSuitePayload())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final RerequestCheckSuitePayload input = RerequestCheckSuitePayloadBuilder.builder()
                .checkSuiteId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("checkSuiteId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final RerequestCheckSuitePayload input = RerequestCheckSuitePayloadBuilder.builder()
                .checkSuiteId("x")
                .clientMutationId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("checkSuiteId", "x"), entry("clientMutationId", "x"), entry("repositoryId", "x"));
    }
}
