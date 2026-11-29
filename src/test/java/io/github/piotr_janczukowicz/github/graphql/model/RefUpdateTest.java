package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class RefUpdateTest {

    @Test
    void constructor_shouldRefuseNull_whenAfterOidIsNull() {
        final RefUpdateBuilder builder =
                RefUpdateBuilder.builder(ModelCatalogFixtures.refUpdate()).afterOid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("afterOid");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final RefUpdateBuilder builder =
                RefUpdateBuilder.builder(ModelCatalogFixtures.refUpdate()).name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final RefUpdate input =
                RefUpdateBuilder.builder().afterOid("x").name("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("afterOid", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final RefUpdate input = RefUpdateBuilder.builder()
                .afterOid("x")
                .beforeOid("x")
                .force(true)
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("afterOid", "x"), entry("beforeOid", "x"), entry("force", true), entry("name", "x"));
    }
}
