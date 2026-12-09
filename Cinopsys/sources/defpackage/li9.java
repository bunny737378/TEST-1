package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class li9 {
    public final et5 a;
    public final ut5 b;
    public final ut5 c;
    public final wt5 d;

    public li9(et5 et5Var, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var) {
        et5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        wt5Var.getClass();
        this.a = et5Var;
        this.b = ut5Var;
        this.c = ut5Var2;
        this.d = wt5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li9)) {
            return false;
        }
        li9 li9Var = (li9) obj;
        return e77.i(this.a, li9Var.a) && e77.i(this.b, li9Var.b) && e77.i(this.c, li9Var.c) && e77.i(this.d, li9Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MemoriesNavigation(onBackClick=" + this.a + ", onMovieClick=" + this.b + ", onShowClick=" + this.c + ", onEpisodeClick=" + this.d + ")";
    }
}
