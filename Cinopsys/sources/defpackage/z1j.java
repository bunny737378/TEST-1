package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z1j {
    public final boolean a;
    public final boolean b;
    public final int c;

    public z1j(int i, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1j)) {
            return false;
        }
        z1j z1jVar = (z1j) obj;
        return this.a == z1jVar.a && this.b == z1jVar.b && this.c == z1jVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return bjb.r(bvc.o("ReconcileHistoryResult(changed=", this.a, ", failed=", this.b, ", settled="), this.c, ")");
    }

    public /* synthetic */ z1j() {
        this(0, false, false);
    }
}
