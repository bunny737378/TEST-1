package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wx4 {
    public final int a;
    public final boolean b;

    public wx4(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wx4)) {
            return false;
        }
        wx4 wx4Var = (wx4) obj;
        return this.a == wx4Var.a && this.b == wx4Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "EpisodeWatchedStatus(episodeNumber=" + this.a + ", isWatched=" + this.b + ")";
    }
}
