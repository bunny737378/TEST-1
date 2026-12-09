package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cmc implements ati {
    public final bg2 a;
    public final m64 b;
    public final boolean c;
    public final String d;

    public cmc(bg2 bg2Var, m64 m64Var, String str, boolean z) {
        this.a = bg2Var;
        this.b = m64Var;
        this.c = z;
        this.d = str;
    }

    @Override // defpackage.ati
    public final boolean a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cmc)) {
            return false;
        }
        cmc cmcVar = (cmc) obj;
        return this.a.equals(cmcVar.a) && e77.i(this.b, cmcVar.b) && this.c == cmcVar.c && this.d.equals(cmcVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m64 m64Var = this.b;
        return this.d.hashCode() + tb2.d((iHashCode + (m64Var == null ? 0 : m64Var.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryPurchasesByTypeUseCaseParams(dateProvider=");
        sb.append(this.a);
        sb.append(", diagnosticsTrackerIfEnabled=");
        sb.append(this.b);
        sb.append(", appInBackground=");
        sb.append(this.c);
        sb.append(", productType=");
        return tb2.p(sb, this.d, ')');
    }
}
