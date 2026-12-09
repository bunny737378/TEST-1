package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hwd implements ywd {
    public final int a;

    public hwd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hwd) && this.a == ((hwd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ShowEpisodeRewatchSheet(episodeNumber=", ")");
    }
}
