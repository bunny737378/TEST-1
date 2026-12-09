package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b1j extends f1j {
    public final String a;
    public final String b;
    public final String c;

    public b1j(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1j)) {
            return false;
        }
        b1j b1jVar = (b1j) obj;
        return this.a.equals(b1jVar.a) && this.b.equals(b1jVar.b) && this.c.equals(b1jVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("Custom(isoDateTime=", this.a, ", displayDate=", this.b, ", displayTime="), this.c, ")");
    }
}
