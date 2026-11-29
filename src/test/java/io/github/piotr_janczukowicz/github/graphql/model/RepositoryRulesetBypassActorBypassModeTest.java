package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryRulesetBypassActorBypassModeTest
        extends AbstractOpenStringEnumTest<RepositoryRulesetBypassActorBypassMode> {

    RepositoryRulesetBypassActorBypassModeTest() {
        super(
                RepositoryRulesetBypassActorBypassMode.class,
                RepositoryRulesetBypassActorBypassMode::of,
                RepositoryRulesetBypassActorBypassMode::value,
                "unknown-value",
                RepositoryRulesetBypassActorBypassMode.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(RepositoryRulesetBypassActorBypassMode.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
