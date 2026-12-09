package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class sub {
    public final tub a;
    public final bz1 b;
    public final nz1 c;
    public final kb0 d;
    public final String e;
    public final uy1 f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final Set j;
    public final String k;

    public sub(tub tubVar, bz1 bz1Var, nz1 nz1Var, kb0 kb0Var, String str, uy1 uy1Var, boolean z, boolean z2, boolean z3, Set set, String str2) {
        this.a = tubVar;
        this.b = bz1Var;
        this.c = nz1Var;
        this.d = kb0Var;
        this.e = str;
        this.f = uy1Var;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = set;
        this.k = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sub)) {
            return false;
        }
        sub subVar = (sub) obj;
        return this.a == subVar.a && this.b == subVar.b && this.c == subVar.c && this.d == subVar.d && this.e.equals(subVar.e) && e77.i(this.f, subVar.f) && this.g == subVar.g && this.h == subVar.h && this.i == subVar.i && this.j.equals(subVar.j) && e77.i(this.k, subVar.k);
    }

    public final int hashCode() {
        int iE = bjb.e((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e);
        uy1 uy1Var = this.f;
        int iHashCode = (this.j.hashCode() + tb2.d(tb2.d(tb2.d((iE + (uy1Var == null ? 0 : uy1Var.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i)) * 31;
        String str = this.k;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileCardOptions(design=");
        sb.append(this.a);
        sb.append(", format=");
        sb.append(this.b);
        sb.append(", theme=");
        sb.append(this.c);
        sb.append(", language=");
        sb.append(this.d);
        sb.append(", appIcon=");
        sb.append(this.e);
        sb.append(", accent=");
        sb.append(this.f);
        sb.append(", premium=");
        ee6.t(sb, this.g, ", identity=", this.h, ", qr=");
        sb.append(this.i);
        sb.append(", hiddenQr=");
        sb.append(this.j);
        sb.append(", backgroundUrl=");
        return tb2.q(sb, this.k, ")");
    }
}
