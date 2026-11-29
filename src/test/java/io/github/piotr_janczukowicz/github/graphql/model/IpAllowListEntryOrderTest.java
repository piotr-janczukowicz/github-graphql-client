package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class IpAllowListEntryOrderTest {

    @Test
    void constructor_shouldRefuseNull_whenDirectionIsNull() {
        final IpAllowListEntryOrderBuilder builder = IpAllowListEntryOrderBuilder.builder(
                        ModelCatalogFixtures.ipAllowListEntryOrder())
                .direction(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("direction");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldIsNull() {
        final IpAllowListEntryOrderBuilder builder = IpAllowListEntryOrderBuilder.builder(
                        ModelCatalogFixtures.ipAllowListEntryOrder())
                .field(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("field");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final IpAllowListEntryOrder input = IpAllowListEntryOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(IpAllowListEntryOrderField.ALLOW_LIST_VALUE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("direction", "ASC"), entry("field", "ALLOW_LIST_VALUE"));
    }
}
