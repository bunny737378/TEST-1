package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rgc {
    public final String a;
    public final int b;
    public final String c;

    public rgc(int i, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final int a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rgc)) {
            return false;
        }
        rgc rgcVar = (rgc) obj;
        return e77.i(this.a, rgcVar.a) && this.b == rgcVar.b && e77.i(this.c, rgcVar.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(b3.n("ProviderInfo(providerName=", this.b, this.a, ", providerId=", ", logoPath="), this.c, ")");
    }
}
