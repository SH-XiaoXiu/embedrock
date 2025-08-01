package cn.xiuxius.embedrock.cli;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;


@Configuration
@ConfigurationProperties("embedrock")
@Data
public class EmbedrockUserProperties {

    /**
     * 导入预设
     * 格式 namespace.pack
     */
    private String pack;

    private String projectName;

    /**
     * 这里用来填写预设里需要用户填写的一些参数信息
     */
    private Map<String, String> params;

}
