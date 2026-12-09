package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i9c {
    public final v2 a;
    public final tdb b;
    public final boolean c;
    public final cvg d;

    public i9c(v2 v2Var, tdb tdbVar, boolean z) {
        v2Var.getClass();
        tdbVar.getClass();
        this.a = v2Var;
        this.b = tdbVar;
        this.c = z;
        this.d = new cvg(new ok5((Object) this, (byte) 23));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9c)) {
            return false;
        }
        i9c i9cVar = (i9c) obj;
        return e77.i(this.a, i9cVar.a) && e77.i(this.b, i9cVar.b) && this.c == i9cVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fk2.f(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressSeasonEpisodes(episodes=");
        sb.append(this.a);
        sb.append(", watched=");
        sb.append(this.b);
        sb.append(", loading=");
        return lra.r(sb, this.c, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i9c(int i, v2 v2Var) {
        v2Var = (i & 1) != 0 ? dvf.t : v2Var;
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        this(v2Var, vdbVar, (i & 4) != 0);
    }
}
