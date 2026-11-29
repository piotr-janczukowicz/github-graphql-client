package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateRefPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenOidIsNull() {
        final UpdateRefPayloadBuilder builder = UpdateRefPayloadBuilder.builder(ModelCatalogFixtures.updateRefPayload())
                .oid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("oid");
    }

    @Test
    void constructor_shouldRefuseNull_whenRefIdIsNull() {
        final UpdateRefPayloadBuilder builder = UpdateRefPayloadBuilder.builder(ModelCatalogFixtures.updateRefPayload())
                .refId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("refId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateRefPayload input =
                UpdateRefPayloadBuilder.builder().oid("x").refId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("oid", "x"), entry("refId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateRefPayload input = UpdateRefPayloadBuilder.builder()
                .clientMutationId("x")
                .force(true)
                .oid("x")
                .refId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("force", true), entry("oid", "x"), entry("refId", "x"));
    }
}
