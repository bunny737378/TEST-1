package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xlc implements ati {
    public final bg2 a;
    public final m64 b;
    public final Set c;
    public final ntb d;
    public final boolean e;

    public xlc(bg2 bg2Var, m64 m64Var, Set set, ntb ntbVar, boolean z) {
        ntbVar.getClass();
        this.a = bg2Var;
        this.b = m64Var;
        this.c = set;
        this.d = ntbVar;
        this.e = z;
    }

    @Override // defpackage.ati
    public final boolean a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xlc)) {
            return false;
        }
        xlc xlcVar = (xlc) obj;
        return this.a.equals(xlcVar.a) && e77.i(this.b, xlcVar.b) && this.c.equals(xlcVar.c) && this.d == xlcVar.d && this.e == xlcVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m64 m64Var = this.b;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (m64Var == null ? 0 : m64Var.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryProductDetailsUseCaseParams(dateProvider=");
        sb.append(this.a);
        sb.append(", diagnosticsTrackerIfEnabled=");
        sb.append(this.b);
        sb.append(", productIds=");
        sb.append(this.c);
        sb.append(", productType=");
        sb.append(this.d);
        sb.append(", appInBackground=");
        return bvc.l(sb, this.e, ')');
    }
}
