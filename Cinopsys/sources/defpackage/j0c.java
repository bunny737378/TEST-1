package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j0c implements z2c {
    public final String a;
    public final boolean b;
    public final qk8 c;

    public j0c(String str, boolean z, qk8 qk8Var) {
        this.a = str;
        this.b = z;
        this.c = qk8Var;
    }

    public final qk8 a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0c)) {
            return false;
        }
        j0c j0cVar = (j0c) obj;
        return this.a.equals(j0cVar.a) && this.b == j0cVar.b && e77.i(this.c, j0cVar.c);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        qk8 qk8Var = this.c;
        return iD + (qk8Var == null ? 0 : qk8Var.hashCode());
    }

    public final String toString() {
        return "ConfirmEpisodeWatched(watchedAt=" + this.a + ", useEpisodeAirDates=" + this.b + ", markPreviousScope=" + this.c + ")";
    }
}
