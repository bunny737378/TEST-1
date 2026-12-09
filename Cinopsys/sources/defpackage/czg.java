package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class czg {
    public final b40 a;
    public b40 b;
    public boolean c = false;
    public s1a d = null;

    public czg(b40 b40Var, b40 b40Var2) {
        this.a = b40Var;
        this.b = b40Var2;
    }

    public final s1a a() {
        return this.d;
    }

    public final b40 b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(s1a s1aVar) {
        this.d = s1aVar;
    }

    public final void e(boolean z) {
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof czg)) {
            return false;
        }
        czg czgVar = (czg) obj;
        return e77.i(this.a, czgVar.a) && e77.i(this.b, czgVar.b) && this.c == czgVar.c && e77.i(this.d, czgVar.d);
    }

    public final void f(b40 b40Var) {
        this.b = b40Var;
    }

    public final int hashCode() {
        int iD = tb2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        s1a s1aVar = this.d;
        return iD + (s1aVar == null ? 0 : s1aVar.hashCode());
    }

    public final String toString() {
        b40 b40Var = this.b;
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) b40Var) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ")";
    }
}
