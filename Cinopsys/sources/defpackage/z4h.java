package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z4h {
    public final f4b a = tl8.B(null);
    public b40 b;
    public final kzf c;

    public z4h(b40 b40Var) {
        j4h j4hVar = new j4h((byte) 6);
        b40Var.getClass();
        z30 z30Var = new z30(b40Var);
        ArrayList arrayList = z30Var.u;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) j4hVar.j(((y30) arrayList.get(i)).a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                a40 a40Var = (a40) list.get(i2);
                arrayList3.add(new y30(a40Var.b, a40Var.c, a40Var.a, a40Var.d));
            }
            vl2.x0(arrayList2, arrayList3);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.b = z30Var.j();
        this.c = new kzf();
    }

    public static a40 c(a40 a40Var, u4h u4hVar) {
        q1a q1aVar = u4hVar.b;
        int iC = q1aVar.c(q1aVar.f - 1, false);
        if (a40Var.b < iC) {
            return a40.a(a40Var, null, 0, Math.min(a40Var.c, iC), 11);
        }
        return null;
    }

    public final void a(int i, uu5 uu5Var) {
        boolean z;
        uu5Var.k0(1154651354);
        char c = 2;
        int i2 = i | (uu5Var.i(this) ? 4 : 2);
        byte b = 1;
        boolean z2 = false;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            lsi lsiVar = (lsi) uu5Var.k(x13.o);
            b40 b40Var = this.b;
            List listA = b40Var.a(b40Var.t.length());
            int size = listA.size();
            int i3 = 0;
            while (i3 < size) {
                a40 a40Var = (a40) listA.get(i3);
                int i4 = a40Var.b;
                Object obj = a40Var.a;
                if (i4 != a40Var.c) {
                    uu5Var.i0(725516538);
                    Object objT = uu5Var.T();
                    Object obj2 = a13.a;
                    Object objH = objT;
                    if (objT == obj2) {
                        objH = tb2.h(uu5Var);
                    }
                    c3a c3aVar = (c3a) objH;
                    bvc.r(uu5Var, 727333386, 6, ul8.N(1731209863, new ied((Object) this, (Object) a40Var, (Object) c3aVar, (Object) lsiVar, (byte) 29), uu5Var), uu5Var);
                    uu5Var.r(z2);
                    pv7 pv7Var = (pv7) obj;
                    a5h a5hVarB = pv7Var.b();
                    if (a5hVarB == null || (a5hVarB.a == null && a5hVarB.b == null && a5hVarB.c == null && a5hVarB.d == null)) {
                        z = z2;
                        uu5Var.i0(729535006);
                        uu5Var.r(z);
                    } else {
                        uu5Var.i0(727506335);
                        Object objT2 = uu5Var.T();
                        Object obj3 = objT2;
                        if (objT2 == obj2) {
                            Object xv7Var = new xv7(c3aVar);
                            uu5Var.t0(xv7Var);
                            obj3 = xv7Var;
                        }
                        xv7 xv7Var2 = (xv7) obj3;
                        boolean zI = uu5Var.i(xv7Var2);
                        Object objT3 = uu5Var.T();
                        boolean z3 = false;
                        Object obj4 = objT3;
                        if (zI || objT3 == obj2) {
                            Object v2hVar = new v2h(xv7Var2, z3 ? 1 : 0, b);
                            uu5Var.t0(v2hVar);
                            obj4 = v2hVar;
                        }
                        jn4.h((ut5) obj4, uu5Var, woi.a);
                        c4b c4bVar = xv7Var2.b;
                        c4b c4bVar2 = xv7Var2.b;
                        Boolean boolValueOf = Boolean.valueOf((c4bVar.h() & 2) != 0);
                        Boolean boolValueOf2 = Boolean.valueOf((c4bVar2.h() & 1) != 0);
                        Boolean boolValueOf3 = Boolean.valueOf((c4bVar2.h() & 4) != 0);
                        a5h a5hVarB2 = pv7Var.b();
                        f2g f2gVar = a5hVarB2 != null ? a5hVarB2.a : null;
                        a5h a5hVarB3 = pv7Var.b();
                        f2g f2gVar2 = a5hVarB3 != null ? a5hVarB3.b : null;
                        a5h a5hVarB4 = pv7Var.b();
                        f2g f2gVar3 = a5hVarB4 != null ? a5hVarB4.c : null;
                        a5h a5hVarB5 = pv7Var.b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, f2gVar, f2gVar2, f2gVar3, a5hVarB5 != null ? a5hVarB5.d : null};
                        boolean zI2 = uu5Var.i(this) | uu5Var.g(a40Var) | uu5Var.i(xv7Var2);
                        Object objT4 = uu5Var.T();
                        Object obj5 = objT4;
                        if (zI2 || objT4 == obj2) {
                            Object hydVar = new hyd(this, a40Var, xv7Var2);
                            uu5Var.t0(hydVar);
                            obj5 = hydVar;
                        }
                        b(objArr, (gt5) obj5, uu5Var, (i2 << 6) & 896);
                        z = false;
                        uu5Var.r(false);
                    }
                    uu5Var.r(z);
                } else {
                    z = z2;
                    uu5Var.i0(729548894);
                    uu5Var.r(z);
                }
                i3++;
                z2 = z;
                c = c;
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f7e(this, i, (byte) 10);
        }
    }

    public final void b(Object[] objArr, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-2083052099);
        int i2 = (uu5Var.i(gt5Var) ? 32 : 16) | i | (uu5Var.i(this) ? 256 : 128);
        uu5Var.f0(-358306546, Integer.valueOf(objArr.length));
        int i3 = i2 | (uu5Var.e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= uu5Var.i(obj) ? 4 : 0;
        }
        uu5Var.r(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        byte b = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            q6b q6bVar = new q6b(2);
            q6bVar.a(gt5Var);
            q6bVar.b(objArr);
            ArrayList arrayList = q6bVar.a;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zI = uu5Var.i(this) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new kf1(this, gt5Var, b);
                uu5Var.t0(objT);
            }
            gt5 gt5Var2 = (gt5) objT;
            Object[] objArrCopyOf = Arrays.copyOf(array, array.length);
            boolean zE = uu5Var.e(objArrCopyOf.length);
            for (Object obj2 : objArrCopyOf) {
                zE |= uu5Var.g(obj2);
            }
            Object objT2 = uu5Var.T();
            if (zE || objT2 == jy1Var) {
                uu5Var.t0(new id4(gt5Var2));
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) this, (Object) objArr, (Object) gt5Var, i, (byte) 9);
        }
    }
}
