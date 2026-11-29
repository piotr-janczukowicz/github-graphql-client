package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SetEnterpriseIdentityProviderPayload(
        @Nullable String clientMutationId,
        SamlDigestAlgorithm digestMethod,
        String enterpriseId,
        String idpCertificate,
        @Nullable String issuer,
        SamlSignatureAlgorithm signatureMethod,
        String ssoUrl) {
    public SetEnterpriseIdentityProviderPayload {
        requireNonNull(digestMethod, "digestMethod");
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(idpCertificate, "idpCertificate");
        requireNonNull(signatureMethod, "signatureMethod");
        requireNonNull(ssoUrl, "ssoUrl");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("digestMethod", digestMethod, SamlDigestAlgorithm::value)
                .value("enterpriseId", enterpriseId)
                .value("idpCertificate", idpCertificate)
                .value("issuer", issuer)
                .value("signatureMethod", signatureMethod, SamlSignatureAlgorithm::value)
                .value("ssoUrl", ssoUrl)
                .build();
    }
}
