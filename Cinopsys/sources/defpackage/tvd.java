package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tvd implements ywd {
    public final String a;
    public final boolean b;

    public tvd(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tvd)) {
            return false;
        }
        tvd tvdVar = (tvd) obj;
        return this.a.equals(tvdVar.a) && this.b == tvdVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MarkRemainingWatched(watchedAt=" + this.a + ", useEpisodeAirDates=" + this.b + ")";
    }
}
