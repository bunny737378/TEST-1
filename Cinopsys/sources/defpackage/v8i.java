package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v8i {
    public static final u8i Companion = new u8i();
    public final int a;
    public final y8i b;

    public /* synthetic */ v8i(int i, int i2, y8i y8iVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, t8i.a.e());
            throw null;
        }
        this.a = i2;
        this.b = y8iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8i)) {
            return false;
        }
        v8i v8iVar = (v8i) obj;
        return this.a == v8iVar.a && e77.i(this.b, v8iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TraktSeasonBasic(number=" + this.a + ", ids=" + this.b + ")";
    }
}
