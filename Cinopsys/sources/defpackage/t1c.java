package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t1c implements z2c {
    public final int a;

    public t1c(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t1c) && this.a == ((t1c) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ShowEpisodeRewatchSheet(episodeNumber=", ")");
    }
}
