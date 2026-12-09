package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uj0 {
    public final int a;
    public final v2 b;
    public final tdb c;

    public uj0(int i, v2 v2Var, tdb tdbVar) {
        v2Var.getClass();
        tdbVar.getClass();
        this.a = i;
        this.b = v2Var;
        this.c = tdbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj0)) {
            return false;
        }
        uj0 uj0Var = (uj0) obj;
        return this.a == uj0Var.a && e77.i(this.b, uj0Var.b) && e77.i(this.c, uj0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ee6.e(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "AtlasBlock(count=" + this.a + ", rows=" + this.b + ", lit=" + this.c + ")";
    }
}
