package cn.xiuxius.embedrock.ext;


import lombok.Data;
import lombok.NonNull;
import lombok.experimental.Accessors;

import java.util.*;

@Data
@Accessors(chain = true)
public class EmbedrockExtensions {

    private final Set<EmbedrockExtension> extensions = new HashSet<>();


    @NonNull
    public EmbedrockExtensions addExtension(@NonNull EmbedrockExtension extension) {
        extensions.add(extension);
        return this;
    }

    @NonNull
    public EmbedrockExtensions addSteps(@NonNull Collection<EmbedrockExtension> extensions) {
        this.extensions.addAll(extensions);
        return this;
    }

    @NonNull
    public EmbedrockExtensions setSteps(@NonNull Collection<EmbedrockExtension> extensions) {
        this.extensions.clear();
        this.extensions.addAll(extensions);
        return this;
    }


}
