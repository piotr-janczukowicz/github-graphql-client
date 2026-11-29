package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class StarOrderFieldTest extends AbstractClosedStringEnumTest<StarOrderField> {

    StarOrderFieldTest() {
        super(StarOrderField.class, StarOrderField::of, StarOrderField::value, "unknown-value");
    }
}
