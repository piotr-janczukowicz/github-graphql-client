package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class SponsorAndLifetimeValueOrderTest {

    @Test
    void constructor_shouldRefuseNull_whenDirectionIsNull() {
        final SponsorAndLifetimeValueOrderBuilder builder = SponsorAndLifetimeValueOrderBuilder.builder(
                        ModelCatalogFixtures.sponsorAndLifetimeValueOrder())
                .direction(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("direction");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldIsNull() {
        final SponsorAndLifetimeValueOrderBuilder builder = SponsorAndLifetimeValueOrderBuilder.builder(
                        ModelCatalogFixtures.sponsorAndLifetimeValueOrder())
                .field(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("field");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final SponsorAndLifetimeValueOrder input = SponsorAndLifetimeValueOrderBuilder.builder()
                .direction(OrderDirection.ASC)
                .field(SponsorAndLifetimeValueOrderField.LIFETIME_VALUE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("direction", "ASC"), entry("field", "LIFETIME_VALUE"));
    }
}
