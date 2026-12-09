package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qxe {
    public final v4c a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;
    public final String g;

    public qxe(v4c v4cVar, boolean z, boolean z2, boolean z3, int i, int i2, String str) {
        v4cVar.getClass();
        this.a = v4cVar;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = i;
        this.f = i2;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxe)) {
            return false;
        }
        qxe qxeVar = (qxe) obj;
        return this.a == qxeVar.a && this.b == qxeVar.b && this.c == qxeVar.c && this.d == qxeVar.d && this.e == qxeVar.e && this.f == qxeVar.f && e77.i(this.g, qxeVar.g);
    }

    public final int hashCode() {
        int iB = bjb.b(this.f, bjb.b(this.e, tb2.d(tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31);
        String str = this.g;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CaughtUpInputs(mode=");
        sb.append(this.a);
        sb.append(", includeSpecials=");
        sb.append(this.b);
        sb.append(", hasWatchedContent=");
        ee6.t(sb, this.c, ", isFullyWatched=", this.d, ", watchedEpisodesCount=");
        lra.B(sb, this.e, ", totalAiredEpisodes=", this.f, ", lastWatchedAt=");
        return tb2.q(sb, this.g, ")");
    }
}
