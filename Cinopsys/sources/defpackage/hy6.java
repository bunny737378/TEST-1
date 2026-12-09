package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hy6 {
    public final boolean a;
    public final esi b;
    public final int c;
    public final int d;
    public final List e;

    public hy6(boolean z, esi esiVar, int i, int i2, List list) {
        list.getClass();
        this.a = z;
        this.b = esiVar;
        this.c = i;
        this.d = i2;
        this.e = list;
    }

    public final List a() {
        return this.e;
    }

    public final esi b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hy6)) {
            return false;
        }
        hy6 hy6Var = (hy6) obj;
        return this.a == hy6Var.a && this.b == hy6Var.b && this.c == hy6Var.c && this.d == hy6Var.d && e77.i(this.e, hy6Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.b(this.d, bjb.b(this.c, (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InAppUpdateConfig(enabled=");
        sb.append(this.a);
        sb.append(", defaultType=");
        sb.append(this.b);
        sb.append(", priorityThreshold=");
        lra.B(sb, this.c, ", stalenessDays=", this.d, ", blockedVersions=");
        return ee6.i(")", sb, this.e);
    }
}
