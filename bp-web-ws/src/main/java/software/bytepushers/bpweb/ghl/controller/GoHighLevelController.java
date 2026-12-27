package software.bytepushers.bpweb.ghl.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import software.bytepushers.bpweb.ghl.model.BPGoHighLevelContactResponseBody;
import software.bytepushers.bpweb.ghl.model.BPGoHighLevelContactRequestBody;
import software.bytepushers.bpweb.ghl.service.GoHighLevelContactService;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/api/ghl")
public class GoHighLevelController {
    private final GoHighLevelContactService ghlContactService;

    public GoHighLevelController(GoHighLevelContactService ghlContactService) {
        this.ghlContactService = ghlContactService;
    }

    @PostMapping(value = "/contacts", consumes = {"application/json"}, produces = {"application/json"})
    public ResponseEntity<?> createContact(@Valid @RequestBody BPGoHighLevelContactRequestBody newBPGoHighLevelContactRequestBody) {
        BPGoHighLevelContactResponseBody bpGHLContactResponseBody = ghlContactService.createContact(newBPGoHighLevelContactRequestBody);
        return new ResponseEntity<>(bpGHLContactResponseBody, HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/contacts/{contactId}")
    public ResponseEntity<?> deleteContact(@PathVariable String contactId) {
        boolean isDeleted = ghlContactService.deleteContact(contactId);

        if (!isDeleted) {
            return ResponseEntity.notFound().build(); // Returns 404 Not Found
        }

        return ResponseEntity.noContent().build(); // Returns 204 No Content
    }
}
