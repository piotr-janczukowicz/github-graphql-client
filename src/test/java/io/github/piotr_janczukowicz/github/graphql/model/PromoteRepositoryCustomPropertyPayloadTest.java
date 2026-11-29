package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class PromoteRepositoryCustomPropertyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryCustomPropertyIdIsNull() {
        final PromoteRepositoryCustomPropertyPayloadBuilder builder =
                PromoteRepositoryCustomPropertyPayloadBuilder.builder(
                                ModelCatalogFixtures.promoteRepositoryCustomPropertyPayload())
                        .repositoryCustomPropertyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryCustomPropertyId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final PromoteRepositoryCustomPropertyPayload input = PromoteRepositoryCustomPropertyPayloadBuilder.builder()
                .repositoryCustomPropertyId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryCustomPropertyId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final PromoteRepositoryCustomPropertyPayload input = PromoteRepositoryCustomPropertyPayloadBuilder.builder()
                .clientMutationId("x")
                .repositoryCustomPropertyId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("repositoryCustomPropertyId", "x"));
    }
}
