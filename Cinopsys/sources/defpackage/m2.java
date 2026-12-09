package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class m2 implements jgc {
    public final Map q;

    public m2(LinkedHashMap linkedHashMap) {
        Map mapB;
        if (linkedHashMap.isEmpty()) {
            mapB = np4.q;
        } else {
            zi8 zi8Var = new zi8(linkedHashMap.size());
            zi8Var.putAll(linkedHashMap);
            mapB = zi8Var.b();
        }
        this.q = mapB;
    }
}
