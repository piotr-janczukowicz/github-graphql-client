package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPublishSponsorsTierInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTierIdIsNull() {
        final GitHubPublishSponsorsTierInputBuilder builder = GitHubPublishSponsorsTierInputBuilder.builder(
                        ModelCatalogFixtures.publishSponsorsTierInput())
                .tierId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tierId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubPublishSponsorsTierInput input =
                GitHubPublishSponsorsTierInputBuilder.builder().tierId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("tierId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubPublishSponsorsTierInput input = GitHubPublishSponsorsTierInputBuilder.builder()
                .clientMutationId("x")
                .tierId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("tierId", "x"));
    }
}
