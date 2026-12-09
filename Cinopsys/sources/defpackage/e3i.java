package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e3i {
    public static final d3i Companion = new d3i();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ e3i(int i, boolean z, boolean z2, boolean z3) {
        if ((i & 1) == 0) {
            this.a = true;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = true;
        } else {
            this.b = z2;
        }
        if ((i & 4) == 0) {
            this.c = true;
        } else {
            this.c = z3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3i)) {
            return false;
        }
        e3i e3iVar = (e3i) obj;
        return this.a == e3iVar.a && this.b == e3iVar.b && this.c == e3iVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return lra.r(bvc.o("TraktPermissions(commenting=", this.a, ", liking=", this.b, ", following="), this.c, ")");
    }
}
