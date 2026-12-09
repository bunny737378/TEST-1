package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bte {
    public final String a;
    public final String b;
    public final String c;

    public bte(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bte)) {
            return false;
        }
        bte bteVar = (bte) obj;
        return e77.i(this.a, bteVar.a) && e77.i(this.b, bteVar.b) && e77.i(this.c, bteVar.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(tb2.t("ShowDay(showBackendId=", this.a, ", day=", this.b, ", name="), this.c, ")");
    }
}
