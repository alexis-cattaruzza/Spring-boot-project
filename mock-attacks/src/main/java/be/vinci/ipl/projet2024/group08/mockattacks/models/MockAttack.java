package be.vinci.ipl.projet2024.group08.mockattacks.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class MockAttack {
    private int id;
    private int targetId;
    private int serverId;
    private int exploitId;
    private Statut status;
    private String notes;

    public MockAttack(int targetId){
        this.id = 1;
        this.targetId = targetId;
        this.status = Statut.PLANIFIEE;
    }

    public enum Statut {
        PLANIFIEE("planifiée"), EN_COURS("en cours"), TERMINEE("terminée"), ECHOUEE("échouée");

        private final String value;

        Statut(String value){
            this.value = value;
        }

        @JsonCreator
        public static Statut fromValue(String value){
            for(Statut statut : Statut.values()){
                if(statut.value.equalsIgnoreCase(value)){
                    return statut;
                }
            }
            throw new IllegalArgumentException("Unknown enum value: " + value);
        }

        @JsonValue
        public String getValue(){
            return value;
        }

        @Override
        public String toString(){
            return value;
        }
    }
}