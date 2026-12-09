package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ty7 implements gz7 {
    public final int a;

    public ty7(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ty7) && this.a == ((ty7) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ShowEpisodeRewatchSheet(episodeNumber=", ")");
    }
}
