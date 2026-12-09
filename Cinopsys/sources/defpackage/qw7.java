package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qw7 {
    public final String a;
    public final List b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final String j;
    public final n58 k;

    public qw7(String str, List list, boolean z, String str2, String str3, String str4, String str5, int i, String str6, n58 n58Var, int i2) {
        boolean z2 = (i2 & 4) == 0;
        z = (i2 & 8) != 0 ? false : z;
        str2 = (i2 & 16) != 0 ? null : str2;
        str3 = (i2 & 32) != 0 ? null : str3;
        str4 = (i2 & 64) != 0 ? null : str4;
        str5 = (i2 & 128) != 0 ? null : str5;
        i = (i2 & 256) != 0 ? 0 : i;
        str6 = (i2 & 512) != 0 ? null : str6;
        n58Var = (i2 & 1024) != 0 ? null : n58Var;
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = z2;
        this.d = z;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = i;
        this.j = str6;
        this.k = n58Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw7)) {
            return false;
        }
        qw7 qw7Var = (qw7) obj;
        return e77.i(this.a, qw7Var.a) && e77.i(this.b, qw7Var.b) && this.c == qw7Var.c && this.d == qw7Var.d && e77.i(this.e, qw7Var.e) && e77.i(this.f, qw7Var.f) && e77.i(this.g, qw7Var.g) && e77.i(this.h, qw7Var.h) && this.i == qw7Var.i && e77.i(this.j, qw7Var.j) && e77.i(this.k, qw7Var.k);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(bjb.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iB = bjb.b(this.i, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.j;
        int iHashCode4 = (iB + (str5 == null ? 0 : str5.hashCode())) * 31;
        n58 n58Var = this.k;
        return iHashCode4 + (n58Var != null ? n58Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListCardInfo(name=");
        sb.append(this.a);
        sb.append(", posters=");
        sb.append(this.b);
        sb.append(", isSmart=");
        ee6.t(sb, this.c, ", isPrivate=", this.d, ", owner=");
        tb2.A(sb, this.e, ", detail=", this.f, ", description=");
        tb2.A(sb, this.g, ", footnote=", this.h, ", newItems=");
        fk2.u(this.i, ", lockedNote=", this.j, ", progress=", sb);
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
