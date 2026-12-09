package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p39 {
    public static final o39 Companion = new o39();
    public static final zj7[] c = {null, e77.H(ip7.t, new cl8(28))};
    public final p99 a;
    public final List b;

    public /* synthetic */ p39(int i, p99 p99Var, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = p99Var;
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

    public final p99 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p39)) {
            return false;
        }
        p39 p39Var = (p39) obj;
        return e77.i(this.a, p39Var.a) && e77.i(this.b, p39Var.b);
    }

    public final int hashCode() {
        p99 p99Var = this.a;
        int iHashCode = (p99Var == null ? 0 : p99Var.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistRatingsWriteResponse(updated=" + this.a + ", errors=" + this.b + ")";
    }
}
