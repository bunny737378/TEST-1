package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uub {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public /* synthetic */ uub(int i) {
        this((i & 2) != 0 ? 3 : 2, (i & 1) == 0, (i & 4) == 0, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uub)) {
            return false;
        }
        uub uubVar = (uub) obj;
        return this.a == uubVar.a && this.b == uubVar.b && this.c == uubVar.c && this.d == uubVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + tb2.d(bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileFit(merge=");
        sb.append(this.a);
        sb.append(", genres=");
        sb.append(this.b);
        sb.append(", compact=");
        return lra.s(sb, this.c, ", bare=", this.d, ")");
    }

    public uub(int i, boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = z3;
    }
}
