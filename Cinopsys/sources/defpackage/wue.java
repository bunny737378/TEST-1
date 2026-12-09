package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wue implements lwe {
    public final int a;
    public final String b;
    public final boolean c;

    public wue(int i, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wue)) {
            return false;
        }
        wue wueVar = (wue) obj;
        return this.a == wueVar.a && this.b.equals(wueVar.b) && this.c == wueVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return lra.r(tb2.s("MarkSeasonWatched(seasonNumber=", this.a, ", watchedAt=", this.b, ", useEpisodeAirDates="), this.c, ")");
    }
}
