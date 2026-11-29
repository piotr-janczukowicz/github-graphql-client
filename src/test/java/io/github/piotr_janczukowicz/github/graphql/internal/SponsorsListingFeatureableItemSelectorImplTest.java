package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.RepositorySelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class SponsorsListingFeatureableItemSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"allowUpdateBranch\":true" + "," + "\"__typename\":\"Repository\"" + "}";

    private static List<Object> readWithArguments(final SponsorsListingFeatureableItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(RepositorySelector.class, RepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final SponsorsListingFeatureableItemSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                SponsorsListingFeatureableItemSelectorImpl::new,
                SponsorsListingFeatureableItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
