package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestParametersInputTest {

    private static GitHubPullRequestParametersInputBuilder valid() {
        return GitHubPullRequestParametersInputBuilder.builder(ModelCatalogFixtures.pullRequestParametersInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("dismissStaleReviewsOnPush", valid().dismissStaleReviewsOnPush(null)),
                Arguments.of("requireCodeOwnerReview", valid().requireCodeOwnerReview(null)),
                Arguments.of("requireLastPushApproval", valid().requireLastPushApproval(null)),
                Arguments.of("requiredApprovingReviewCount", valid().requiredApprovingReviewCount(null)),
                Arguments.of("requiredReviewThreadResolution", valid().requiredReviewThreadResolution(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestParametersInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubPullRequestParametersInput input = GitHubPullRequestParametersInputBuilder.builder()
                .dismissStaleReviewsOnPush(true)
                .requireCodeOwnerReview(true)
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredReviewThreadResolution(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("dismissStaleReviewsOnPush", true),
                        entry("requireCodeOwnerReview", true),
                        entry("requireLastPushApproval", true),
                        entry("requiredApprovingReviewCount", 1),
                        entry("requiredReviewThreadResolution", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubPullRequestParametersInput input = GitHubPullRequestParametersInputBuilder.builder()
                .allowedMergeMethods(List.of(GitHubPullRequestAllowedMergeMethods.MERGE))
                .dismissStaleReviewsOnPush(true)
                .dismissalRestriction(GitHubDismissalRestrictionInputBuilder.builder()
                        .enabled(true)
                        .build())
                .requireCodeOwnerReview(true)
                .requireExtraApprovalForUnattributedChanges(true)
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredReviewThreadResolution(true)
                .requiredReviewers(List.of(GitHubRequiredReviewerConfigurationInputBuilder.builder()
                        .filePatterns(List.of("x"))
                        .minimumApprovals(1)
                        .reviewerId("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowedMergeMethods", List.of("MERGE")),
                        entry("dismissStaleReviewsOnPush", true),
                        entry("dismissalRestriction", Map.ofEntries(entry("enabled", true))),
                        entry("requireCodeOwnerReview", true),
                        entry("requireExtraApprovalForUnattributedChanges", true),
                        entry("requireLastPushApproval", true),
                        entry("requiredApprovingReviewCount", 1),
                        entry("requiredReviewThreadResolution", true),
                        entry(
                                "requiredReviewers",
                                List.of(Map.ofEntries(
                                        entry("filePatterns", List.of("x")),
                                        entry("minimumApprovals", 1),
                                        entry("reviewerId", "x")))));
    }
}
