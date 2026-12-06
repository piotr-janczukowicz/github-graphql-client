package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPinnedIssueCommentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"databaseId\":1" + "," + "\"fullDatabaseId\":\"1\"" + ","
            + "\"id\":\"x\"" + "," + "\"issue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"issueComment\":{\"authorAssociation\": \"COLLABORATOR\"}" + ","
            + "\"pinnedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"pinnedBy\":{\"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubPinnedIssueCommentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.databaseId());
        values.add(selector.fullDatabaseId());
        values.add(selector.id());
        values.add(selector.issue(GitHubIssueSelector::activeLockReason));
        values.add(selector.issueComment(GitHubIssueCommentSelector::authorAssociation));
        values.add(selector.pinnedAt());
        values.add(selector.pinnedBy(GitHubActorSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPinnedIssueCommentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPinnedIssueCommentSelectorImpl::new,
                GitHubPinnedIssueCommentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        BigInteger.ONE,
                        "x",
                        GitHubLockReason.OFF_TOPIC,
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
