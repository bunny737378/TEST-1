package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bvd implements ywd {
    public final int a;

    public bvd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bvd) && this.a == ((bvd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "DeleteEpisodeNote(episodeNumber=", ")");
    }
}
