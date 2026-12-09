package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ik4 {
    public final rk4 a;
    public final i1g b;
    public final String c;

    public ik4(rk4 rk4Var, i1g i1gVar, String str) {
        this.a = rk4Var;
        this.b = i1gVar;
        this.c = str;
    }

    public static ik4 a(ik4 ik4Var, rk4 rk4Var, i1g i1gVar, String str, int i) {
        if ((i & 1) != 0) {
            rk4Var = ik4Var.a;
        }
        if ((i & 2) != 0) {
            i1gVar = ik4Var.b;
        }
        if ((i & 4) != 0) {
            str = ik4Var.c;
        }
        ik4Var.getClass();
        rk4Var.getClass();
        i1gVar.getClass();
        str.getClass();
        return new ik4(rk4Var, i1gVar, str);
    }

    public final i1g b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik4)) {
            return false;
        }
        ik4 ik4Var = (ik4) obj;
        return this.a == ik4Var.a && this.b == ik4Var.b && e77.i(this.c, ik4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DroppedFilterState(sortOption=");
        sb.append(this.a);
        sb.append(", sortDirection=");
        sb.append(this.b);
        sb.append(", searchQuery=");
        return tb2.q(sb, this.c, ")");
    }

    public /* synthetic */ ik4() {
        this(rk4.q, i1g.t, "");
    }
}
