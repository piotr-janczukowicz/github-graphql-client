package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddVerifiableDomainInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDomainIsNull() {
        final GitHubAddVerifiableDomainInputBuilder builder = GitHubAddVerifiableDomainInputBuilder.builder(
                        ModelCatalogFixtures.addVerifiableDomainInput())
                .domain(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("domain");
    }

    @Test
    void constructor_shouldRefuseNull_whenOwnerIdIsNull() {
        final GitHubAddVerifiableDomainInputBuilder builder = GitHubAddVerifiableDomainInputBuilder.builder(
                        ModelCatalogFixtures.addVerifiableDomainInput())
                .ownerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ownerId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddVerifiableDomainInput input = GitHubAddVerifiableDomainInputBuilder.builder()
                .domain("x")
                .ownerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("domain", "x"), entry("ownerId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddVerifiableDomainInput input = GitHubAddVerifiableDomainInputBuilder.builder()
                .clientMutationId("x")
                .domain("x")
                .ownerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("domain", "x"), entry("ownerId", "x"));
    }
}
