package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vue implements lwe {
    public final String a;
    public final boolean b;

    public vue(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vue)) {
            return false;
        }
        vue vueVar = (vue) obj;
        return this.a.equals(vueVar.a) && this.b == vueVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MarkRemainingWatched(watchedAt=" + this.a + ", useEpisodeAirDates=" + this.b + ")";
    }
}
