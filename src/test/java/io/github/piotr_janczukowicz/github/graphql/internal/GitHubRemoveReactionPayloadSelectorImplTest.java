package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveReactionPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"reaction\":{\"content\": \"CONFUSED\"}" + "," + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]"
            + "," + "\"subject\":{\"databaseId\": 1}" + "}";

    private static List<Object> readWithArguments(final GitHubRemoveReactionPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.reaction(GitHubReactionSelector::content));
        values.add(selector.reactionGroups(GitHubReactionGroupSelector::content));
        values.add(selector.subject(GitHubReactableSelector::databaseId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRemoveReactionPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRemoveReactionPayloadSelectorImpl::new,
                GitHubRemoveReactionPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", GitHubReactionContent.CONFUSED, List.of(GitHubReactionContent.CONFUSED), 1);
    }
}
