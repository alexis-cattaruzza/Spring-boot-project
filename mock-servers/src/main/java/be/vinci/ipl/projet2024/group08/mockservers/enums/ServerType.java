package be.vinci.ipl.projet2024.group08.mockservers.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

@JsonFormat(shape = Shape.STRING)

public enum ServerType {
  WEB, DATABASE, BACKUP, MAIL, WORKSTATION;

  @JsonCreator
  public static ServerType fromString(String value) {
    return ServerType.valueOf(value.toUpperCase());
  }
}