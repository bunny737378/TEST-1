package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class abh {
    public static final zah Companion = new zah();
    public final int a;
    public final l1b b;
    public final bn2 c;

    public /* synthetic */ abh(int i, int i2, l1b l1bVar, bn2 bn2Var) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, yah.a.e());
            throw null;
        }
        this.a = i2;
        this.b = l1bVar;
        this.c = bn2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof abh)) {
            return false;
        }
        abh abhVar = (abh) obj;
        return this.a == abhVar.a && e77.i(this.b, abhVar.b) && e77.i(this.c, abhVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a * 31)) * 31);
    }

    public final String toString() {
        return "Connector(width=" + this.a + ", margin=" + this.b + ", color=" + this.c + ')';
    }
}
