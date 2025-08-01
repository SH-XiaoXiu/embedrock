package cn.xiuxius.embedrock;


import cn.xiuxius.embedrock.ext.EmbedrockExtension;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.HashSet;
import java.util.Set;

@Data
@Accessors(chain = true)
public class GeneralDescription {

    private String space;
    private String id;
    private String description;
    private String version;
    private String author;
    private String email;
    private String website;
    private Set<EmbedrockExtension> supportExts = new HashSet<>();

}
