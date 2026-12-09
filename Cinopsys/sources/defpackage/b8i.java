package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b8i {
    public static final a8i Companion = new a8i();
    public final String a;
    public final String b;

    public /* synthetic */ b8i(int i, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, z7i.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8i)) {
            return false;
        }
        b8i b8iVar = (b8i) obj;
        return e77.i(this.a, b8iVar.a) && e77.i(this.b, b8iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("TraktRevokeTokenRequest(token=", this.a, ", clientId=", this.b, ")");
    }

    public b8i(String str) {
        this.a = str;
        this.b = "63e1b6124746c9cb7510327722ea48579f667417641b37802b217ab7b142896e";
    }
}
