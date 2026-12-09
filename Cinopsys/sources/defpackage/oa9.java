package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class oa9 {
    public static final na9 Companion = new na9();
    public static final zj7[] f = {null, e77.H(ip7.t, new d79(16)), null, null, null};
    public final int a;
    public final List b;
    public final String c;
    public final Double d;
    public final String e;

    public /* synthetic */ oa9(int i, int i2, Double d, String str, String str2, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, ma9.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa9)) {
            return false;
        }
        oa9 oa9Var = (oa9) obj;
        return this.a == oa9Var.a && e77.i(this.b, oa9Var.b) && e77.i(this.c, oa9Var.c) && e77.i(this.d, oa9Var.d) && e77.i(this.e, oa9Var.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistWriteSeason(number=");
        sb.append(this.a);
        sb.append(", episodes=");
        sb.append(this.b);
        sb.append(", watchedAt=");
        fk2.z(sb, this.c, ", rating=", this.d, ", ratedAt=");
        return tb2.q(sb, this.e, ")");
    }

    public oa9(int i, List list, String str, Double d, String str2) {
        this.a = i;
        this.b = list;
        this.c = str;
        this.d = d;
        this.e = str2;
    }
}
