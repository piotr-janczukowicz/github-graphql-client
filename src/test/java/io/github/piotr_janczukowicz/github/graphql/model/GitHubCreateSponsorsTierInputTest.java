package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateSponsorsTierInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAmountIsNull() {
        final GitHubCreateSponsorsTierInputBuilder builder = GitHubCreateSponsorsTierInputBuilder.builder(
                        ModelCatalogFixtures.createSponsorsTierInput())
                .amount(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("amount");
    }

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitHubCreateSponsorsTierInputBuilder builder = GitHubCreateSponsorsTierInputBuilder.builder(
                        ModelCatalogFixtures.createSponsorsTierInput())
                .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateSponsorsTierInput input = GitHubCreateSponsorsTierInputBuilder.builder()
                .amount(1)
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("amount", 1), entry("description", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateSponsorsTierInput input = GitHubCreateSponsorsTierInputBuilder.builder()
                .amount(1)
                .clientMutationId("x")
                .description("x")
                .isRecurring(true)
                .publish(true)
                .repositoryId("x")
                .repositoryName("x")
                .repositoryOwnerLogin("x")
                .sponsorableId("x")
                .sponsorableLogin("x")
                .welcomeMessage("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("amount", 1),
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("isRecurring", true),
                        entry("publish", true),
                        entry("repositoryId", "x"),
                        entry("repositoryName", "x"),
                        entry("repositoryOwnerLogin", "x"),
                        entry("sponsorableId", "x"),
                        entry("sponsorableLogin", "x"),
                        entry("welcomeMessage", "x"));
    }
}
