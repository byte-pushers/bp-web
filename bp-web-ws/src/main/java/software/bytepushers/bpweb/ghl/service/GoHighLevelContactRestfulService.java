package software.bytepushers.bpweb.ghl.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import software.bytepushers.bpweb.ghl.model.BPGoHighLevelContactRequestBody;
import software.bytepushers.bpweb.ghl.model.BPGoHighLevelContactResponseBody;
import software.bytepushers.bpweb.ghl.model.GoHighLevelContactResponseBody;
import software.bytepushers.bpweb.ghl.model.GoHighLevelCreateContactResponseBody;
import software.bytepushers.bpweb.ghl.transformers.BPGoHighLevelContactTransformer;

@Service
public class GoHighLevelContactRestfulService implements GoHighLevelContactService {
    private final RestClient restClient;

    @Value("${application.security.api.token.ghl}")
    private String ghlSecurityApiToken;

    public GoHighLevelContactRestfulService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    @Override
    public BPGoHighLevelContactResponseBody createContact(BPGoHighLevelContactRequestBody bpGoHighLevelContactRequestBody) {

        GoHighLevelContactResponseBody newGoHighLevelContactResponseBody = BPGoHighLevelContactTransformer.getInstance().transformCreateContactRequestBody(bpGoHighLevelContactRequestBody);
        GoHighLevelCreateContactResponseBody goHighLevelCreateContactResponseBody = restClient.post()
                .uri(GoHighLevelContactService.CONTACT_RESOURCE_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + ghlSecurityApiToken)
                .header("Version", "2021-07-28")
                .body(newGoHighLevelContactResponseBody)
                .retrieve()
                .body(GoHighLevelCreateContactResponseBody.class);

        return BPGoHighLevelContactTransformer.getInstance().transformCreateContactResponseBody(goHighLevelCreateContactResponseBody.getContact());
    }

    @Override
    public Boolean deleteContact(String contactId) {
        ResponseEntity<Void> goHighLevelDeleteContactResponse = restClient.delete()
                .uri(GoHighLevelContactService.CONTACT_RESOURCE_URL + "{contactId}", contactId)
                .accept(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + ghlSecurityApiToken)
                .header("Version", "v4")
                .retrieve()
                .toBodilessEntity();

        if (goHighLevelDeleteContactResponse.getStatusCode().is2xxSuccessful()) {
            return true;
        } else {
            return false;
        }
    }
}
