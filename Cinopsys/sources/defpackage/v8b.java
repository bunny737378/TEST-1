package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v8b {
    public static final u8b Companion = new u8b();
    public final y8b a;
    public final y8b b;

    public /* synthetic */ v8b(int i, y8b y8bVar, y8b y8bVar2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, t8b.a.e());
            throw null;
        }
        this.a = y8bVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = y8bVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8b)) {
            return false;
        }
        v8b v8bVar = (v8b) obj;
        return e77.i(this.a, v8bVar.a) && e77.i(this.b, v8bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        y8b y8bVar = this.b;
        return iHashCode + (y8bVar == null ? 0 : y8bVar.hashCode());
    }

    public final String toString() {
        return "ColorInformation(light=" + this.a + ", dark=" + this.b + ')';
    }
}
