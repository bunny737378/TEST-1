package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vvd implements ywd {
    public final int a;

    public vvd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vvd) && this.a == ((vvd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "PrepareForCommentsNavigation(currentEpisodeIndex=", ")");
    }
}
