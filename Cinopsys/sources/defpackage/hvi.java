package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hvi extends iqi {
    public final k1b e;

    public hvi(k1b k1bVar) {
        super(yma.a, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hvi) {
            return this.e == ((hvi) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
