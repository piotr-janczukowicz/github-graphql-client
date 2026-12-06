package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecurityAdvisoryIdentifierFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubSecurityAdvisoryIdentifierFilterBuilder builder =
                GitHubSecurityAdvisoryIdentifierFilterBuilder.builder(
                                ModelCatalogFixtures.securityAdvisoryIdentifierFilter())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubSecurityAdvisoryIdentifierFilterBuilder builder =
                GitHubSecurityAdvisoryIdentifierFilterBuilder.builder(
                                ModelCatalogFixtures.securityAdvisoryIdentifierFilter())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubSecurityAdvisoryIdentifierFilter input = GitHubSecurityAdvisoryIdentifierFilterBuilder.builder()
                .type(GitHubSecurityAdvisoryIdentifierType.CVE)
                .value("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("type", "CVE"), entry("value", "x"));
    }
}
