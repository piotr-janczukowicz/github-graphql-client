package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateSponsorsListingInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateSponsorsListingInput input =
                GitHubCreateSponsorsListingInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateSponsorsListingInput input = GitHubCreateSponsorsListingInputBuilder.builder()
                .billingCountryOrRegionCode(GitHubSponsorsCountryOrRegionCode.AD)
                .clientMutationId("x")
                .contactEmail("x")
                .fiscalHostLogin("x")
                .fiscallyHostedProjectProfileUrl("x")
                .fullDescription("x")
                .residenceCountryOrRegionCode(GitHubSponsorsCountryOrRegionCode.AD)
                .sponsorableLogin("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("billingCountryOrRegionCode", "AD"),
                        entry("clientMutationId", "x"),
                        entry("contactEmail", "x"),
                        entry("fiscalHostLogin", "x"),
                        entry("fiscallyHostedProjectProfileUrl", "x"),
                        entry("fullDescription", "x"),
                        entry("residenceCountryOrRegionCode", "AD"),
                        entry("sponsorableLogin", "x"));
    }
}
