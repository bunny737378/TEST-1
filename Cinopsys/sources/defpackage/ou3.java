package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ou3 {
    public final u4h a;
    public final long b;
    public final long c;

    public ou3(u4h u4hVar, long j, long j2) {
        this.a = u4hVar;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou3)) {
            return false;
        }
        ou3 ou3Var = (ou3) obj;
        return this.a.equals(ou3Var.a) && ili.a(this.b, ou3Var.b) && ili.a(this.c, ou3Var.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strI = wl2.i(this.b);
        String strI2 = wl2.i(this.c);
        StringBuilder sb = new StringBuilder("DayNumber(layout=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append(strI);
        sb.append(", dimmedColor=");
        return tb2.q(sb, strI2, ")");
    }
}
