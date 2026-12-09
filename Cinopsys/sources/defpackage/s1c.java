package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s1c implements z2c {
    public final int a;

    public s1c(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s1c) && this.a == ((s1c) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ShowEpisodeNoteSheet(episodeNumber=", ")");
    }
}
