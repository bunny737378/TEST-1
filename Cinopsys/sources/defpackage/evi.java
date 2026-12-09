package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class evi extends iqi {
    public final k1b e;

    public evi(k1b k1bVar) {
        super(yma.b, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof evi) {
            return this.e == ((evi) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
