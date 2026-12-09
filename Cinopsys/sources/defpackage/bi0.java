package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bi0 extends ph0 {
    public final String F;
    public final String G;
    public final String H;

    public bi0(String str, String str2, String str3) {
        str.getClass();
        this.F = str;
        this.G = str2;
        this.H = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bi0)) {
            return false;
        }
        bi0 bi0Var = (bi0) obj;
        return e77.i(this.F, bi0Var.F) && this.G.equals(bi0Var.G) && this.H.equals(bi0Var.H);
    }

    public final int hashCode() {
        return this.H.hashCode() + bjb.e(this.F.hashCode() * 31, 31, this.G);
    }

    public final String toString() {
        return tb2.q(tb2.t("AstLinkReferenceDefinition(label=", this.F, ", destination=", this.G, ", title="), this.H, ")");
    }
}
