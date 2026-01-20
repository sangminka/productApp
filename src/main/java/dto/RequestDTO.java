package dto;

import lombok.*;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestDTO {
    private String method;
    private Map<String, Object> queryString;
    private Map<String,Object> body;

}
