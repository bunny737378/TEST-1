package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l8g {
    public final et5 a;
    public final gt5 b;
    public final ut5 c;
    public final ut5 d;
    public final et5 e;

    public l8g(et5 et5Var, gt5 gt5Var, ut5 ut5Var, ut5 ut5Var2, et5 et5Var2) {
        et5Var.getClass();
        gt5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        et5Var2.getClass();
        this.a = et5Var;
        this.b = gt5Var;
        this.c = ut5Var;
        this.d = ut5Var2;
        this.e = et5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l8g)) {
            return false;
        }
        l8g l8gVar = (l8g) obj;
        return e77.i(this.a, l8gVar.a) && e77.i(this.b, l8gVar.b) && e77.i(this.c, l8gVar.c) && e77.i(this.d, l8gVar.d) && e77.i(this.e, l8gVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StatsNavigation(onBackClick=" + this.a + ", onPersonClick=" + this.b + ", onMovieClick=" + this.c + ", onShowClick=" + this.d + ", onNavigateToSupport=" + this.e + ")";
    }
}
