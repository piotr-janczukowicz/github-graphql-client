package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class CheckSuiteAutoTriggerPreferenceTest {

    @Test
    void constructor_shouldRefuseNull_whenAppIdIsNull() {
        final CheckSuiteAutoTriggerPreferenceBuilder builder = CheckSuiteAutoTriggerPreferenceBuilder.builder(
                        ModelCatalogFixtures.checkSuiteAutoTriggerPreference())
                .appId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("appId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingIsNull() {
        final CheckSuiteAutoTriggerPreferenceBuilder builder = CheckSuiteAutoTriggerPreferenceBuilder.builder(
                        ModelCatalogFixtures.checkSuiteAutoTriggerPreference())
                .setting(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("setting");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CheckSuiteAutoTriggerPreference input = CheckSuiteAutoTriggerPreferenceBuilder.builder()
                .appId("x")
                .setting(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("appId", "x"), entry("setting", true));
    }
}
