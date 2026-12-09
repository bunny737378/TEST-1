package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class coe {
    public final boolean a;
    public final boolean b;

    public coe(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof coe)) {
            return false;
        }
        coe coeVar = (coe) obj;
        return this.a == coeVar.a && this.b == coeVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SharedAccess(canAdd=" + this.a + ", canRemove=" + this.b + ")";
    }
}
