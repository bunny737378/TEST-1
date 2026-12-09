package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class t71 {
    public static final q71 Companion = new q71();
    public final f4g a;
    public final s71 b;
    public final xji c;

    public /* synthetic */ t71(int i, f4g f4gVar, s71 s71Var, xji xjiVar) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, p71.a.e());
            throw null;
        }
        this.a = f4gVar;
        this.b = s71Var;
        this.c = xjiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t71)) {
            return false;
        }
        t71 t71Var = (t71) obj;
        return e77.i(this.a, t71Var.a) && this.b == t71Var.b && this.c == t71Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Badge(stack=" + this.a + ", style=" + this.b + ", alignment=" + this.c + ')';
    }
}
