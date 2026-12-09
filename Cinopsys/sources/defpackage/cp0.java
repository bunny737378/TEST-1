package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cp0 extends uf3 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final dp0 g;
    public final dq0 h;
    public final cq0 i;
    public final gp0 j;
    public final List k;
    public final int l;

    public cp0(String str, String str2, String str3, long j, Long l, boolean z, dp0 dp0Var, dq0 dq0Var, cq0 cq0Var, gp0 gp0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = dp0Var;
        this.h = dq0Var;
        this.i = cq0Var;
        this.j = gp0Var;
        this.k = list;
        this.l = i;
    }

    public final bp0 a() {
        bp0 bp0Var = new bp0();
        bp0Var.a = this.a;
        bp0Var.b = this.b;
        bp0Var.c = this.c;
        bp0Var.d = this.d;
        bp0Var.e = this.e;
        bp0Var.f = this.f;
        bp0Var.g = this.g;
        bp0Var.h = this.h;
        bp0Var.i = this.i;
        bp0Var.j = this.j;
        bp0Var.k = this.k;
        bp0Var.l = this.l;
        bp0Var.m = (byte) 7;
        return bp0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uf3)) {
            return false;
        }
        cp0 cp0Var = (cp0) ((uf3) obj);
        if (!this.a.equals(cp0Var.a) || !this.b.equals(cp0Var.b)) {
            return false;
        }
        String str = cp0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != cp0Var.d) {
            return false;
        }
        Long l = cp0Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != cp0Var.f || !this.g.equals(cp0Var.g)) {
            return false;
        }
        dq0 dq0Var = cp0Var.h;
        dq0 dq0Var2 = this.h;
        if (dq0Var2 == null) {
            if (dq0Var != null) {
                return false;
            }
        } else if (!dq0Var2.equals(dq0Var)) {
            return false;
        }
        cq0 cq0Var = cp0Var.i;
        cq0 cq0Var2 = this.i;
        if (cq0Var2 == null) {
            if (cq0Var != null) {
                return false;
            }
        } else if (!cq0Var2.equals(cq0Var)) {
            return false;
        }
        gp0 gp0Var = cp0Var.j;
        gp0 gp0Var2 = this.j;
        if (gp0Var2 == null) {
            if (gp0Var != null) {
                return false;
            }
        } else if (!gp0Var2.equals(gp0Var)) {
            return false;
        }
        List list = cp0Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == cp0Var.l;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int iHashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        dq0 dq0Var = this.h;
        int iHashCode4 = (iHashCode3 ^ (dq0Var == null ? 0 : dq0Var.hashCode())) * 1000003;
        cq0 cq0Var = this.i;
        int iHashCode5 = (iHashCode4 ^ (cq0Var == null ? 0 : cq0Var.hashCode())) * 1000003;
        gp0 gp0Var = this.j;
        int iHashCode6 = (iHashCode5 ^ (gp0Var == null ? 0 : gp0Var.hashCode())) * 1000003;
        List list = this.k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return bjb.r(sb, this.l, "}");
    }
}
