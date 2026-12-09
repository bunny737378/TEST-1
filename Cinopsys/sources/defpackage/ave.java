package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ave implements lwe {
    public final int a;
    public final int b;

    public ave(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ave)) {
            return false;
        }
        ave aveVar = (ave) obj;
        return this.a == aveVar.a && this.b == aveVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "PickProgressEpisodeDate(seasonNumber=", ", episodeNumber=", ")");
    }
}
