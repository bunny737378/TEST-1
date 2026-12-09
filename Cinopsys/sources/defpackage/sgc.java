package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sgc {
    public final int a;
    public final int b;
    public final String c;
    public final int d;

    public sgc(int i, int i2, int i3, String str) {
        str.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sgc)) {
            return false;
        }
        sgc sgcVar = (sgc) obj;
        return this.a == sgcVar.a && this.b == sgcVar.b && e77.i(this.c, sgcVar.c) && this.d == sgcVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.e(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ProviderLogoRow(tmdbId=", ", providerId=", ", logoPath=");
        sbS.append(this.c);
        sbS.append(", displayPriority=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
