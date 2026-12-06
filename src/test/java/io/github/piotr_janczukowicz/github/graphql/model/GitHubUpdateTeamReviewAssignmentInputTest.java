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
class GitHubUpdateTeamReviewAssignmentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnabledIsNull() {
        final GitHubUpdateTeamReviewAssignmentInputBuilder builder =
                GitHubUpdateTeamReviewAssignmentInputBuilder.builder(
                                ModelCatalogFixtures.updateTeamReviewAssignmentInput())
                        .enabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabled");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubUpdateTeamReviewAssignmentInputBuilder builder =
                GitHubUpdateTeamReviewAssignmentInputBuilder.builder(
                                ModelCatalogFixtures.updateTeamReviewAssignmentInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateTeamReviewAssignmentInput input = GitHubUpdateTeamReviewAssignmentInputBuilder.builder()
                .enabled(true)
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enabled", true), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateTeamReviewAssignmentInput input = GitHubUpdateTeamReviewAssignmentInputBuilder.builder()
                .algorithm(GitHubTeamReviewAssignmentAlgorithm.LOAD_BALANCE)
                .clientMutationId("x")
                .countMembersAlreadyRequested(true)
                .enabled(true)
                .excludedTeamMemberIds(List.of("x"))
                .id("x")
                .includeChildTeamMembers(true)
                .notifyTeam(true)
                .removeTeamRequest(true)
                .teamMemberCount(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("algorithm", "LOAD_BALANCE"),
                        entry("clientMutationId", "x"),
                        entry("countMembersAlreadyRequested", true),
                        entry("enabled", true),
                        entry("excludedTeamMemberIds", List.of("x")),
                        entry("id", "x"),
                        entry("includeChildTeamMembers", true),
                        entry("notifyTeam", true),
                        entry("removeTeamRequest", true),
                        entry("teamMemberCount", 1));
    }
}
