package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e3j {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public e3j(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3j)) {
            return false;
        }
        e3j e3jVar = (e3j) obj;
        return this.a == e3jVar.a && this.b == e3jVar.b && this.c == e3jVar.c && this.d == e3jVar.d && this.e == e3jVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "Divergence(watchedEpisodesWithoutPlay=", ", playsWithoutWatchedEpisode=", ", watchedMoviesWithoutPlay=");
        lra.B(sbS, this.c, ", showsWithStaleCompletedEpisodes=", this.d, ", strandedPlays=");
        return bjb.r(sbS, this.e, ")");
    }
}
