package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.ActorSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class SuggestedReviewerActorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"isAuthor\":true" + "," + "\"isCommenter\":true" + ","
            + "\"reviewer\":{\"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final SuggestedReviewerActorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.isAuthor());
        values.add(selector.isCommenter());
        values.add(selector.reviewer(ActorSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final SuggestedReviewerActorSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                SuggestedReviewerActorSelectorImpl::new,
                SuggestedReviewerActorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, "x");
    }
}
