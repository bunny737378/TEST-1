package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hy5 {
    public final t7e a;
    public final long b;
    public final long c;
    public final float d;
    public final boolean e;

    public hy5(t7e t7eVar, long j, long j2, float f, boolean z) {
        this.a = t7eVar;
        this.b = j;
        this.c = j2;
        this.d = f;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hy5)) {
            return false;
        }
        hy5 hy5Var = (hy5) obj;
        return this.a.equals(hy5Var.a) && rma.c(this.b, hy5Var.b) && ysf.a(this.c, hy5Var.c) && Float.compare(this.d, hy5Var.d) == 0 && this.e == hy5Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + fk2.b(this.d, bjb.d(bjb.d(this.a.hashCode() * 961, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        String strK = rma.k(this.b);
        String strE = ysf.e(this.c);
        StringBuilder sb = new StringBuilder("GlassBlurEffectKey(plan=");
        sb.append(this.a);
        sb.append(", progressive=null, maskOrigin=");
        sb.append(strK);
        sb.append(", maskSize=");
        sb.append(strE);
        sb.append(", maskCoordinateScale=");
        sb.append(this.d);
        sb.append(", sourceIsOpaque=");
        return lra.r(sb, this.e, ")");
    }
}
