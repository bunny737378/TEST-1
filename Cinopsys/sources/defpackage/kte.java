package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kte implements lwe {
    public final String a;
    public final boolean b;
    public final qk8 c;

    public kte(String str, boolean z, qk8 qk8Var) {
        this.a = str;
        this.b = z;
        this.c = qk8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kte)) {
            return false;
        }
        kte kteVar = (kte) obj;
        return this.a.equals(kteVar.a) && this.b == kteVar.b && e77.i(this.c, kteVar.c);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        qk8 qk8Var = this.c;
        return iD + (qk8Var == null ? 0 : qk8Var.hashCode());
    }

    public final String toString() {
        return "ConfirmEpisodeWatchedWithDate(watchedAt=" + this.a + ", useEpisodeAirDates=" + this.b + ", markPreviousScope=" + this.c + ")";
    }
}
