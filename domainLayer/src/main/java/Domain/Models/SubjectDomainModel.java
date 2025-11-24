package Domain.Models;


import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class SubjectDomainModel {
    Long id;
    String name;
}