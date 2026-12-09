package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jw8 {
    public static final iw8 Companion = new iw8();
    public final String a;
    public final boolean b;

    public /* synthetic */ jw8(int i, String str, boolean z) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, hw8.a.e());
            throw null;
        }
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw8)) {
            return false;
        }
        jw8 jw8Var = (jw8) obj;
        return e77.i(this.a, jw8Var.a) && this.b == jw8Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MdblistListUpdateRequest(name=" + this.a + ", isPrivate=" + this.b + ")";
    }

    public jw8(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }
}
