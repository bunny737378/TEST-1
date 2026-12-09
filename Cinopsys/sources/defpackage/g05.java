package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g05 {
    public static final bg2 c = new bg2((byte) 9);
    public static final LinkedHashMap d = new LinkedHashMap();
    public final t4a a;
    public final pe8 b;

    public g05(String str, boolean z) {
        t4a t4aVar;
        pe8 pe8Var;
        str.getClass();
        synchronized (c) {
            LinkedHashMap linkedHashMap = d;
            Object v4aVar = linkedHashMap.get(str);
            if (v4aVar == null) {
                v4aVar = new v4a();
                linkedHashMap.put(str, v4aVar);
            }
            t4aVar = (t4a) v4aVar;
        }
        this.a = t4aVar;
        if (z) {
            str.getClass();
            pe8Var = new pe8();
            pe8Var.q = str.concat(".lck");
        } else {
            pe8Var = null;
        }
        this.b = pe8Var;
    }
}
