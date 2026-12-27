package software.bytepushers.bpweb.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class CustomFieldInfo {
    private String id;
    private String key;
    private String value;
}
