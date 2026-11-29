package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.PropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryPropertyConditionTargetSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"exclude\":[{\"name\": \"x\"}]" + "," + "\"include\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final RepositoryPropertyConditionTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exclude(PropertyTargetDefinitionSelector::name));
        values.add(selector.include(PropertyTargetDefinitionSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final RepositoryPropertyConditionTargetSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                RepositoryPropertyConditionTargetSelectorImpl::new,
                RepositoryPropertyConditionTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"));
    }
}
