package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f35 {
    public final wxf a;
    public final cz2 b;

    public f35(wxf wxfVar, cz2 cz2Var) {
        this.a = wxfVar;
        this.b = cz2Var;
    }

    public final Object a() {
        return this.a;
    }

    public final vt5 b() {
        return this.b;
    }

    public final Object c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f35) {
            f35 f35Var = (f35) obj;
            return e77.i(this.a, f35Var.a) && this.b == f35Var.b;
        }
        return false;
    }

    public final int hashCode() {
        wxf wxfVar = this.a;
        return this.b.hashCode() + ((wxfVar == null ? 0 : wxfVar.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.a + ", transition=" + this.b + ")";
    }
}
