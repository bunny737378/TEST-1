package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qzb implements z2c {
    public final a1a a;

    public qzb(a1a a1aVar) {
        this.a = a1aVar;
    }

    public final a1a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qzb) && this.a == ((qzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeMovieSubTabFromPager(subTab=" + this.a + ")";
    }
}
