package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateUserListsForItemPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"item\":{\"__typename\": \"Repository\", \"allowUpdateBranch\": true}" + ","
            + "\"lists\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + "," + "\"user\":{\"anyPinnableItems\": true}"
            + "}";

    private static List<Object> readWithArguments(final GitHubUpdateUserListsForItemPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.item(
                child -> child.on(GitHubRepositorySelector.class, GitHubRepositorySelector::allowUpdateBranch)));
        values.add(selector.lists(GitHubUserListSelector::createdAt));
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateUserListsForItemPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateUserListsForItemPayloadSelectorImpl::new,
                GitHubUpdateUserListsForItemPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, List.of(Instant.parse("2024-05-01T10:15:30Z")), true);
    }
}
