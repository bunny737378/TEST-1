package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gzb implements z2c {
    public final i1f a;

    public gzb(i1f i1fVar) {
        i1fVar.getClass();
        this.a = i1fVar;
    }

    public final i1f a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gzb) && this.a == ((gzb) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeAnimeSubTab(subTab=" + this.a + ")";
    }
}
