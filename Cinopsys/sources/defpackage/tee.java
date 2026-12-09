package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tee implements pfe {
    public final v4c a;

    public tee(v4c v4cVar) {
        this.a = v4cVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof tee) && this.a == ((tee) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetNextEpisodeType(type=" + this.a + ")";
    }
}
