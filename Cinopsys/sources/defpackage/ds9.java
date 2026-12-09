package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ds9 extends iqi {
    public final k1b e;

    public ds9(k1b k1bVar) {
        super(igk.b, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ds9) {
            return this.e == ((ds9) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
