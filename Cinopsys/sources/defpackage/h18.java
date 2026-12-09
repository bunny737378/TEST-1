package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h18 {
    public final deb a;
    public final deb b;
    public final deb c;

    public h18(deb debVar, deb debVar2, deb debVar3) {
        debVar.getClass();
        debVar2.getClass();
        debVar3.getClass();
        this.a = debVar;
        this.b = debVar2;
        this.c = debVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h18)) {
            return false;
        }
        h18 h18Var = (h18) obj;
        return e77.i(this.a, h18Var.a) && e77.i(this.b, h18Var.b) && e77.i(this.c, h18Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ee6.f(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SeasonEpisodeKeys(watched=" + this.a + ", watching=" + this.b + ", watchlisted=" + this.c + ")";
    }
}
