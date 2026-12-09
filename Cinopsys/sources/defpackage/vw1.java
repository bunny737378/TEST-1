package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vw1 {
    public final uw1 a;
    public final int b;
    public final boolean c;

    public vw1(uw1 uw1Var, int i, boolean z) {
        this.a = uw1Var;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw1)) {
            return false;
        }
        vw1 vw1Var = (vw1) obj;
        return this.a == vw1Var.a && this.b == vw1Var.b && this.c == vw1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalendarRelativeInfo(type=");
        sb.append(this.a);
        sb.append(", daysCount=");
        sb.append(this.b);
        sb.append(", needsDateSuffix=");
        return lra.r(sb, this.c, ")");
    }
}
