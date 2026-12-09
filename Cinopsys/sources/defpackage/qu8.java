package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qu8 {
    public static final pu8 Companion = new pu8();
    public final String a;
    public final boolean b;

    public /* synthetic */ qu8(int i, String str, boolean z) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, ou8.a.e());
            throw null;
        }
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu8)) {
            return false;
        }
        qu8 qu8Var = (qu8) obj;
        return e77.i(this.a, qu8Var.a) && this.b == qu8Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MdblistListCreateRequest(name=" + this.a + ", isPrivate=" + this.b + ")";
    }

    public qu8(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }
}
