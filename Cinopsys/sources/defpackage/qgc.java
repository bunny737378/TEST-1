package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qgc {
    public final int a;
    public final String b;
    public final String c;

    public qgc(int i, String str, String str2) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qgc)) {
            return false;
        }
        qgc qgcVar = (qgc) obj;
        return this.a == qgcVar.a && e77.i(this.b, qgcVar.b) && e77.i(this.c, qgcVar.c);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(tb2.s("ProviderCellData(providerId=", this.a, ", providerName=", this.b, ", logoUrl="), this.c, ")");
    }
}
