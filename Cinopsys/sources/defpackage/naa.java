package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class naa {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public naa(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof naa)) {
            return false;
        }
        naa naaVar = (naa) obj;
        return this.a == naaVar.a && this.b == naaVar.b && this.c == naaVar.c && this.d == naaVar.d && this.e == naaVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("NetworkState(isConnected=", this.a, ", isValidated=", this.b, ", isMetered=");
        ee6.t(sbO, this.c, ", isNotRoaming=", this.d, ", isBlocked=");
        return lra.r(sbO, this.e, ")");
    }
}
