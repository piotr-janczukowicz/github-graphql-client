package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdatePatreonSponsorabilityInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnablePatreonSponsorshipsIsNull() {
        final GitHubUpdatePatreonSponsorabilityInputBuilder builder =
                GitHubUpdatePatreonSponsorabilityInputBuilder.builder(
                                ModelCatalogFixtures.updatePatreonSponsorabilityInput())
                        .enablePatreonSponsorships(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enablePatreonSponsorships");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdatePatreonSponsorabilityInput input = GitHubUpdatePatreonSponsorabilityInputBuilder.builder()
                .enablePatreonSponsorships(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enablePatreonSponsorships", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdatePatreonSponsorabilityInput input = GitHubUpdatePatreonSponsorabilityInputBuilder.builder()
                .clientMutationId("x")
                .enablePatreonSponsorships(true)
                .sponsorableLogin("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("enablePatreonSponsorships", true),
                        entry("sponsorableLogin", "x"));
    }
}
