package software.bytepushers.bpweb.ghl.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import software.bytepushers.bpweb.model.CustomFieldInfo;
import software.bytepushers.bpweb.model.PersonInfo;
import software.bytepushers.bpweb.model.entity.Person;

import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class BPGoHighLevelContactRequestBody {
    private Person person;
    private GoHighLevelInfo goHighLevelInfo;
    private PersonInfo personInfo;
    private List<String> tags;
    private List<CustomFieldInfo> customFields;
}
