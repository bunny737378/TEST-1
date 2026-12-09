package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class emc implements ati {
    public final bg2 a;
    public final m64 b;
    public final boolean c;

    public emc(bg2 bg2Var, m64 m64Var, boolean z) {
        this.a = bg2Var;
        this.b = m64Var;
        this.c = z;
    }

    @Override // defpackage.ati
    public final boolean a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof emc)) {
            return false;
        }
        emc emcVar = (emc) obj;
        return this.a.equals(emcVar.a) && e77.i(this.b, emcVar.b) && this.c == emcVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m64 m64Var = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (m64Var == null ? 0 : m64Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryPurchasesUseCaseParams(dateProvider=");
        sb.append(this.a);
        sb.append(", diagnosticsTrackerIfEnabled=");
        sb.append(this.b);
        sb.append(", appInBackground=");
        return bvc.l(sb, this.c, ')');
    }
}
