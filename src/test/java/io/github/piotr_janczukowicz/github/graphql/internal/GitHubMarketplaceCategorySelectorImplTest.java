package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMarketplaceCategorySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"description\":\"x\"" + "," + "\"howItWorks\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
                    + "," + "\"primaryListingCount\":1" + "," + "\"resourcePath\":\"x\"" + ","
                    + "\"secondaryListingCount\":1" + "," + "\"slug\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubMarketplaceCategorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.howItWorks());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.primaryListingCount());
        values.add(selector.resourcePath());
        values.add(selector.secondaryListingCount());
        values.add(selector.slug());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubMarketplaceCategorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubMarketplaceCategorySelectorImpl::new,
                GitHubMarketplaceCategorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", 1, "x", 1, "x", "x");
    }
}
