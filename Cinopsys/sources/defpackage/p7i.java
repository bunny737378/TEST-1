package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class p7i {
    public static final o7i Companion = new o7i();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new u3i(19))};
    public final int a;
    public final int b;
    public final Map c;

    public /* synthetic */ p7i(int i, int i2, int i3, Map map) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = np4.q;
        } else {
            this.c = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7i)) {
            return false;
        }
        p7i p7iVar = (p7i) obj;
        return this.a == p7iVar.a && this.b == p7iVar.b && e77.i(this.c, p7iVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "TraktReactionSummary(reactionCount=", ", userCount=", ", distribution=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }

    public p7i(int i, int i2, LinkedHashMap linkedHashMap) {
        this.a = i;
        this.b = i2;
        this.c = linkedHashMap;
    }
}
