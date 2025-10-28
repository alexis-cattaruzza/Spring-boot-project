package be.vinci.ipl.projet2024.group08.attacks.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Server {
    private int id;
    private String ipAddress;
    private int targetId;
    private ServerType serverType;
    private String technology;
    private boolean validated;


    @JsonFormat (shape = JsonFormat.Shape.STRING)
    public enum ServerType {
        WEB, DATABASE, BACKUP, MAIL, WORKSTATION;

        @JsonCreator
        public static ServerType fromString(String value){
            return ServerType.valueOf(value.toUpperCase());
        }
    }
}
