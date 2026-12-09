package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ebd {
    public final int a;
    public final po5 b;
    public final ko5 c;

    public ebd(int i, po5 po5Var, ko5 ko5Var) {
        this.a = i;
        this.b = po5Var;
        this.c = ko5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ebd)) {
            return false;
        }
        ebd ebdVar = (ebd) obj;
        return this.a == ebdVar.a && e77.i(this.b, ebdVar.b) && this.c.equals(ebdVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + (((this.a * 31) + this.b.q) * 29791);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=Normal, loadingStrategy=Blocking)";
    }
}
