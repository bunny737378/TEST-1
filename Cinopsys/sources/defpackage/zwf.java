package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zwf {
    public static final List a;
    public static final List b;
    public static final List c;

    static {
        jqb jqbVar = jqb.q;
        a = bn1.O(new vxf(jqbVar, null, null, null), new vxf(jqb.t, null, null, 89), new vxf(jqb.u, null, 90, 120), new vxf(jqb.v, null, 120, 180), new vxf(jqb.w, null, 180, null));
        vxf vxfVar = new vxf(jqbVar, null, null, null);
        jqb jqbVar2 = jqb.x;
        vxf vxfVar2 = new vxf(jqbVar2, null, 50, null);
        jqb jqbVar3 = jqb.y;
        vxf vxfVar3 = new vxf(jqbVar3, null, 60, null);
        jqb jqbVar4 = jqb.z;
        vxf vxfVar4 = new vxf(jqbVar4, null, 70, null);
        jqb jqbVar5 = jqb.A;
        vxf vxfVar5 = new vxf(jqbVar5, null, 80, null);
        jqb jqbVar6 = jqb.B;
        b = bn1.O(vxfVar, vxfVar2, vxfVar3, vxfVar4, vxfVar5, new vxf(jqbVar6, null, 90, null));
        c = bn1.O(new jvf(jqbVar, null), new jvf(jqbVar2, Double.valueOf(5.0d)), new jvf(jqbVar3, Double.valueOf(6.0d)), new jvf(jqbVar4, Double.valueOf(7.0d)), new jvf(jqbVar5, Double.valueOf(8.0d)), new jvf(jqbVar6, Double.valueOf(9.0d)));
    }

    public static boolean a(Double d, Double d2, jvf jvfVar) {
        jvfVar.getClass();
        if (d == null || d.doubleValue() <= 0.0d) {
            d = null;
        }
        Double d3 = jvfVar.b;
        if (d3 == null || d3.doubleValue() <= 0.0d) {
            d3 = null;
        }
        if (!e77.g(d, d3)) {
            return false;
        }
        if (d2 == null || d2.doubleValue() >= 10.0d) {
            d2 = null;
        }
        return e77.g(d2, null);
    }

    public static boolean b(Integer num, Integer num2, vxf vxfVar, int i, int i2) {
        vxfVar.getClass();
        Integer num3 = null;
        if (num == null || num.intValue() <= i) {
            num = null;
        }
        Integer num4 = vxfVar.c;
        if (num4 == null || num4.intValue() <= i) {
            num4 = null;
        }
        if (!e77.i(num, num4)) {
            return false;
        }
        if (num2 == null || num2.intValue() >= i2) {
            num2 = null;
        }
        Integer num5 = vxfVar.d;
        if (num5 != null && num5.intValue() < i2) {
            num3 = num5;
        }
        return e77.i(num2, num3);
    }

    public static pw7 c(int i) {
        pw7 pw7VarW = bn1.w();
        pw7VarW.add(new vxf(jqb.q, null, null, null));
        pw7VarW.add(new vxf(jqb.C, Integer.valueOf(i), Integer.valueOf(i), null));
        int i2 = i - (i % 10);
        while (i2 >= 1980) {
            pw7VarW.add(new vxf(jqb.D, Integer.valueOf(i2 >= 2000 ? i2 : i2 % 100), Integer.valueOf(i2), Integer.valueOf(i2 + 9)));
            i2 -= 10;
        }
        pw7VarW.add(new vxf(jqb.E, null, null, 1979));
        return bn1.n(pw7VarW);
    }
}
