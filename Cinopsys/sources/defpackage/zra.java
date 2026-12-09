package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zra {
    public final long a;
    public final jw6 b;
    public final String c;

    public zra(long j, jw6 jw6Var, int i) {
        jw6Var = (i & 2) != 0 ? null : jw6Var;
        String str = (i & 4) == 0 ? "8" : null;
        this.a = j;
        this.b = jw6Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zra)) {
            return false;
        }
        zra zraVar = (zra) obj;
        return ili.a(this.a, zraVar.a) && e77.i(this.b, zraVar.b) && e77.i(this.c, zraVar.c);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        jw6 jw6Var = this.b;
        int iHashCode2 = (iHashCode + (jw6Var == null ? 0 : jw6Var.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String strI = wl2.i(this.a);
        StringBuilder sb = new StringBuilder("OrbitItem(color=");
        sb.append(strI);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", label=");
        return tb2.q(sb, this.c, ")");
    }
}
