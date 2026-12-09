package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class shj {
    public final String a;
    public final LinkedHashMap b;
    public final boolean c;

    public shj(String str, LinkedHashMap linkedHashMap, boolean z) {
        str.getClass();
        this.a = str;
        this.b = linkedHashMap;
        this.c = z;
    }

    public final String a() {
        return this.a;
    }

    public final Map b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof shj)) {
            return false;
        }
        shj shjVar = (shj) obj;
        return e77.i(this.a, shjVar.a) && this.b.equals(shjVar.b) && this.c == shjVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Query(feed=");
        sb.append(this.a);
        sb.append(", params=");
        sb.append(this.b);
        sb.append(", dropUndated=");
        return lra.r(sb, this.c, ")");
    }
}
