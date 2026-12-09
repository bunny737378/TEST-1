package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h9f {
    public static final g9f Companion = new g9f();
    public static final zj7[] c = {null, e77.H(ip7.t, new b4f(10))};
    public final nrf a;
    public final List b;

    public /* synthetic */ h9f(int i, nrf nrfVar, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = nrfVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final List a() {
        return this.b;
    }

    public final nrf b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9f)) {
            return false;
        }
        h9f h9fVar = (h9f) obj;
        return e77.i(this.a, h9fVar.a) && e77.i(this.b, h9fVar.b);
    }

    public final int hashCode() {
        nrf nrfVar = this.a;
        int iHashCode = (nrfVar == null ? 0 : nrfVar.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "SimklEditMemosResponse(notFound=" + this.a + ", errors=" + this.b + ")";
    }
}
