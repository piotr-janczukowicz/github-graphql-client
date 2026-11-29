package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewPolicyManager;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationCopilotCodeReviewDefaultEffortSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"configured\":\"ADAPTIVE\"" + "," + "\"editable\":true" + "," + "\"effective\":\"ADAPTIVE\"" + ","
                    + "\"githubDefault\":\"ADAPTIVE\"" + "," + "\"managedBy\":\"ENTERPRISE\"" + "}";

    private static List<Object> readWithArguments(
            final OrganizationCopilotCodeReviewDefaultEffortSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.configured());
        values.add(selector.editable());
        values.add(selector.effective());
        values.add(selector.githubDefault());
        values.add(selector.managedBy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final OrganizationCopilotCodeReviewDefaultEffortSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                OrganizationCopilotCodeReviewDefaultEffortSelectorImpl::new,
                OrganizationCopilotCodeReviewDefaultEffortSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        CopilotCodeReviewEffortLevel.ADAPTIVE,
                        true,
                        CopilotCodeReviewEffortLevel.ADAPTIVE,
                        CopilotCodeReviewEffortLevel.ADAPTIVE,
                        OrganizationCopilotCodeReviewPolicyManager.ENTERPRISE);
    }
}
