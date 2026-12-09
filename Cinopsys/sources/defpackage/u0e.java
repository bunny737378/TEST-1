package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u0e extends iqi {
    public final k1b e;

    public u0e(k1b k1bVar) {
        super(t9h.c, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u0e) {
            return this.e == ((u0e) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
