package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uvd implements ywd {
    public final int a;

    public uvd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uvd) && this.a == ((uvd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "PickEpisodeWatchDate(episodeNumber=", ")");
    }
}
