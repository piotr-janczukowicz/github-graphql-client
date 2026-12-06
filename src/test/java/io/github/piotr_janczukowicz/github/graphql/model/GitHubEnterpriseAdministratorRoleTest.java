package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseAdministratorRoleTest extends AbstractOpenStringEnumTest<GitHubEnterpriseAdministratorRole> {

    GitHubEnterpriseAdministratorRoleTest() {
        super(
                GitHubEnterpriseAdministratorRole.class,
                GitHubEnterpriseAdministratorRole::of,
                GitHubEnterpriseAdministratorRole::value,
                "unknown-value",
                GitHubEnterpriseAdministratorRole.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubEnterpriseAdministratorRole.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
