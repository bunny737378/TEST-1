package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uw8 {
    public static final tw8 Companion = new tw8();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new cl8(19))};
    public final p99 a;
    public final p99 b;
    public final p99 c;
    public final p99 d;
    public final p99 e;
    public final List f;

    public /* synthetic */ uw8(int i, p99 p99Var, p99 p99Var2, p99 p99Var3, p99 p99Var4, p99 p99Var5, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = p99Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = p99Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = p99Var3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = p99Var4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = p99Var5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list;
        }
    }

    public final p99 a() {
        p99 p99Var = this.a;
        return (p99Var == null && (p99Var = this.b) == null) ? this.c : p99Var;
    }

    public final List b() {
        return this.f;
    }

    public final p99 c() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw8)) {
            return false;
        }
        uw8 uw8Var = (uw8) obj;
        return e77.i(this.a, uw8Var.a) && e77.i(this.b, uw8Var.b) && e77.i(this.c, uw8Var.c) && e77.i(this.d, uw8Var.d) && e77.i(this.e, uw8Var.e) && e77.i(this.f, uw8Var.f);
    }

    public final int hashCode() {
        p99 p99Var = this.a;
        int iHashCode = (p99Var == null ? 0 : p99Var.hashCode()) * 31;
        p99 p99Var2 = this.b;
        int iHashCode2 = (iHashCode + (p99Var2 == null ? 0 : p99Var2.hashCode())) * 31;
        p99 p99Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (p99Var3 == null ? 0 : p99Var3.hashCode())) * 31;
        p99 p99Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (p99Var4 == null ? 0 : p99Var4.hashCode())) * 31;
        p99 p99Var5 = this.e;
        int iHashCode5 = (iHashCode4 + (p99Var5 == null ? 0 : p99Var5.hashCode())) * 31;
        List list = this.f;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistMembershipWriteResponse(updated=" + this.a + ", added=" + this.b + ", removed=" + this.c + ", existing=" + this.d + ", notFound=" + this.e + ", errors=" + this.f + ")";
    }
}
