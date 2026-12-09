package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vwg {
    public static final t5h a = new t5h(0, 0, po5.A, null, null, 0, 0, 0, 0, 0, null, null, 0, 16777211);
    public static final long b = qt.D(8);
    public static final long c = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);

    public static final void a(ued uedVar, sr9 sr9Var, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Object next;
        int i2;
        uu5 uu5Var2;
        ued uedVar2 = uedVar;
        uu5 uu5Var3 = uu5Var;
        gt5Var2.getClass();
        uu5Var3.k0(-750323390);
        int i3 = ((i & 6) == 0 ? (uu5Var3.g(uedVar2) ? 4 : 2) | i : i) | 48;
        if ((i & 384) == 0) {
            i3 |= uu5Var3.i(gt5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var3.i(gt5Var2) ? 2048 : 1024;
        }
        if (uu5Var3.Y(i3 & 1, (i3 & 1171) != 1170)) {
            zwg zwgVar = hfd.c(hfd.b(uedVar2, uu5Var3)).f;
            zwgVar.getClass();
            long jC = ted.c(uedVar2, uu5Var3);
            boolean z = (i3 & 896) == 256;
            Object objT = uu5Var3.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                if (gt5Var != null) {
                    phd phdVar = new phd();
                    gt5Var.j(phdVar);
                    objT = phdVar.a;
                } else {
                    objT = null;
                }
                uu5Var3.t0(objT);
            }
            ywg ywgVar = (ywg) objT;
            boolean z2 = (i3 & 7168) == 2048;
            Object objT2 = uu5Var3.T();
            Object obj = objT2;
            if (z2 || objT2 == jy1Var) {
                iwg iwgVar = new iwg();
                gt5Var2.j(iwgVar);
                ArrayList arrayList = iwgVar.a;
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    arrayList2.add(((phd) obj2).a);
                }
                uu5Var3.t0(arrayList2);
                obj = arrayList2;
            }
            List list = (List) obj;
            boolean zG = uu5Var3.g(ywgVar) | uu5Var3.g(list);
            Object objT3 = uu5Var3.T();
            if (zG || objT3 == jy1Var) {
                int size2 = ywgVar != null ? ywgVar.a.size() : 0;
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int size3 = ((ywg) next).a.size();
                        uu5Var3 = uu5Var3;
                        while (true) {
                            Object next2 = it.next();
                            i2 = i3;
                            int size4 = ((ywg) next2).a.size();
                            if (size3 < size4) {
                                size3 = size4;
                                next = next2;
                            }
                            if (!it.hasNext()) {
                                break;
                            }
                            uedVar2 = uedVar;
                            uu5Var3 = uu5Var;
                            i3 = i2;
                        }
                    } else {
                        i2 = i3;
                    }
                } else {
                    i2 = i3;
                    next = null;
                }
                ywg ywgVar2 = (ywg) next;
                objT3 = Integer.valueOf(Math.max(size2, ywgVar2 != null ? ywgVar2.a.size() : 0));
                uu5Var3.t0(objT3);
                uu5Var2 = uu5Var3;
            } else {
                i2 = i3;
                uu5Var2 = uu5Var3;
            }
            int iIntValue = ((Number) objT3).intValue();
            t5h t5hVarE = ted.d(uedVar2, uu5Var2).e(zwgVar.a);
            w04 w04Var = (w04) uu5Var2.k(x13.e);
            e6h e6hVar = zwgVar.b;
            e6hVar.getClass();
            float fN = w04Var.N(e6hVar.a);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(dtk.h(pr9Var), fN);
            boolean zG2 = uu5Var2.g(ywgVar) | uu5Var2.g(list) | uu5Var2.g(sr9VarF0);
            Object objT4 = uu5Var2.T();
            if (zG2 || objT4 == jy1Var) {
                pw7 pw7VarW = bn1.w();
                if (ywgVar != null) {
                    ArrayList arrayList3 = new ArrayList(rl2.t0(ywgVar.a, 10));
                    for (Iterator it2 = r8.iterator(); it2.hasNext(); it2 = it2) {
                        arrayList3.add(new cz2(-1928061582, true, new ybg(uedVar2, t5hVarE, sr9VarF0, (vt5) it2.next())));
                        uedVar2 = uedVar;
                    }
                    pw7VarW.add(arrayList3);
                }
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    List list2 = ((ywg) it3.next()).a;
                    ArrayList arrayList4 = new ArrayList(rl2.t0(list2, 10));
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(new cz2(-978043317, true, new twg(sr9VarF0, (vt5) it4.next(), (byte) 0)));
                    }
                    pw7VarW.add(arrayList4);
                }
                objT4 = bn1.n(pw7VarW);
                uu5Var2.t0(objT4);
            }
            List list3 = (List) objT4;
            Float f = zwgVar.d;
            f.getClass();
            float fFloatValue = f.floatValue();
            boolean zG3 = uu5Var2.g(zwgVar) | uu5Var2.f(jC);
            Object objT5 = uu5Var2.T();
            if (zG3 || objT5 == jy1Var) {
                objT5 = new em7((Object) zwgVar, jC, (byte) 6);
                uu5Var2.t0(objT5);
            }
            q6e.g(iIntValue, list3, (gt5) objT5, fFloatValue, pr9Var, uu5Var2, (i2 << 9) & 57344);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((byte) 17, i, (Object) uedVar, (Object) sr9Var2, (Object) gt5Var, (Object) gt5Var2);
        }
    }
}
