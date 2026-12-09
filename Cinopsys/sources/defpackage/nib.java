package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nib {
    public final int a;
    public final u4h b;
    public final float c;
    public final long d;

    public nib(int i, u4h u4hVar, float f, long j) {
        this.a = i;
        this.b = u4hVar;
        this.c = f;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nib)) {
            return false;
        }
        nib nibVar = (nib) obj;
        return this.a == nibVar.a && this.b.equals(nibVar.b) && Float.compare(this.c, nibVar.c) == 0 && ili.a(this.d, nibVar.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + fk2.b(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PlacedLabel(index=" + this.a + ", layout=" + this.b + ", left=" + this.c + ", color=" + wl2.i(this.d) + ")";
    }
}
