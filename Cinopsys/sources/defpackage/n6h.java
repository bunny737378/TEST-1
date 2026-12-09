package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class n6h {
    public static final m6h Companion = new m6h();
    public final gw6 a;
    public final gw6 b;

    public /* synthetic */ n6h(int i, gw6 gw6Var, gw6 gw6Var2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, l6h.a.e());
            throw null;
        }
        this.a = gw6Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = gw6Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6h)) {
            return false;
        }
        n6h n6hVar = (n6h) obj;
        return e77.i(this.a, n6hVar.a) && e77.i(this.b, n6hVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        gw6 gw6Var = this.b;
        return iHashCode + (gw6Var == null ? 0 : gw6Var.hashCode());
    }

    public final String toString() {
        return "ThemeImageUrls(light=" + this.a + ", dark=" + this.b + ')';
    }
}
