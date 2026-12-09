package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class bu0 {
    public static final List h = bn1.O(0, 2, 3, 4, 6, 8);
    public static final ArrayList i;
    public static final Set j;
    public static final Set k;
    public static final ArrayList l;
    public static final int[] m;
    public static final int[] n;
    public static final int[] o;
    public static final int[] p;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;

    static {
        List listO = bn1.O(21, 20, 10);
        List list = cu0.t.q;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!bn1.O(21, 20, 10).contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListF1 = ql2.f1(listO, arrayList);
        i = arrayListF1;
        j = ql2.D1(arrayListF1);
        k = ql2.D1(ql2.q1(arrayListF1, 3));
        ws4 ws4Var = cu0.v;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (true) {
            byte b = 11;
            if (!g2Var.hasNext()) {
                l = arrayListU;
                m = new int[]{-9790, -5466, -3542307, -3742465, -1844993, -11292, -13811846, -12895417, -10605172, -8772040};
                n = new int[]{-24950, -17060, -9448530, -9459457, -6191873, -31053, -15920336, -15856108, -15070403, -14743278};
                o = new int[]{-41107, -28350, -14020, -8399782, -14498891, -11826177, -7512842, -762955, -7710148, -856344, -13683372};
                p = new int[]{-7215, -538203, -2252681, -5214388, -9551829};
                return;
            }
            vl2.x0(arrayListU, ql2.n1(((cu0) g2Var.next()).q, new pk5(b)));
        }
    }

    public bu0(int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i7;
        this.g = z;
    }

    public static bu0 a(bu0 bu0Var, int i2, int i3, int i4, int i5, boolean z, int i6) {
        int i7 = bu0Var.a;
        if ((i6 & 2) != 0) {
            i2 = bu0Var.b;
        }
        int i8 = i2;
        if ((i6 & 4) != 0) {
            i3 = bu0Var.c;
        }
        int i9 = i3;
        if ((i6 & 8) != 0) {
            i4 = bu0Var.d;
        }
        int i10 = i4;
        if ((i6 & 16) != 0) {
            i5 = bu0Var.e;
        }
        int i11 = i5;
        int i12 = bu0Var.f;
        if ((i6 & 64) != 0) {
            z = bu0Var.g;
        }
        bu0Var.getClass();
        return new bu0(i7, i8, i9, i10, i11, i12, z);
    }

    public final String b() {
        StringBuilder sbS = cg5.s(this.a, this.b, "cinopsys-avatar:", ".", ".");
        lra.B(sbS, this.c, ".", this.d, ".");
        lra.B(sbS, this.e, ".", this.f, ".");
        sbS.append(this.g ? 1 : 0);
        return sbS.toString();
    }

    public final boolean c(boolean z) {
        if (z) {
            return false;
        }
        return !(this.g ? k : j).contains(Integer.valueOf(this.a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu0)) {
            return false;
        }
        bu0 bu0Var = (bu0) obj;
        return this.a == bu0Var.a && this.b == bu0Var.b && this.c == bu0Var.c && this.d == bu0Var.d && this.e == bu0Var.e && this.f == bu0Var.f && this.g == bu0Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + bjb.b(this.f, bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "AvatarRecipe(character=", ", mood=", ", bg=");
        lra.B(sbS, this.c, ", body=", this.d, ", skin=");
        lra.B(sbS, this.e, ", pattern=", this.f, ", animated=");
        return lra.r(sbS, this.g, ")");
    }
}
