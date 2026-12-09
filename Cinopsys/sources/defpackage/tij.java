package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tij extends uij {
    public final int a;
    public final String b;

    public tij(int i, String str) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tij)) {
            return false;
        }
        tij tijVar = (tij) obj;
        return this.a == tijVar.a && e77.i(this.b, tijVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("Unauthorized(status=", this.a, ", code=", this.b, ")");
    }
}
