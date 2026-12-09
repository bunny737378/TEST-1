package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zlc implements ati {
    public final bg2 a;
    public final m64 b;
    public final String c;
    public final boolean d;

    public zlc(bg2 bg2Var, m64 m64Var, String str, boolean z) {
        this.a = bg2Var;
        this.b = m64Var;
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.ati
    public final boolean a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zlc)) {
            return false;
        }
        zlc zlcVar = (zlc) obj;
        return this.a.equals(zlcVar.a) && e77.i(this.b, zlcVar.b) && this.c.equals(zlcVar.c) && this.d == zlcVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m64 m64Var = this.b;
        return Boolean.hashCode(this.d) + bjb.e((iHashCode + (m64Var == null ? 0 : m64Var.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryPurchaseHistoryUseCaseParams(dateProvider=");
        sb.append(this.a);
        sb.append(", diagnosticsTrackerIfEnabled=");
        sb.append(this.b);
        sb.append(", productType=");
        sb.append(this.c);
        sb.append(", appInBackground=");
        return bvc.l(sb, this.d, ')');
    }
}
