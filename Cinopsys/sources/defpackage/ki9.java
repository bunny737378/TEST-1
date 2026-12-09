package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ki9 {
    public static final zk4 a = new zk4(new d79(20), (byte) 1);
    public static final long b = -3415405238419456L;
    public static final float c = 10.0f;

    public static final et5 a(c3a c3aVar, uu5 uu5Var) {
        c3aVar.getClass();
        e4a e4aVarL = d26.l(c3aVar, uu5Var, 6);
        zz zzVarB = b00.b(((Boolean) e4aVarL.getValue()).booleanValue() ? 0.97f : 1.0f, ((Boolean) e4aVarL.getValue()).booleanValue() ? ayc.e0(1.0f, 1500.0f, null, 4) : ayc.e0(1.0f, 1500.0f, null, 4), "memoriesPress", null, uu5Var, 3072, 20);
        boolean zG = uu5Var.g(zzVarB);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new e6(zzVarB, (byte) 5);
            uu5Var.t0(objT);
        }
        return (et5) objT;
    }

    public static final yz b(String str, et5 et5Var, uu5 uu5Var, int i, int i2) {
        String str2;
        uu5Var.i0(-525537875);
        float f = (i2 & 2) != 0 ? 0.0f : 0.3f;
        s7g s7gVar = (s7g) uu5Var.k(a);
        if (s7gVar == null) {
            uu5Var.r(false);
            return null;
        }
        boolean zG = uu5Var.g(str);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            if (s7gVar.c.contains(str)) {
                f = 1.0f;
            }
            objT = bf3.a(f);
            uu5Var.t0(objT);
        }
        yz yzVar = (yz) objT;
        boolean zI = uu5Var.i(yzVar) | uu5Var.g(s7gVar) | uu5Var.g(str);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            str2 = str;
            objT2 = new kd((byte) 27, (ja3) null, (Object) yzVar, (Object) s7gVar, (Object) et5Var, str2);
            uu5Var.t0(objT2);
        } else {
            str2 = str;
        }
        jn4.h((ut5) objT2, uu5Var, str2);
        uu5Var.r(false);
        return yzVar;
    }
}
