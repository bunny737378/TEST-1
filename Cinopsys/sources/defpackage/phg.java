package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class phg {
    public final boolean a;
    public final Long b;
    public final boolean c;
    public final boolean d;

    public phg(boolean z, Long l, boolean z2, boolean z3) {
        this.a = z;
        this.b = l;
        this.c = z2;
        this.d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof phg)) {
            return false;
        }
        phg phgVar = (phg) obj;
        return this.a == phgVar.a && e77.i(this.b, phgVar.b) && this.c == phgVar.c && this.d == phgVar.d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Long l = this.b;
        return Boolean.hashCode(this.d) + tb2.d((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SupporterFacts(premium=");
        sb.append(this.a);
        sb.append(", since=");
        sb.append(this.b);
        sb.append(", revealed=");
        return lra.s(sb, this.c, ", lifetime=", this.d, ")");
    }
}
