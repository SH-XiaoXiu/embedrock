package cn.xiuxius.embedrock.exception;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmbedrockIllegalEnvException extends IllegalArgumentException {
    private String value;

    public EmbedrockIllegalEnvException(String message, String value) {
        super(message);
        this.value = value;
    }

}
