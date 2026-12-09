package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dwe implements lwe {
    public final int a;
    public final int b;

    public dwe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dwe)) {
            return false;
        }
        dwe dweVar = (dwe) obj;
        return this.a == dweVar.a && this.b == dweVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "ToggleProgressEpisode(seasonNumber=", ", episodeNumber=", ")");
    }
}
