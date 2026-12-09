package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m04 {
    public static final l04 Companion = new l04();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ m04(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, k04.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m04)) {
            return false;
        }
        m04 m04Var = (m04) obj;
        return e77.i(this.a, m04Var.a) && e77.i(this.b, m04Var.b) && e77.i(this.c, m04Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("DeleteListPayload(localId=", this.a, ", backendId=", this.b, ", slug="), this.c, ")");
    }

    public m04(String str, String str2, String str3) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
