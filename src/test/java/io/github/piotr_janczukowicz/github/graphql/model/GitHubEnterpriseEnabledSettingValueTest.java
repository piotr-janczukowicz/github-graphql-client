package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseEnabledSettingValueTest extends AbstractOpenStringEnumTest<GitHubEnterpriseEnabledSettingValue> {

    GitHubEnterpriseEnabledSettingValueTest() {
        super(
                GitHubEnterpriseEnabledSettingValue.class,
                GitHubEnterpriseEnabledSettingValue::of,
                GitHubEnterpriseEnabledSettingValue::value,
                "unknown-value",
                GitHubEnterpriseEnabledSettingValue.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubEnterpriseEnabledSettingValue.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
