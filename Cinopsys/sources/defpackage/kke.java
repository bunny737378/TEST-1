package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kke {
    public final String a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public kke(String str, String str2, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kke)) {
            return false;
        }
        kke kkeVar = (kke) obj;
        return this.a.equals(kkeVar.a) && this.b == kkeVar.b && e77.i(this.c, kkeVar.c) && this.d == kkeVar.d;
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "MonthDay(label=" + this.a + ", active=" + this.b + ", posterUrl=" + this.c + ", future=" + this.d + ")";
    }
}
