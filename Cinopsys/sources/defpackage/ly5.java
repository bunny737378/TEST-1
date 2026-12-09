package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ly5 {
    public final hy5 a;
    public final float b;
    public final boolean c;
    public final boolean d;
    public final wl2 e;

    public ly5(hy5 hy5Var, float f, boolean z, boolean z2, wl2 wl2Var) {
        this.a = hy5Var;
        this.b = f;
        this.c = z;
        this.d = z2;
        this.e = wl2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly5)) {
            return false;
        }
        ly5 ly5Var = (ly5) obj;
        return e77.i(this.a, ly5Var.a) && Float.compare(this.b, ly5Var.b) == 0 && this.c == ly5Var.c && this.d == ly5Var.d && e77.i(this.e, ly5Var.e);
    }

    public final int hashCode() {
        hy5 hy5Var = this.a;
        int iD = tb2.d(tb2.d(fk2.b(this.b, (hy5Var == null ? 0 : hy5Var.hashCode()) * 31, 31), 31, this.c), 31, this.d);
        wl2 wl2Var = this.e;
        return ((iD + (wl2Var != null ? Long.hashCode(wl2Var.a) : 0)) * 29791) + 1237;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlassDepthInputKey(blur=");
        sb.append(this.a);
        sb.append(", depth=");
        sb.append(this.b);
        sb.append(", interactionOptics=");
        ee6.t(sb, this.c, ", sharpDetail=", this.d, ", backdropBackground=");
        sb.append(this.e);
        sb.append(", backdropMergedBackground=null, backdropMergedOrigin=null, merged=false)");
        return sb.toString();
    }
}
