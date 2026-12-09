package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b9i {
    public static final a9i Companion = new a9i();
    public final int a;
    public final y8i b;

    public /* synthetic */ b9i(int i, int i2, y8i y8iVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, z8i.a.e());
            throw null;
        }
        this.a = i2;
        this.b = y8iVar;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9i)) {
            return false;
        }
        b9i b9iVar = (b9i) obj;
        return this.a == b9iVar.a && e77.i(this.b, b9iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TraktSeasonMinimal(number=" + this.a + ", ids=" + this.b + ")";
    }
}
