package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class qij extends uij {
    public final int a;
    public final String b;

    public qij(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.uij
    public final String a() {
        return this.b;
    }

    @Override // defpackage.uij
    public final int b() {
        return this.a;
    }

    public final boolean c() {
        Set set = vij.a;
        return ql2.E0(vij.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qij)) {
            return false;
        }
        qij qijVar = (qij) obj;
        return this.a == qijVar.a && e77.i(this.b, qijVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("RateLimited(status=", this.a, ", code=", this.b, ")");
    }
}
