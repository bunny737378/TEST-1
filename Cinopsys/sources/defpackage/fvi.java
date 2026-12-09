package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fvi extends iqi {
    public final k1b e;

    public fvi(k1b k1bVar) {
        super(yma.c, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fvi) {
            return this.e == ((fvi) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
