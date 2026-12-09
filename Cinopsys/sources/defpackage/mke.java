package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mke {
    public final String a;
    public final String b;
    public final String c;

    public mke(String str, String str2, String str3) {
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mke)) {
            return false;
        }
        mke mkeVar = (mke) obj;
        return this.a.equals(mkeVar.a) && this.b.equals(mkeVar.b) && e77.i(this.c, mkeVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("QrCode(label=", this.a, ", url=", this.b, ", service="), this.c, ")");
    }
}
