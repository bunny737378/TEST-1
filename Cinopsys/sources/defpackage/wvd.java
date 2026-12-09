package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wvd implements ywd {
    public final int a;

    public wvd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wvd) && this.a == ((wvd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "RemoveEpisodeRating(episodeNumber=", ")");
    }
}
