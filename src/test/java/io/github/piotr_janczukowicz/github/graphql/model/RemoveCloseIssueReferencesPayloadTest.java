package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class RemoveCloseIssueReferencesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final RemoveCloseIssueReferencesPayloadBuilder builder = RemoveCloseIssueReferencesPayloadBuilder.builder(
                        ModelCatalogFixtures.removeCloseIssueReferencesPayload())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdsIsNull() {
        final RemoveCloseIssueReferencesPayloadBuilder builder = RemoveCloseIssueReferencesPayloadBuilder.builder(
                        ModelCatalogFixtures.removeCloseIssueReferencesPayload())
                .pullRequestIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final RemoveCloseIssueReferencesPayload input = RemoveCloseIssueReferencesPayloadBuilder.builder()
                .issueId("x")
                .pullRequestIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"), entry("pullRequestIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final RemoveCloseIssueReferencesPayload input = RemoveCloseIssueReferencesPayloadBuilder.builder()
                .clientMutationId("x")
                .issueId("x")
                .pullRequestIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("issueId", "x"), entry("pullRequestIds", List.of("x")));
    }
}
