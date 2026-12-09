package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jte implements lwe {
    public final String a;
    public final boolean b;

    public jte(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jte)) {
            return false;
        }
        jte jteVar = (jte) obj;
        return this.a.equals(jteVar.a) && this.b == jteVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CompleteFromWatchlist(watchedAt=" + this.a + ", useEpisodeAirDates=" + this.b + ")";
    }
}
