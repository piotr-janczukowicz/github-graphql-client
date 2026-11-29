package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationInvitationSourceTest extends AbstractOpenStringEnumTest<OrganizationInvitationSource> {

    OrganizationInvitationSourceTest() {
        super(
                OrganizationInvitationSource.class,
                OrganizationInvitationSource::of,
                OrganizationInvitationSource::value,
                "unknown-value",
                OrganizationInvitationSource.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(OrganizationInvitationSource.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
