package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dv7 {
    public final c5h a;
    public final t5h b;
    public final t5h c;
    public final long d;
    public final long e;

    public dv7(c5h c5hVar, t5h t5hVar, t5h t5hVar2, long j, long j2) {
        c5hVar.getClass();
        this.a = c5hVar;
        this.b = t5hVar;
        this.c = t5hVar2;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv7)) {
            return false;
        }
        dv7 dv7Var = (dv7) obj;
        return e77.i(this.a, dv7Var.a) && this.b.equals(dv7Var.b) && this.c.equals(dv7Var.c) && ili.a(this.d, dv7Var.d) && ili.a(this.e, dv7Var.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + bjb.d(bvc.g(this.c, bvc.g(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        String strI = wl2.i(this.d);
        String strI2 = wl2.i(this.e);
        StringBuilder sb = new StringBuilder("LineText(measurer=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", tick=");
        sb.append(this.c);
        sb.append(", ink=");
        sb.append(strI);
        sb.append(", inkSecondary=");
        return tb2.q(sb, strI2, ")");
    }
}
