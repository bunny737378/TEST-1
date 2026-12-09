package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c0g implements uc2 {
    public static final b0g Companion = new b0g();
    public static final zj7[] c = {null, e77.H(ip7.t, new anf(10))};
    public final String a;
    public final i0g b;

    public /* synthetic */ c0g(int i, String str, i0g i0gVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, a0g.a.e());
            throw null;
        }
        this.a = str;
        this.b = i0gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0g)) {
            return false;
        }
        c0g c0gVar = (c0g) obj;
        return e77.i(this.a, c0gVar.a) && this.b == c0gVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SocialListKey(userSlug=" + this.a + ", listType=" + this.b + ")";
    }

    public c0g(String str, i0g i0gVar) {
        str.getClass();
        this.a = str;
        this.b = i0gVar;
    }
}
