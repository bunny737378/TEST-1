package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fl6 extends iqi {
    public final k1b e;

    public fl6(k1b k1bVar) {
        super(t9h.a, k1bVar == k1b.t ? 2 : 1, k1bVar == k1b.u ? 2 : null);
        this.e = k1bVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fl6) {
            return this.e == ((fl6) obj).e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
