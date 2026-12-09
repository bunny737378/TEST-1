package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ra9 {
    public static final qa9 Companion = new qa9();
    public static final zj7[] g = {null, e77.H(ip7.t, new d79(17)), null, null, null, null};
    public final ca9 a;
    public final List b;
    public final String c;
    public final Double d;
    public final String e;
    public final Boolean f;

    public /* synthetic */ ra9(int i, ca9 ca9Var, List list, String str, Double d, String str2, Boolean bool) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, pa9.a.e());
            throw null;
        }
        this.a = ca9Var;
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
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra9)) {
            return false;
        }
        ra9 ra9Var = (ra9) obj;
        return e77.i(this.a, ra9Var.a) && e77.i(this.b, ra9Var.b) && e77.i(this.c, ra9Var.c) && e77.i(this.d, ra9Var.d) && e77.i(this.e, ra9Var.e) && e77.i(this.f, ra9Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistWriteShow(ids=");
        sb.append(this.a);
        sb.append(", seasons=");
        sb.append(this.b);
        sb.append(", watchedAt=");
        fk2.z(sb, this.c, ", rating=", this.d, ", ratedAt=");
        sb.append(this.e);
        sb.append(", onHold=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public ra9(ca9 ca9Var, List list, String str, Double d, String str2, Boolean bool) {
        ca9Var.getClass();
        this.a = ca9Var;
        this.b = list;
        this.c = str;
        this.d = d;
        this.e = str2;
        this.f = bool;
    }

    public /* synthetic */ ra9(ca9 ca9Var, ArrayList arrayList, String str, Double d, String str2) {
        this(ca9Var, arrayList, str, d, str2, null);
    }
}
