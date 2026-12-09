package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gvg {
    public final gt5 a;
    public final et5 b;
    public final fme c;
    public final et5 d;
    public final et5 e;
    public final et5 f;

    public gvg(gt5 gt5Var, et5 et5Var, fme fmeVar, et5 et5Var2, et5 et5Var3, et5 et5Var4) {
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var4.getClass();
        this.a = gt5Var;
        this.b = et5Var;
        this.c = fmeVar;
        this.d = et5Var2;
        this.e = et5Var3;
        this.f = et5Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gvg) {
            gvg gvgVar = (gvg) obj;
            if (e77.i(this.a, gvgVar.a) && e77.i(this.b, gvgVar.b) && this.c == gvgVar.c && e77.i(this.d, gvgVar.d) && e77.i(this.e, gvgVar.e) && e77.i(this.f, gvgVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = fk2.c((this.c.hashCode() + fk2.c(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
        et5 et5Var = this.e;
        return this.f.hashCode() + ((iC + (et5Var == null ? 0 : et5Var.hashCode())) * 31);
    }

    public final String toString() {
        return "SynopsisCallbacks(onAction=" + this.a + ", onCommentsClick=" + this.b + ", onLinksClick=" + this.c + ", onOpenArtworkPicker=" + this.d + ", onViewHistoryClick=" + this.e + ", onAddToListClick=" + this.f + ")";
    }
}
