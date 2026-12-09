package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zjd {
    public final HashSet a = new HashSet();

    static {
        Map map = Collections.EMPTY_MAP;
        xuh.q("numbersOfLatencySampledSpans", map);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(map));
        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(map));
        if (mapUnmodifiableMap == null) {
            vbd.s("Null numbersOfLatencySampledSpans");
        } else {
            if (mapUnmodifiableMap2 != null) {
                return;
            }
            vbd.s("Null numbersOfErrorSampledSpans");
        }
    }
}
