package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dri {
    public static final fv7 a = new fv7(bn1.O(new wl2(0), new wl2(0), new wl2(wl2.c(0.7f, -72057594037927936L)), new wl2(wl2.c(0.9f, -72057594037927936L))), null, 0, 2139095040);

    public static final void a(List list, ut5 ut5Var, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        list.getClass();
        ut5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(1191094814);
        int i3 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(ut5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            Object obj = (a6a) uu5Var.k(rh9.a);
            ArrayList arrayListD0 = ql2.D0(list, 3);
            sr9 sr9VarH0 = leg.H0(ttf.f(sr9Var, 1.0f), 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            e00 e00Var5 = e00Var2;
            tb2.x(iHashCode, uu5Var, e00Var5, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(-1636466803);
            int size = arrayListD0.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                List list2 = (List) arrayListD0.get(i4);
                sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                int i6 = size;
                ArrayList arrayList = arrayListD0;
                xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var5, uu5Var);
                Iterator itP = b3.p(uu5Var, sr9VarF1, e00Var, 1759335157, list2);
                while (itP.hasNext()) {
                    k1f k1fVar = (k1f) itP.next();
                    uu5Var.f0(927619825, k1fVar.a);
                    boolean zI = uu5Var.i(obj) | uu5Var.g(k1fVar) | ((i3 & 112) == 32);
                    Object objT = uu5Var.T();
                    e00 e00Var6 = e00Var;
                    Object obj2 = a13.a;
                    if (zI || objT == obj2) {
                        objT = new etd(obj, k1fVar, ut5Var, (byte) 22);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zG = ((i3 & 896) == 256) | uu5Var.g(k1fVar);
                    Object objT2 = uu5Var.T();
                    if (zG || objT2 == obj2) {
                        objT2 = new uch(gt5Var, k1fVar, (byte) 4);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var3 = (et5) objT2;
                    e00 e00Var7 = e00Var5;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    int i7 = i3;
                    b(k1fVar, et5Var2, et5Var3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), uu5Var, 0);
                    uu5Var.r(false);
                    i3 = i7;
                    obj = obj;
                    list2 = list2;
                    e00Var5 = e00Var7;
                    e00Var = e00Var6;
                }
                e00 e00Var8 = e00Var;
                e00 e00Var9 = e00Var5;
                int i8 = i3;
                Object obj3 = obj;
                boolean z2 = false;
                uu5Var.r(false);
                uu5Var.i0(1759393426);
                int size2 = 3 - list2.size();
                int i9 = 0;
                while (true) {
                    i2 = i8;
                    if (i9 < size2) {
                        if (1.0f <= 0.0d) {
                            h17.a("invalid weight; must be greater than zero");
                        }
                        tn1.a(0, uu5Var, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                        i9++;
                        z2 = false;
                        i8 = i2;
                    }
                }
                uu5Var.r(z2);
                uu5Var.r(true);
                i3 = i2;
                obj = obj3;
                e00Var5 = e00Var9;
                i4 = i5;
                size = i6;
                arrayListD0 = arrayList;
                e00Var = e00Var8;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cri(list, ut5Var, gt5Var, sr9Var, i, (byte) 0);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9931. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void b(defpackage.k1f r43, defpackage.et5 r44, defpackage.et5 r45, defpackage.sr9 r46, defpackage.uu5 r47, int r48) {
        /*
            Method dump skipped, instruction units count: 993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dri.b(k1f, et5, et5, sr9, uu5, int):void");
    }
}
