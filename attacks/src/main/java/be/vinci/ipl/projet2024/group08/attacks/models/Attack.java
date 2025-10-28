package be.vinci.ipl.projet2024.group08.attacks.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity (name = "attack")
public class Attack {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;
    @Column (nullable = false)
    private int targetId;
    private int serverId;
    @Column (nullable = false)
    private int exploitId;
    @Column (nullable = false) @Enumerated (EnumType.STRING)
    private Status status = Status.PLANIFIEE;
    private String notes;

    @JsonFormat(shape = Shape.STRING)
    public enum Status {
        PLANIFIEE("planifiée"), EN_COURS("en cours"), TERMINEE("terminée"), ECHOUEE("échouée");

        private final String status;

        Status(String status){
            this.status = status;
        }

        @JsonCreator
        public static Status fromValue(String value){
            for(Status status : Status.values()){
                if(status.status.equalsIgnoreCase(value)){
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown enum status: " + value);
        }

        @JsonValue
        public String getStatus(){
            return status;
        }

        @Override
        public String toString(){
            return status;
        }
    }
}