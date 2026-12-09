package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cug {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public cug(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cug)) {
            return false;
        }
        cug cugVar = (cug) obj;
        return this.a == cugVar.a && this.b == cugVar.b && this.c == cugVar.c && this.d == cugVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return lra.s(bvc.o("SyncRequest(userInitiated=", this.a, ", initialSync=", this.b, ", force="), this.c, ", deferOnLock=", this.d, ")");
    }
}
