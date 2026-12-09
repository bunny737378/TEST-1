package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pzb implements z2c {
    public final a1a a;

    public pzb(a1a a1aVar) {
        a1aVar.getClass();
        this.a = a1aVar;
    }

    public final a1a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pzb) && this.a == ((pzb) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeMovieSubTab(subTab=" + this.a + ")";
    }
}
