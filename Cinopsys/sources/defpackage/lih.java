package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lih {
    public static final kih Companion = new kih();
    public final int a;
    public final String b;

    public /* synthetic */ lih(int i, int i2, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, jih.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lih)) {
            return false;
        }
        lih lihVar = (lih) obj;
        return this.a == lihVar.a && e77.i(this.b, lihVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("TmdbGenre(id=", this.a, ", name=", this.b, ")");
    }
}
