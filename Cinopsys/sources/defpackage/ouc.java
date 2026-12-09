package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ouc {
    public static final ouc c = new ouc(ayc.h0(ytc.a), deb.v);
    public final mx6 a;
    public final deb b;

    public ouc(mx6 mx6Var, deb debVar) {
        mx6Var.getClass();
        debVar.getClass();
        this.a = mx6Var;
        this.b = debVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ouc)) {
            return false;
        }
        ouc oucVar = (ouc) obj;
        return e77.i(this.a, oucVar.a) && this.b.equals(oucVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RatingSourcePrefs(order=" + this.a + ", disabled=" + this.b + ")";
    }
}
