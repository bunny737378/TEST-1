package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class reb {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public /* synthetic */ reb(int i) {
        this((i & 1) == 0, (i & 2) == 0, (i & 4) == 0, (i & 8) == 0);
    }

    public final reb a(reb rebVar) {
        rebVar.getClass();
        boolean z = true;
        boolean z2 = this.a || rebVar.a;
        boolean z3 = this.b || rebVar.b;
        boolean z4 = this.c || rebVar.c;
        if (!this.d && !rebVar.d) {
            z = false;
        }
        return new reb(z2, z3, z4, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof reb)) {
            return false;
        }
        reb rebVar = (reb) obj;
        return this.a == rebVar.a && this.b == rebVar.b && this.c == rebVar.c && this.d == rebVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return lra.s(bvc.o("PersonBadges(hasNote=", this.a, ", isInList=", this.b, ", isNotified="), this.c, ", isFavourite=", this.d, ")");
    }

    public reb(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }
}
