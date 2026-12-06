package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SingleSelectFieldOptionColor;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2SingleSelectFieldOptionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"color\":\"BLUE\"" + "," + "\"description\":\"x\"" + "," + "\"descriptionHTML\":\"x\"" + ","
                    + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"nameHTML\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2SingleSelectFieldOptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.color());
        values.add(selector.description());
        values.add(selector.descriptionHTML());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.nameHTML());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2SingleSelectFieldOptionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2SingleSelectFieldOptionSelectorImpl::new,
                GitHubProjectV2SingleSelectFieldOptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubProjectV2SingleSelectFieldOptionColor.BLUE, "x", "x", "x", "x", "x");
    }
}
