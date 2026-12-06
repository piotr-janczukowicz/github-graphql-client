package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTransferredEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"fromRepository\":{\"allowUpdateBranch\": true}" + ","
            + "\"id\":\"x\"" + "," + "\"issue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "}";

    private static List<Object> readWithArguments(final GitHubTransferredEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.fromRepository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.id());
        values.add(selector.issue(GitHubIssueSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubTransferredEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubTransferredEventSelectorImpl::new,
                GitHubTransferredEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), true, "x", GitHubLockReason.OFF_TOPIC);
    }
}
