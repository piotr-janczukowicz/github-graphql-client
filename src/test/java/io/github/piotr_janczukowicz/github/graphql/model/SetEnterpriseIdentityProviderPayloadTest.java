package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class SetEnterpriseIdentityProviderPayloadTest {

    private static SetEnterpriseIdentityProviderPayloadBuilder valid() {
        return SetEnterpriseIdentityProviderPayloadBuilder.builder(
                ModelCatalogFixtures.setEnterpriseIdentityProviderPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("digestMethod", valid().digestMethod(null)),
                Arguments.of("enterpriseId", valid().enterpriseId(null)),
                Arguments.of("idpCertificate", valid().idpCertificate(null)),
                Arguments.of("signatureMethod", valid().signatureMethod(null)),
                Arguments.of("ssoUrl", valid().ssoUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final SetEnterpriseIdentityProviderPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final SetEnterpriseIdentityProviderPayload input = SetEnterpriseIdentityProviderPayloadBuilder.builder()
                .digestMethod(SamlDigestAlgorithm.SHA1)
                .enterpriseId("x")
                .idpCertificate("x")
                .signatureMethod(SamlSignatureAlgorithm.RSA_SHA1)
                .ssoUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("digestMethod", "SHA1"),
                        entry("enterpriseId", "x"),
                        entry("idpCertificate", "x"),
                        entry("signatureMethod", "RSA_SHA1"),
                        entry("ssoUrl", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final SetEnterpriseIdentityProviderPayload input = SetEnterpriseIdentityProviderPayloadBuilder.builder()
                .clientMutationId("x")
                .digestMethod(SamlDigestAlgorithm.SHA1)
                .enterpriseId("x")
                .idpCertificate("x")
                .issuer("x")
                .signatureMethod(SamlSignatureAlgorithm.RSA_SHA1)
                .ssoUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("digestMethod", "SHA1"),
                        entry("enterpriseId", "x"),
                        entry("idpCertificate", "x"),
                        entry("issuer", "x"),
                        entry("signatureMethod", "RSA_SHA1"),
                        entry("ssoUrl", "x"));
    }
}
