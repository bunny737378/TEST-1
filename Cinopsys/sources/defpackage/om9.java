package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class om9 extends iqi {
    public final k1b e;

    public om9(k1b k1bVar) {
        super(t9h.b, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof om9) {
            return this.e == ((om9) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
