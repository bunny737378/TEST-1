package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rij extends uij {
    public final int a;
    public final String b;

    public rij(int i, String str) {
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
        int i = this.a;
        return (i == 400 || i == 422) && e77.i(this.b, "INVALID_PARAMETER");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rij)) {
            return false;
        }
        rij rijVar = (rij) obj;
        return this.a == rijVar.a && e77.i(this.b, rijVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("Rejected(status=", this.a, ", code=", this.b, ")");
    }
}
