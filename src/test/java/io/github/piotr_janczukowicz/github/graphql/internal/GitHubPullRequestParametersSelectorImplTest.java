package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDismissalRestrictionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestAllowedMergeMethods;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredReviewerConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestParametersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowedMergeMethods\":[\"MERGE\"]" + ","
            + "\"dismissStaleReviewsOnPush\":true" + "," + "\"dismissalRestriction\":{\"allowedActors\": [\"x\"]}" + ","
            + "\"requireCodeOwnerReview\":true" + "," + "\"requireExtraApprovalForUnattributedChanges\":true" + ","
            + "\"requireLastPushApproval\":true" + "," + "\"requiredApprovingReviewCount\":1" + ","
            + "\"requiredReviewThreadResolution\":true" + "," + "\"requiredReviewers\":[{\"filePatterns\": [\"x\"]}]"
            + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowedMergeMethods());
        values.add(selector.dismissStaleReviewsOnPush());
        values.add(selector.dismissalRestriction(GitHubDismissalRestrictionSelector::allowedActors));
        values.add(selector.requireCodeOwnerReview());
        values.add(selector.requireExtraApprovalForUnattributedChanges());
        values.add(selector.requireLastPushApproval());
        values.add(selector.requiredApprovingReviewCount());
        values.add(selector.requiredReviewThreadResolution());
        values.add(selector.requiredReviewers(GitHubRequiredReviewerConfigurationSelector::filePatterns));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestParametersSelectorImpl::new,
                GitHubPullRequestParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitHubPullRequestAllowedMergeMethods.MERGE),
                        true,
                        List.of("x"),
                        true,
                        true,
                        true,
                        1,
                        true,
                        List.of(List.of("x")));
    }
}
