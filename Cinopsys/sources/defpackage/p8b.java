package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class p8b {
    public static final o8b Companion = new o8b();
    public final f4g a;
    public final t11 b;
    public final z9g c;
    public final ja6 d;

    public /* synthetic */ p8b(int i, f4g f4gVar, t11 t11Var, z9g z9gVar, ja6 ja6Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, n8b.a.e());
            throw null;
        }
        this.a = f4gVar;
        this.b = t11Var;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = z9gVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = ja6Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p8b)) {
            return false;
        }
        p8b p8bVar = (p8b) obj;
        return e77.i(this.a, p8bVar.a) && e77.i(this.b, p8bVar.b) && e77.i(this.c, p8bVar.c) && e77.i(this.d, p8bVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        z9g z9gVar = this.c;
        int iHashCode2 = (iHashCode + (z9gVar == null ? 0 : z9gVar.a.hashCode())) * 31;
        ja6 ja6Var = this.d;
        return iHashCode2 + (ja6Var != null ? ja6Var.a.hashCode() : 0);
    }

    public final String toString() {
        return "PaywallComponentsConfig(stack=" + this.a + ", background=" + this.b + ", stickyFooter=" + this.c + ", header=" + this.d + ')';
    }
}
