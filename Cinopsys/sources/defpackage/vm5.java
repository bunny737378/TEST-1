package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class vm5 {
    public final mx6 a;
    public final boolean b;
    public final um5 c;
    public final boolean d;
    public final boolean e;

    public vm5(mx6 mx6Var, boolean z, um5 um5Var, boolean z2, boolean z3) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = z;
        this.c = um5Var;
        this.d = z2;
        this.e = z3;
    }

    public static vm5 a(vm5 vm5Var, mx6 mx6Var, um5 um5Var, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            mx6Var = vm5Var.a;
        }
        mx6 mx6Var2 = mx6Var;
        boolean z3 = (i & 2) != 0 ? vm5Var.b : true;
        if ((i & 4) != 0) {
            um5Var = vm5Var.c;
        }
        um5 um5Var2 = um5Var;
        if ((i & 8) != 0) {
            z = vm5Var.d;
        }
        boolean z4 = z;
        if ((i & 16) != 0) {
            z2 = vm5Var.e;
        }
        vm5Var.getClass();
        mx6Var2.getClass();
        um5Var2.getClass();
        return new vm5(mx6Var2, z3, um5Var2, z4, z2);
    }

    public final int b() {
        int i = 0;
        mx6 mx6Var = this.a;
        if (mx6Var != null && mx6Var.isEmpty()) {
            return 0;
        }
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            if (((an5) it.next()).e != null && (i = i + 1) < 0) {
                bn1.a0();
                throw null;
            }
        }
        return i;
    }

    public final boolean c() {
        return this.e && b() < ((k0) this.a).b();
    }

    public final um5 d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vm5)) {
            return false;
        }
        vm5 vm5Var = (vm5) obj;
        return e77.i(this.a, vm5Var.a) && this.b == vm5Var.b && this.c == vm5Var.c && this.d == vm5Var.d && this.e == vm5Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d((this.c.hashCode() + tb2.d(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FollowedPeopleState(people=");
        sb.append(this.a);
        sb.append(", loaded=");
        sb.append(this.b);
        sb.append(", sort=");
        sb.append(this.c);
        sb.append(", descending=");
        sb.append(this.d);
        sb.append(", agesWorkActive=");
        return lra.r(sb, this.e, ")");
    }

    public vm5() {
        this(dvf.t, false, um5.u, true, false);
    }
}
