package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x89 {
    public static final w89 Companion = new w89();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new d79(7))};
    public final p99 a;
    public final ia9 b;
    public final List c;

    public /* synthetic */ x89(int i, p99 p99Var, ia9 ia9Var, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = p99Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = ia9Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
    }

    public final List a() {
        return this.c;
    }

    public final ia9 b() {
        return this.b;
    }

    public final p99 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x89)) {
            return false;
        }
        x89 x89Var = (x89) obj;
        return e77.i(this.a, x89Var.a) && e77.i(this.b, x89Var.b) && e77.i(this.c, x89Var.c);
    }

    public final int hashCode() {
        p99 p99Var = this.a;
        int iHashCode = (p99Var == null ? 0 : p99Var.hashCode()) * 31;
        ia9 ia9Var = this.b;
        int iHashCode2 = (iHashCode + (ia9Var == null ? 0 : ia9Var.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistWatchedWriteResponse(updated=");
        sb.append(this.a);
        sb.append(", notFound=");
        sb.append(this.b);
        sb.append(", errors=");
        return ee6.i(")", sb, this.c);
    }
}
