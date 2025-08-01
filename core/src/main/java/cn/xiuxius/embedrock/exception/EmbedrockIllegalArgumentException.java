package cn.xiuxius.embedrock.exception;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmbedrockIllegalArgumentException extends IllegalArgumentException {
    private String param;
    private String value;

    public EmbedrockIllegalArgumentException(String message, String param, String value) {
        super(message);
        this.param = param;
        this.value = value;
    }

}
