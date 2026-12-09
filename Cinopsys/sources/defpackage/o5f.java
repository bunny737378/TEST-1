package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class o5f {
    public static final n5f Companion = new n5f();
    public static final zj7[] c;
    public final List a;
    public final Map b;

    static {
        b4f b4fVar = new b4f((byte) 6);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, b4fVar), e77.H(ip7Var, new b4f((byte) 7))};
    }

    public /* synthetic */ o5f(int i, List list, Map map) {
        this.a = (i & 1) == 0 ? mp4.q : list;
        if ((i & 2) == 0) {
            this.b = np4.q;
        } else {
            this.b = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o5f)) {
            return false;
        }
        o5f o5fVar = (o5f) obj;
        return e77.i(this.a, o5fVar.a) && e77.i(this.b, o5fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SimklCalendarV2Response(calendar=" + this.a + ", metadata=" + this.b + ")";
    }

    public o5f() {
        this.a = mp4.q;
        this.b = np4.q;
    }
}
