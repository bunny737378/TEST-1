package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class dw2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final vw2 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public dw2(String str, Set set, Set set2, int i, int i2, vw2 vw2Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = vw2Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static cw2 a(plc plcVar) {
        return new cw2(plcVar, new plc[0]);
    }

    public static cw2 b(Class cls) {
        return new cw2(cls, new Class[0]);
    }

    public static dw2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(plc.a(cls));
        for (Class cls2 : clsArr) {
            qt.h("Null interface", cls2);
            hashSet.add(plc.a(cls2));
        }
        return new dw2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new bw2(obj, (byte) 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
