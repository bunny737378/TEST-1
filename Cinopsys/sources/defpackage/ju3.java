package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ju3 extends iqi {
    public final k1b e;

    public ju3(k1b k1bVar) {
        super(nq3.a, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ju3) {
            return this.e == ((ju3) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
