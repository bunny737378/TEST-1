package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o2e {
    public static final jhd a = khd.a(50);
    public static final float b = 72.0f;

    public static final void a(final mx6 mx6Var, final ut5 ut5Var, final ut5 ut5Var2, final gt5 gt5Var, final gt5 gt5Var2, final sr9 sr9Var, final boolean z, final int i, final boolean z2, final boolean z3, final et5 et5Var, final boolean z4, final ml7 ml7Var, final float f, final boolean z5, uu5 uu5Var, final int i2) {
        sr9 sr9Var2;
        ut5 ut5Var3;
        f0d f0dVar;
        uu5Var.k0(338390735);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.i(ut5Var) ? 32 : 16) | (uu5Var.i(ut5Var2) ? 256 : 128) | (uu5Var.h(z) ? 1048576 : 524288) | (uu5Var.e(i) ? 8388608 : 4194304) | (uu5Var.h(z2) ? 67108864 : 33554432) | (uu5Var.h(z3) ? 536870912 : 268435456);
        int i4 = (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.h(z4) ? 32 : 16) | (uu5Var.g(ml7Var) ? 256 : 128) | (uu5Var.d(f) ? 2048 : 1024) | (uu5Var.h(z5) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            boolean z6 = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            boolean z7 = z6;
            Object obj = a13.a;
            Object obj2 = objT;
            if (z7 || objT == obj) {
                ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator it = mx6Var.iterator();
                while (it.hasNext()) {
                    rvb rvbVar = (rvb) it.next();
                    Iterator it2 = it;
                    String str = rvbVar.a;
                    String str2 = rvbVar.b;
                    String str3 = rvbVar.d;
                    String str4 = rvbVar.e;
                    Integer num = rvbVar.c;
                    arrayList.add(new ae9(str, str2, str3, str4, num != null ? String.valueOf(num.intValue()) : null, rvbVar.c, rvbVar.g, rvbVar.h, rvbVar.i, rvbVar.j, rvbVar.k, rvbVar.f, rvbVar.l, rvbVar.m, rvbVar.n, rvbVar.o, rvbVar.p));
                    it = it2;
                }
                uu5Var.t0(arrayList);
                obj2 = arrayList;
            }
            final List list = (List) obj2;
            Object[] objArr = new Object[0];
            int i5 = i3 & 234881024;
            int i6 = i3 & 1879048192;
            boolean z8 = (i5 == 67108864) | (i6 == 536870912);
            Object objT2 = uu5Var.T();
            if (z8 || objT2 == obj) {
                objT2 = new pt2(z2, z3, (byte) 1);
                uu5Var.t0(objT2);
            }
            v76.f(ml7Var, 20, objArr, (et5) objT2, et5Var, uu5Var, ((i4 >> 6) & 14) | 48 | ((i4 << 12) & 57344), 0);
            final int iE = v8k.e(uu5Var);
            if (list.isEmpty()) {
                uu5Var.i0(711090004);
                b(z, i, sr9Var, f, uu5Var, ((i3 >> 18) & 126) | 384 | (i4 & 7168));
                uu5Var.r(false);
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var3 = new ut5(mx6Var, ut5Var, ut5Var2, gt5Var, gt5Var2, sr9Var, z, i, z2, z3, et5Var, z4, ml7Var, f, z5, i2, b2) { // from class: j1e
                    public final /* synthetic */ int A;
                    public final /* synthetic */ boolean B;
                    public final /* synthetic */ boolean C;
                    public final /* synthetic */ et5 D;
                    public final /* synthetic */ boolean E;
                    public final /* synthetic */ ml7 F;
                    public final /* synthetic */ float G;
                    public final /* synthetic */ boolean H;
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ mx6 t;
                    public final /* synthetic */ ut5 u;
                    public final /* synthetic */ ut5 v;
                    public final /* synthetic */ gt5 w;
                    public final /* synthetic */ gt5 x;
                    public final /* synthetic */ sr9 y;
                    public final /* synthetic */ boolean z;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iK = nal.K(224257);
                                o2e.a(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, (uu5) obj3, iK);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iK2 = nal.K(224257);
                                o2e.a(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, (uu5) obj3, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVar = f0dVarW;
            } else {
                uu5Var.i0(711181299);
                uu5Var.r(false);
                v56 v56Var = new v56(iE);
                sr9Var2 = sr9Var;
                sr9 sr9VarF = ttf.f(sr9Var2, 1.0f);
                s1b s1bVar = new s1b(16.0f, 8.0f + f + 0.0f, 16.0f, 8.0f);
                ee0 ee0Var = new ee0(12.0f, true, new ds());
                ee0 ee0Var2 = new ee0(16.0f, true, new ds());
                boolean zI = uu5Var.i(list) | ((i4 & 57344) == 16384) | uu5Var.i(a6aVar) | ((i4 & 112) == 32) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | (i6 == 536870912) | uu5Var.e(iE) | (i5 == 67108864);
                Object objT3 = uu5Var.T();
                if (zI || objT3 == obj) {
                    objT3 = new gt5() { // from class: k1e
                        @Override // defpackage.gt5
                        public final Object j(Object obj3) {
                            nk7 nk7Var = (nk7) obj3;
                            nk7Var.getClass();
                            h1e h1eVar = new h1e((byte) 3);
                            List list2 = list;
                            nk7Var.t0(list2.size(), new pyd(h1eVar, list2, (byte) 1), null, new sac(list2, (byte) 28), new cz2(-1117249557, true, new h2e(list2, z5, a6aVar, z4, ut5Var, ut5Var2, gt5Var2, gt5Var)));
                            if (z3) {
                                nk7.s0(nk7Var, null, new ss(iE, (byte) 28), new cz2(-529889887, true, new u10((byte) 18, z2)), 5);
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT3);
                }
                jn4.n(v56Var, sr9VarF, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT3, uu5Var, (i4 & 896) | 1769472, 1936);
            }
            f0dVar.d = ut5Var3;
        }
        sr9Var2 = sr9Var;
        uu5Var.b0();
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b3 = 1;
            final sr9 sr9Var3 = sr9Var2;
            ut5Var3 = new ut5(mx6Var, ut5Var, ut5Var2, gt5Var, gt5Var2, sr9Var3, z, i, z2, z3, et5Var, z4, ml7Var, f, z5, i2, b3) { // from class: j1e
                public final /* synthetic */ int A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ ml7 F;
                public final /* synthetic */ float G;
                public final /* synthetic */ boolean H;
                public final /* synthetic */ byte q;
                public final /* synthetic */ mx6 t;
                public final /* synthetic */ ut5 u;
                public final /* synthetic */ ut5 v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ sr9 y;
                public final /* synthetic */ boolean z;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iK = nal.K(224257);
                            o2e.a(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, (uu5) obj3, iK);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iK2 = nal.K(224257);
                            o2e.a(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, (uu5) obj3, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVar = f0dVarW2;
            f0dVar.d = ut5Var3;
        }
    }

    public static final void b(final boolean z, final int i, final sr9 sr9Var, final float f, uu5 uu5Var, final int i2) {
        int i3;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1312288829);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var2.d(f) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            sr9 sr9VarJ0 = leg.J0(ttf.d(sr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            if (z) {
                uu5Var2.i0(-1736317204);
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 63);
                uu5Var2.r(false);
                z2 = true;
            } else {
                uu5Var2.i0(-1736242246);
                String strD0 = ual.d0(i, uu5Var2);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                z2 = true;
            }
            uu5Var2.r(z2);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: l1e
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o2e.b(z, i, sr9Var, f, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void c(ol2 ol2Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, mx6 mx6Var, c1e c1eVar, uu5 uu5Var, int i) {
        uu5Var.k0(-1299945365);
        int i2 = i | (uu5Var.e(ol2Var.ordinal()) ? 4 : 2) | (uu5Var.e(i1gVar.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.g(mx6Var) ? 131072 : 65536) | (uu5Var.e(c1eVar.ordinal()) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(-1580631502, new v1e(mx6Var, c1eVar, ol2Var, i1gVar, gt5Var, et5Var, (byte) 0), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(ol2Var, i1gVar, gt5Var, et5Var, et5Var2, mx6Var, c1eVar, i);
        }
    }

    public static final void d(ol2 ol2Var, c1e c1eVar, boolean z, i1g i1gVar, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        i1g i1gVar2;
        cz2 cz2VarN;
        uu5Var.k0(-523684740);
        int i2 = i | (uu5Var.e(ol2Var.ordinal()) ? 4 : 2) | (uu5Var.e(c1eVar.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.e(i1gVar.ordinal()) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            String strD0 = ual.d0(vbb.r0(ol2Var, c1eVar), uu5Var);
            if (z) {
                uu5Var.i0(-1770472412);
                i1gVar2 = i1gVar;
                cz2VarN = ul8.N(-689610881, new i3c(i1gVar2, et5Var2, b2), uu5Var);
                uu5Var.r(false);
            } else {
                i1gVar2 = i1gVar;
                uu5Var.i0(-1770340662);
                uu5Var.r(false);
                cz2VarN = null;
            }
            p7e.b(strD0, z, et5Var, null, false, null, null, cz2VarN, uu5Var, ((i2 >> 3) & 112) | ((i2 >> 6) & 896), 120);
        } else {
            i1gVar2 = i1gVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag((Object) ol2Var, (Object) c1eVar, z, (Object) i1gVar2, (Object) et5Var, (Object) et5Var2, i, (byte) 11);
        }
    }

    public static final void e(final List list, final Object obj, final vt5 vt5Var, final gt5 gt5Var, final boolean z, final String str, final String str2, final et5 et5Var, final gt5 gt5Var2, final et5 et5Var2, final sr9 sr9Var, boolean z2, boolean z3, cd5 cd5Var, uu5 uu5Var, final int i, final int i2, final int i3) {
        int i4;
        Object obj2;
        gt5 gt5Var3;
        int i5;
        int i6;
        int i7;
        int i8;
        final boolean z4;
        final boolean z5;
        final cd5 cd5Var2;
        uu5Var.k0(221866286);
        if ((i & 6) == 0) {
            i4 = (uu5Var.g(list) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            obj2 = obj;
            i4 |= uu5Var.g(obj2) ? 32 : 16;
        } else {
            obj2 = obj;
        }
        int i9 = i4 | (uu5Var.i(vt5Var) ? 256 : 128);
        if ((i & 3072) == 0) {
            gt5Var3 = gt5Var;
            i9 |= uu5Var.i(gt5Var3) ? 2048 : 1024;
        } else {
            gt5Var3 = gt5Var;
        }
        int i10 = i9 | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.g(str) ? 131072 : 65536) | (uu5Var.g(str2) ? 1048576 : 524288) | (uu5Var.i(et5Var) ? 8388608 : 4194304) | (uu5Var.i(gt5Var2) ? 67108864 : 33554432) | (uu5Var.i(et5Var2) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i5 = i2 | (uu5Var.g(sr9Var) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i11 = i3 & 2048;
        if (i11 != 0) {
            i6 = i5 | 48;
        } else {
            i6 = i5 | (uu5Var.h(z2) ? 32 : 16);
        }
        int i12 = i6;
        int i13 = i3 & 4096;
        if (i13 != 0) {
            i7 = i12 | 384;
        } else if ((i2 & 384) == 0) {
            i7 = i12 | (uu5Var.h(z3) ? 256 : 128);
        } else {
            i7 = i12;
        }
        int i14 = i3 & 8192;
        if (i14 != 0) {
            i8 = i7 | 3072;
        } else {
            i8 = i7 | (uu5Var.g(cd5Var) ? 2048 : 1024);
        }
        if (uu5Var.Y(i10 & 1, ((i10 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
            final boolean z6 = i11 != 0 ? true : z2;
            final boolean z7 = i13 != 0 ? true : z3;
            final cd5 cd5Var3 = i14 != 0 ? null : cd5Var;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            final ck5 ck5Var = (ck5) objT;
            final e1g e1gVar = (e1g) uu5Var.k(x13.m);
            boolean z8 = z && z6;
            Boolean boolValueOf = Boolean.valueOf(z8);
            boolean zH = uu5Var.h(z8);
            Object objT2 = uu5Var.T();
            if (zH || objT2 == jy1Var) {
                objT2 = new o12(z8, ck5Var, null, (byte) 8);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            sr9 sr9VarH = ttf.h(ttf.f(sr9Var, 1.0f), 40.0f);
            Boolean boolValueOf2 = Boolean.valueOf(z8);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new h1e((byte) 5);
                uu5Var.t0(objT3);
            }
            final Object obj3 = obj2;
            final gt5 gt5Var4 = gt5Var3;
            rn3.b(boolValueOf2, sr9VarH, (gt5) objT3, null, "filterSearchTransition", null, ul8.N(87799499, new wt5() { // from class: z1e
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v10 */
                /* JADX WARN: Type inference failed for: r2v8 */
                /* JADX WARN: Type inference failed for: r2v9, types: [boolean, int] */
                @Override // defpackage.wt5
                public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                    List list2;
                    et5 et5Var3;
                    ?? r2;
                    cd5 cd5Var4;
                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                    uu5 uu5Var2 = (uu5) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    ((m00) obj4).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= uu5Var2.h(zBooleanValue) ? 32 : 16;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                        pr9 pr9Var = pr9.q;
                        et5 et5Var4 = et5Var;
                        if (zBooleanValue) {
                            uu5Var2.i0(-153187);
                            e1g e1gVar2 = e1gVar;
                            boolean zG = uu5Var2.g(e1gVar2);
                            et5 et5Var5 = et5Var2;
                            boolean zG2 = zG | uu5Var2.g(et5Var5) | uu5Var2.g(et5Var4);
                            Object objT4 = uu5Var2.T();
                            if (zG2 || objT4 == a13.a) {
                                objT4 = new y4a(e1gVar2, et5Var5, et5Var4, (byte) 6);
                                uu5Var2.t0(objT4);
                            }
                            n7b.G(str, gt5Var2, (et5) objT4, ck5Var, str2, 40.0f, ttf.f(pr9Var, 1.0f), uu5Var2, 1575936);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(387143);
                            sr9 sr9VarH2 = ttf.h(ttf.f(pr9Var, 1.0f), 40.0f);
                            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH2);
                            u03.d.getClass();
                            uu5Var2.m0();
                            boolean z9 = uu5Var2.T;
                            za7 za7Var = ci7.l0;
                            if (z9) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            e00 e00Var = akd.y;
                            tl8.P(e00Var, uu5Var2, xhdVarA);
                            e00 e00Var2 = akd.x;
                            tl8.P(e00Var2, uu5Var2, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var3 = akd.z;
                            tl8.P(e00Var3, uu5Var2, numValueOf);
                            tl8.K(uu5Var2);
                            e00 e00Var4 = akd.w;
                            tl8.P(e00Var4, uu5Var2, sr9VarF0);
                            List list3 = list;
                            boolean zIsEmpty = list3.isEmpty();
                            cd5 cd5Var5 = cd5Var3;
                            if (zIsEmpty) {
                                list2 = list3;
                                et5Var3 = et5Var4;
                                r2 = 0;
                                uu5Var2.i0(-38897774);
                                if (1.0f <= 0.0d) {
                                    h17.a("invalid weight; must be greater than zero");
                                }
                                sr9 sr9VarJ0 = leg.J0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                int iHashCode2 = Long.hashCode(uu5Var2.U);
                                scb scbVarM2 = uu5Var2.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                                uu5Var2.m0();
                                if (uu5Var2.T) {
                                    uu5Var2.l(za7Var);
                                } else {
                                    uu5Var2.w0();
                                }
                                tl8.P(e00Var, uu5Var2, wa9VarC);
                                tl8.P(e00Var2, uu5Var2, scbVarM2);
                                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                                cd5Var4 = cd5Var5;
                                if (cd5Var4 != null) {
                                    uu5Var2.i0(875022349);
                                    aab.P(cd5Var4.a, Boolean.valueOf(cd5Var4.b), cd5Var4.c, null, uu5Var2, 0);
                                } else {
                                    uu5Var2.i0(1355965925);
                                }
                                uu5Var2.r(false);
                                uu5Var2.r(true);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-39315189);
                                if (1.0f <= 0.0d) {
                                    h17.a("invalid weight; must be greater than zero");
                                }
                                r2 = 0;
                                et5Var3 = et5Var4;
                                mbc.d(list3, obj3, gt5Var4, vt5Var, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0, 0.0f, 0.0f, 16.0f, uu5Var2, 905969664, 224);
                                list2 = list3;
                                uu5Var2.r(false);
                                cd5Var4 = cd5Var5;
                            }
                            boolean z10 = (list2.isEmpty() || cd5Var4 == null) ? r2 : 1;
                            boolean z11 = (z6 && z7) ? 1 : r2;
                            if (z10 == 0 && z11 == 0) {
                                uu5Var2.i0(-38065393);
                                uu5Var2.r(r2);
                            } else {
                                uu5Var2.i0(-38468052);
                                m26.f(leg.J0(pr9Var, ((Boolean) uu5Var2.k(n86.a)).booleanValue() ? 8.0f : 0.0f, 0.0f, 0.0f, 0.0f, 14), ul8.N(-1311482729, new dz9(z10, cd5Var4, z11, et5Var3), uu5Var2), uu5Var2, 48, r2);
                                uu5Var2.r(r2);
                            }
                            uu5Var2.r(true);
                            uu5Var2.r(r2);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 1597824, 40);
            cd5Var2 = cd5Var3;
            z4 = z6;
            z5 = z7;
        } else {
            uu5Var.b0();
            z4 = z2;
            z5 = z3;
            cd5Var2 = cd5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: a2e
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    o2e.e(list, obj, vt5Var, gt5Var, z, str, str2, et5Var, gt5Var2, et5Var2, sr9Var, z4, z5, cd5Var2, (uu5) obj4, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(final mx6 mx6Var, final deb debVar, final gt5 gt5Var, final boolean z, final boolean z2, final ut5 ut5Var, final ut5 ut5Var2, final wt5 wt5Var, final et5 et5Var, final boolean z3, final gt5 gt5Var2, final mx6 mx6Var2, final wv0 wv0Var, final boolean z4, final boolean z5, final deb debVar2, final deb debVar3, final gt5 gt5Var3, final gt5 gt5Var4, final v30 v30Var, final sr9 sr9Var, final do7 do7Var, final float f, final float f2, final boolean z6, uu5 uu5Var, final int i) {
        Object obj;
        uu5 uu5Var2;
        uu5Var.k0(-1588708912);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(debVar) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.i(ut5Var) ? 131072 : 65536) | (uu5Var.i(ut5Var2) ? 1048576 : 524288) | (uu5Var.i(wt5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var) ? 67108864 : 33554432) | (uu5Var.h(z3) ? 536870912 : 268435456);
        int i3 = (uu5Var.i(gt5Var2) ? (char) 4 : (char) 2) | (uu5Var.i(mx6Var2) ? ' ' : (char) 16) | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 256 : 128) | (uu5Var.h(z4) ? 2048 : 1024) | (uu5Var.h(z5) ? 16384 : 8192) | (uu5Var.g(debVar2) ? (char) 0 : (char) 0) | (uu5Var.g(debVar3) ? (char) 0 : (char) 0) | (uu5Var.i(gt5Var3) ? (char) 0 : (char) 0) | (uu5Var.i(gt5Var4) ? (char) 0 : (char) 0) | (uu5Var.e(v30Var.ordinal()) ? (char) 0 : (char) 0);
        int i4 = 6 | (uu5Var.g(do7Var) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128) | (uu5Var.d(f2) ? 2048 : 1024) | (uu5Var.h(z6) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            final String strD0 = ual.d0(R.string.history_play_not_removable, uu5Var);
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            final String strD1 = ual.d0(R.string.today, uu5Var);
            final String strD2 = ual.d0(R.string.yesterday, uu5Var);
            final String strD3 = ual.d0(R.string.watch_date_unknown, uu5Var);
            boolean zG = uu5Var.g(mx6Var2);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                if (((k0) mx6Var2).isEmpty()) {
                    objT = np4.q;
                } else {
                    int iQ = kk8.Q(rl2.t0(mx6Var2, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                    Iterator it = mx6Var2.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        Object next = it2.next();
                        linkedHashMap.put(((ne6) next).a, next);
                        it = it2;
                    }
                    objT = linkedHashMap;
                }
                uu5Var.t0(objT);
            }
            final Map map = (Map) objT;
            Object[] objArr = new Object[0];
            int i5 = i2 & 7168;
            int i6 = i2 & 57344;
            boolean z7 = (i5 == 2048) | (i6 == 16384);
            Object objT2 = uu5Var.T();
            if (z7 || objT2 == jy1Var) {
                objT2 = new pt2(z, z2, (byte) 2);
                uu5Var.t0(objT2);
            }
            v76.g(do7Var, 20, objArr, (et5) objT2, et5Var, uu5Var, ((i4 >> 3) & 14) | 48 | ((i2 >> 12) & 57344), 0);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            s1b s1bVarM = leg.M(0.0f, f, 0.0f, f2, 5);
            int i7 = i4 & 112;
            boolean zG2 = ((i2 & 14) == 4) | uu5Var.g(strD1) | uu5Var.g(strD2) | uu5Var.g(strD3) | ((i2 & 112) == 32) | ((i3 & 57344) == 16384) | ((i3 & 3670016) == 1048576) | ((i3 & 458752) == 131072) | ((i3 & 234881024) == 67108864) | ((i2 & 896) == 256) | (((i7 ^ 48) > 32 && uu5Var.g(do7Var)) || (i4 & 48) == 32) | uu5Var.i(map) | ((i3 & 1879048192) == 536870912) | ((i3 & 896) == 256) | ((i3 & 29360128) == 8388608) | uu5Var.i(a6aVar) | ((i2 & 458752) == 131072) | ((i2 & 3670016) == 1048576) | ((i2 & 29360128) == 8388608) | ((i2 & 1879048192) == 536870912) | ((i3 & 7168) == 2048) | ((i3 & 14) == 4) | uu5Var.g(strD0) | ((i4 & 57344) == 16384) | (i6 == 16384) | (i5 == 2048);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == jy1Var) {
                obj = new gt5() { // from class: o1e
                    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:69:0x016e A[SYNTHETIC] */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        String str;
                        Iterator it3;
                        poh pohVar;
                        poh pohVar2;
                        mn7 mn7Var = (mn7) obj2;
                        mn7Var.getClass();
                        Iterator it4 = mx6Var.iterator();
                        while (it4.hasNext()) {
                            he6 he6Var = (he6) it4.next();
                            me6 me6Var = he6Var.a;
                            if (e77.i(me6Var, je6.a)) {
                                str = strD1;
                            } else if (e77.i(me6Var, le6.a)) {
                                str = strD2;
                            } else if (e77.i(me6Var, ke6.a)) {
                                str = strD3;
                            } else {
                                if (!(me6Var instanceof ie6)) {
                                    qp3.c();
                                    return null;
                                }
                                str = ((ie6) me6Var).a;
                            }
                            String str2 = str;
                            mx6 mx6Var3 = he6Var.e;
                            boolean zContains = debVar.contains(str2);
                            String strP = bjb.p("header_", str2);
                            String str3 = he6Var.b;
                            boolean z8 = z5;
                            deb debVar4 = debVar2;
                            deb debVar5 = debVar3;
                            if (!z8 || str3 == null) {
                                it3 = it4;
                                pohVar = null;
                            } else {
                                ArrayList arrayList = new ArrayList(rl2.t0(mx6Var3, 10));
                                Iterator it5 = mx6Var3.iterator();
                                while (it5.hasNext()) {
                                    arrayList.add(((mui) it5.next()).h);
                                }
                                pohVar = null;
                                ArrayList arrayList2 = new ArrayList();
                                int size = arrayList.size();
                                int i8 = 0;
                                int i9 = 0;
                                while (true) {
                                    it3 = it4;
                                    if (i9 >= size) {
                                        break;
                                    }
                                    Object obj3 = arrayList.get(i9);
                                    int i10 = i9 + 1;
                                    if (!debVar5.contains((String) obj3)) {
                                        arrayList2.add(obj3);
                                    }
                                    i9 = i10;
                                    it4 = it3;
                                }
                                if (!arrayList2.isEmpty()) {
                                    if (!arrayList2.isEmpty()) {
                                        int size2 = arrayList2.size();
                                        int i11 = 0;
                                        while (i11 < size2) {
                                            Object obj4 = arrayList2.get(i11);
                                            i11++;
                                            if (debVar4.contains((String) obj4) && (i8 = i8 + 1) < 0) {
                                                bn1.a0();
                                                throw null;
                                            }
                                        }
                                    }
                                    int i12 = i8;
                                    if (i12 == 0) {
                                        pohVar2 = poh.t;
                                    } else {
                                        pohVar2 = i12 == arrayList2.size() ? poh.q : poh.u;
                                    }
                                }
                                mn7Var.w0(strP, "history_header", new cz2(2116548891, true, new q1e(str2, he6Var, zContains, gt5Var4, pohVar2, str3, gt5Var, do7Var, strP)));
                                if (!zContains) {
                                    i2e i2eVar = i2e.z;
                                    mn7Var.u0(((k0) mx6Var3).b(), new nv1(mx6Var3), new nv1(mx6Var3, (byte) 26), new cz2(802480018, true, new k2e(mx6Var3, map, v30Var, wv0Var, gt5Var3, z8, a6aVar, ut5Var, ut5Var2, wt5Var, z3, z4, gt5Var2, debVar4, strD0, z6, debVar5)));
                                }
                                it4 = it3;
                            }
                            pohVar2 = pohVar;
                            mn7Var.w0(strP, "history_header", new cz2(2116548891, true, new q1e(str2, he6Var, zContains, gt5Var4, pohVar2, str3, gt5Var, do7Var, strP)));
                            if (!zContains) {
                                i2e i2eVar2 = i2e.z;
                                mn7Var.u0(((k0) mx6Var3).b(), new nv1(mx6Var3), new nv1(mx6Var3, (byte) 26), new cz2(802480018, true, new k2e(mx6Var3, map, v30Var, wv0Var, gt5Var3, z8, a6aVar, ut5Var, ut5Var2, wt5Var, z3, z4, gt5Var2, debVar4, strD0, z6, debVar5)));
                            }
                            it4 = it3;
                        }
                        if (z2) {
                            mn7.t0(mn7Var, null, new cz2(776246126, true, new u10((byte) 19, z)), 3);
                        }
                        return woi.a;
                    }
                };
                uu5Var2 = uu5Var;
                uu5Var2.t0(obj);
            } else {
                obj = objT3;
                uu5Var2 = uu5Var;
            }
            gk7.b(sr9VarF, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) obj, uu5Var2, i7, 0, 1016);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(debVar, gt5Var, z, z2, ut5Var, ut5Var2, wt5Var, et5Var, z3, gt5Var2, mx6Var2, wv0Var, z4, z5, debVar2, debVar3, gt5Var3, gt5Var4, v30Var, sr9Var, do7Var, f, f2, z6, i) { // from class: p1e
                public final /* synthetic */ et5 A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ mx6 D;
                public final /* synthetic */ wv0 E;
                public final /* synthetic */ boolean F;
                public final /* synthetic */ boolean G;
                public final /* synthetic */ deb H;
                public final /* synthetic */ deb I;
                public final /* synthetic */ gt5 J;
                public final /* synthetic */ gt5 K;
                public final /* synthetic */ v30 L;
                public final /* synthetic */ sr9 M;
                public final /* synthetic */ do7 N;
                public final /* synthetic */ float O;
                public final /* synthetic */ float P;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ deb t;
                public final /* synthetic */ gt5 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ ut5 x;
                public final /* synthetic */ ut5 y;
                public final /* synthetic */ wt5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1);
                    o2e.f(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void g(final yhd yhdVar, final int i, final boolean z, uu5 uu5Var, final int i2) {
        int i3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-95985497);
        if ((i2 & 48) == 0) {
            i3 = (uu5Var2.e(i) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.h(z) ? 256 : 128;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 145) != 144)) {
            pr9 pr9Var = pr9.q;
            if (z) {
                uu5Var2.i0(944387100);
                r4c.a(ttf.p(pr9Var, 20.0f), ((wl2) uu5Var2.k(a73.a)).a, 2.0f, 0L, 0, 0.0f, uu5Var, 390, 56);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(944560111);
                rs6.a(ez1.x(), null, ttf.p(pr9Var, 20.0f), 0L, uu5Var2, 432, 8);
                ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
                r4h.b(ual.V(R.plurals.delete_plays_button, i, new Object[]{Integer.valueOf(i)}, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: m1e
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    o2e.g(yhdVar, i, z, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void h(mui muiVar, ne6 ne6Var, v30 v30Var, wv0 wv0Var, et5 et5Var, et5 et5Var2, Boolean bool, String str, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(2135904806);
        int i2 = i | (uu5Var.i(muiVar) ? 4 : 2) | (uu5Var.i(ne6Var) ? 32 : 16) | (uu5Var.e(v30Var.ordinal()) ? 256 : 128) | (uu5Var.e(wv0Var.ordinal()) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536) | (uu5Var.g(bool) ? 1048576 : 524288) | (uu5Var.g(str) ? 8388608 : 4194304) | (uu5Var.g(sr9Var) ? 67108864 : 33554432);
        if (!uu5Var.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            uu5Var.b0();
        } else if (ne6Var != null) {
            uu5Var.i0(800049564);
            int i3 = i2 >> 9;
            int i4 = ((i2 >> 3) & 14) | (i3 & 112) | (i3 & 896) | (i2 & 7168) | ((i2 << 6) & 57344);
            int i5 = i2 << 3;
            zr4.i(ne6Var, et5Var, et5Var2, wv0Var, v30Var, false, leg.H0(sr9Var, 0.0f, 2.0f, 1), bool, str, uu5Var, i4 | (29360128 & i5) | (i5 & 234881024), 32);
            uu5Var.r(false);
        } else {
            uu5Var.i0(800420355);
            int i6 = i2 >> 9;
            int i7 = (i2 & 14) | (i6 & 112) | (i6 & 896) | (i2 & 7168) | ((i2 << 6) & 57344);
            int i8 = i2 << 3;
            zr4.j(muiVar, et5Var, et5Var2, wv0Var, v30Var, false, leg.H0(sr9Var, 0.0f, 2.0f, 1), bool, str, uu5Var, i7 | (29360128 & i8) | (i8 & 234881024));
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gd0(muiVar, ne6Var, v30Var, wv0Var, et5Var, et5Var2, bool, str, sr9Var, i, (byte) 5);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6451. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void i(java.lang.String r31, int r32, int r33, boolean r34, defpackage.et5 r35, defpackage.sr9 r36, defpackage.poh r37, defpackage.uu5 r38, int r39) {
        /*
            Method dump skipped, instruction units count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2e.i(java.lang.String, int, int, boolean, et5, sr9, poh, uu5, int):void");
    }

    public static final void j(final int i, final boolean z, final et5 et5Var, sr9 sr9Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        final sr9 sr9Var3;
        f0d f0dVarW;
        ut5 ut5Var;
        long jC;
        uu5Var.k0(-558631362);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.e(i) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.h(z) ? 32 : 16;
        }
        int i6 = i3 & 8;
        if (i6 != 0) {
            i5 = i4 | 3072;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i5 = i4 | (uu5Var.g(sr9Var2) ? 2048 : 1024);
        }
        if (uu5Var.Y(i5 & 1, (i5 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var4 = i6 != 0 ? pr9Var : sr9Var2;
            boolean z2 = i > 0 && !z;
            sr9 sr9VarJ = ttf.j(ttf.f(leg.G0(hoe.R(pr9Var), 16.0f, 12.0f), 1.0f), 48.0f, 0.0f, 2);
            ea6 ea6Var = (ea6) uu5Var.k(n86.d);
            if (ea6Var != null) {
                uu5Var.i0(811852802);
                if (z2) {
                    uu5Var.i0(26188803);
                    uu5Var.r(false);
                    jC = -4294967296L;
                } else {
                    uu5Var.i0(26190321);
                    jC = wl2.c(0.38f, ((pl8) uu5Var.k(sl8.a)).a.q);
                    uu5Var.r(false);
                }
                Object objT = uu5Var.T();
                Object obj = a13.a;
                if (objT == obj) {
                    objT = tb2.h(uu5Var);
                }
                c3a c3aVar = (c3a) objT;
                c30 c30VarB0 = qgl.b0(c3aVar, 1.05f, uu5Var, 54, 0);
                sr9 sr9VarK = sr9Var4.K(sr9VarJ);
                boolean zG = uu5Var.g(c30VarB0);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == obj) {
                    objT2 = new b24(c30VarB0, (byte) 9);
                    uu5Var.t0(objT2);
                }
                sr9 sr9VarZ = ick.Z(sr9VarK, (gt5) objT2);
                long j = jC;
                jhd jhdVar = a;
                sr9 sr9VarW = v76.w(n86.j(ayc.p(dtk.g(sr9VarZ, jhdVar), c3aVar, null, z2, null, new hgd(0), et5Var, 8), ea6Var, jhdVar, uu5Var, 384, 0), z2 ? wl2.c(0.85f, -7536924575137792L) : 0L, qt.e);
                xhd xhdVarA = uhd.a(jn4.e, xe8.E, uu5Var, 54);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                ick.c(lra.j(j, a73.a), ul8.N(746550781, new kz7(b2, i, z), uu5Var), uu5Var, 56);
                uu5Var.r(true);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b3 = 0;
                final sr9 sr9Var5 = sr9Var4;
                ut5Var = new ut5() { // from class: f2e
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        short s = i2;
                        switch (b4) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iK = nal.K(s | 1);
                                o2e.j(i, z, et5Var, sr9Var5, (uu5) obj2, iK, i3);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iK2 = nal.K(s | 1);
                                o2e.j(i, z, et5Var, sr9Var5, (uu5) obj2, iK2, i3);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(813330820);
                uu5Var.r(false);
                gjg.a(ttf.f(sr9Var4, 1.0f), null, ((pl8) uu5Var.k(sl8.a)).a.p, 0L, 0.0f, 8.0f, null, ul8.N(-2050551015, new g2e(et5Var, sr9VarJ, z2, i, z), uu5Var), uu5Var, 12779520, 90);
                sr9Var3 = sr9Var4;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var3 = sr9Var2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b4 = 1;
            ut5Var = new ut5() { // from class: f2e
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    short s = i2;
                    switch (b5) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iK = nal.K(s | 1);
                            o2e.j(i, z, et5Var, sr9Var3, (uu5) obj2, iK, i3);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iK2 = nal.K(s | 1);
                            o2e.j(i, z, et5Var, sr9Var3, (uu5) obj2, iK2, i3);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void k(final int i, final boolean z, final et5 et5Var, sr9 sr9Var, final boolean z2, boolean z3, et5 et5Var2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        boolean z4;
        int i7;
        et5 et5Var3;
        int i8;
        final sr9 sr9Var2;
        final boolean z5;
        final et5 et5Var4;
        et5 et5Var5;
        uu5Var.k0(-242308928);
        if ((i2 & 6) == 0) {
            i4 = i;
            i5 = (uu5Var.e(i4) ? 4 : 2) | i2;
        } else {
            i4 = i;
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        int i9 = i3 & 8;
        if (i9 != 0) {
            i6 = i5 | 3072;
        } else {
            i6 = i5 | (uu5Var.g(sr9Var) ? 2048 : 1024);
        }
        if ((i2 & 24576) == 0) {
            i6 |= uu5Var.h(z2) ? 16384 : 8192;
        }
        int i10 = i3 & 32;
        if (i10 != 0) {
            i7 = i6 | 196608;
            z4 = z3;
        } else {
            z4 = z3;
            i7 = i6 | (uu5Var.h(z4) ? 131072 : 65536);
        }
        int i11 = i3 & 64;
        if (i11 != 0) {
            i8 = i7 | 1572864;
            et5Var3 = et5Var2;
        } else {
            et5Var3 = et5Var2;
            i8 = i7 | (uu5Var.i(et5Var3) ? 1048576 : 524288);
        }
        byte b2 = 1;
        if (uu5Var.Y(i8 & 1, (599187 & i8) != 599186)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var3 = i9 != 0 ? pr9Var : sr9Var;
            if (i10 != 0) {
                z4 = false;
            }
            if (i11 != 0) {
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new s1e(b2);
                    uu5Var.t0(objT);
                }
                et5Var5 = (et5) objT;
            } else {
                et5Var5 = et5Var3;
            }
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            sr9 sr9VarH0 = leg.H0(ttf.h(sr9Var3, 56.0f), 4.0f, 0.0f, 2);
            et5 et5Var6 = et5Var5;
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            m26.f(leg.J0(pr9Var, zBooleanValue ? m26.e : 0.0f, 0.0f, 0.0f, 0.0f, 14), ul8.N(536611114, new lx((byte) 6, et5Var, z), uu5Var), uu5Var, 48, 0);
            boolean z6 = z4;
            sr9 sr9Var4 = sr9Var3;
            r4h.b(ual.e0(R.string.list_selection_count, new Object[]{Integer.valueOf(i4)}, uu5Var), leg.J0(new xj7(1.0f, true), zBooleanValue ? 12.0f : 4.0f, 0.0f, 0.0f, 0.0f, 14), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.g, uu5Var, 1572864, 24960, 110524);
            if (z2) {
                uu5Var.i0(-1493647593);
                m26.f(leg.J0(pr9Var, 0.0f, 0.0f, zBooleanValue ? m26.e : 0.0f, 0.0f, 11), ul8.N(-315044305, new c2e(et5Var6, z, z6), uu5Var), uu5Var, 48, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1493171898);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            z5 = z6;
            et5Var4 = et5Var6;
            sr9Var2 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z5 = z4;
            et5Var4 = et5Var3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: d2e
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o2e.k(i, z, et5Var, sr9Var2, z2, z5, et5Var4, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void l(int i, uu5 uu5Var, boolean z) {
        uu5Var.k0(-450573921);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            if (z) {
                uu5Var.i0(-540864171);
                r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var, 390, 58);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-540721943);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x10((byte) 21, i, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r4v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r4v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [uu5] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static final void m(String str, boolean z, String str2, String str3, String str4, et5 et5Var, et5 et5Var2, sr9 sr9Var, Integer num, uu5 uu5Var, int i) {
        ?? r4;
        et5 et5Var3;
        pr9 pr9Var;
        boolean z2;
        ?? r10;
        ?? r3;
        ?? r5 = uu5Var;
        r5.k0(17292491);
        int i2 = i | (r5.g(str) ? 4 : 2) | (r5.h(z) ? 32 : 16) | (r5.g(str2) ? 256 : 128) | (r5.g(str3) ? 2048 : 1024) | (r5.g(str4) ? 16384 : 8192) | (r5.i(et5Var) ? 131072 : 65536) | (r5.i(et5Var2) ? 1048576 : 524288) | (r5.g(sr9Var) ? 8388608 : 4194304) | (r5.g(num) ? 67108864 : 33554432);
        if (r5.Y(i2 & 1, (i2 & 38347923) != 38347922)) {
            l76 l76Var = (l76) r5.k(x13.h);
            int i3 = i2 >> 3;
            String strR = e77.R(z ? wh9.u : wh9.t, num, str3, str, r5, ((i2 >> 21) & 112) | (i3 & 896) | ((i2 << 9) & 7168));
            k3b k3bVarD0 = qgl.d0(0, 1, r5);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var2 = (sr9) k3bVarD0.t;
            int i4 = i2 & 14;
            kpe kpeVarA = fpe.a(str, null, r5, i4, 2);
            sr9 sr9VarK = ttf.f(sr9Var, 1.0f).K(sr9Var2);
            tz6 tz6Var = (tz6) r5.k(pz6.a);
            jy1 jy1Var = a13.a;
            if (et5Var2 == null) {
                r5.i0(-234430415);
                r5.r(false);
                et5Var3 = null;
            } else {
                r5.i0(-234430414);
                boolean zI = r5.i(l76Var) | r5.g(et5Var2);
                Object objT = r5.T();
                Object obj = objT;
                if (zI || objT == jy1Var) {
                    vg0 vg0Var = new vg0(l76Var, et5Var2, (byte) 19);
                    r5.t0(vg0Var);
                    obj = vg0Var;
                }
                r5.r(false);
                et5Var3 = (et5) obj;
            }
            boolean zI2 = r5.i(kpeVarA) | ((i2 & 458752) == 131072);
            Object objT2 = r5.T();
            Object obj2 = objT2;
            if (zI2 || objT2 == jy1Var) {
                mk4 mk4Var = new mk4(kpeVarA, et5Var, (byte) 9);
                r5.t0(mk4Var);
                obj2 = mk4Var;
            }
            sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var3, (et5) obj2, 444);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, r5, 48);
            int iHashCode = Long.hashCode(r5.U);
            scb scbVarM = r5.m();
            sr9 sr9VarF0 = v7h.f0(r5, sr9VarR);
            u03.d.getClass();
            r5.m0();
            boolean z3 = r5.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                r5.l(za7Var);
            } else {
                r5.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, r5, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, r5, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, r5, numValueOf);
            tl8.K(r5);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, r5, sr9VarF0);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarK2 = d26.f(0.6666667f, ttf.f(pr9Var2, 1.0f), false).K(kpeVarA.a);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(r5.U);
            scb scbVarM2 = r5.m();
            sr9 sr9VarF1 = v7h.f0(r5, sr9VarK2);
            r5.m0();
            if (r5.T) {
                r5.l(za7Var);
            } else {
                r5.w0();
            }
            tl8.P(e00Var, r5, wa9VarC);
            tl8.P(e00Var2, r5, scbVarM2);
            tb2.x(iHashCode2, r5, e00Var3, r5);
            tl8.P(e00Var4, r5, sr9VarF1);
            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.d(pr9Var2, 1.0f)), akd.n(r5).r, qt.e);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(r5.U);
            scb scbVarM3 = r5.m();
            sr9 sr9VarF2 = v7h.f0(r5, sr9VarW);
            r5.m0();
            if (r5.T) {
                r5.l(za7Var);
            } else {
                r5.w0();
            }
            tl8.P(e00Var, r5, wa9VarC2);
            tl8.P(e00Var2, r5, scbVarM3);
            tb2.x(iHashCode3, r5, e00Var3, r5);
            tl8.P(e00Var4, r5, sr9VarF2);
            if (strR != null) {
                r5.i0(-956812231);
                pr9Var = pr9Var2;
                qgl.a(strR, str2, ttf.d(pr9Var2, 1.0f), s73.a, r5, (i3 & 112) | 1573248, 1976);
                r5.r(false);
                z2 = false;
                r10 = 1;
            } else {
                pr9Var = pr9Var2;
                r5.i0(-956530968);
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                wa9 wa9VarC3 = tn1.c(xe8.y, false);
                int iHashCode4 = Long.hashCode(r5.U);
                scb scbVarM4 = r5.m();
                sr9 sr9VarF3 = v7h.f0(r5, sr9VarD);
                r5.m0();
                if (r5.T) {
                    r5.l(za7Var);
                } else {
                    r5.w0();
                }
                tl8.P(e00Var, r5, wa9VarC3);
                tl8.P(e00Var2, r5, scbVarM4);
                tb2.x(iHashCode4, r5, e00Var3, r5);
                tl8.P(e00Var4, r5, sr9VarF3);
                z2 = false;
                r10 = 1;
                r4h.b(c17.a(str2), null, wl2.c(0.5f, akd.n(r5).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(r5).e, r5, 0, 0, 131066);
                r5.r(true);
                r5.r(false);
            }
            r5.r(r10);
            r9g.d(str, !z, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, r10), null, false, uu5Var, i4, 24);
            ?? r6 = uu5Var;
            b3.t(r6, r10, pr9Var, 4.0f, r6);
            r4h.b(str2, null, akd.n(r6).q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, akd.o(r6).l, r6, (i2 >> 6) & 14, 24960, 109562);
            if (str4 == null) {
                r6.i0(-1288973846);
                r6.r(z2);
                r3 = r10;
            } else {
                r6.i0(-1288973845);
                t5h t5hVar = akd.o(r6).o;
                long jC = wl2.c(0.6f, akd.n(r6).q);
                r3 = r10 == true ? 1 : 0;
                r4h.b(str4, null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, r6, 0, 0, 131066);
                r6.r(z2);
            }
            r6.r(r3);
            r4 = r6;
        } else {
            r5.b0();
            r4 = r5;
        }
        f0d f0dVarW = r4.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fk7(str, z, str2, str3, str4, et5Var, et5Var2, sr9Var, num, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x0107  */
    /* JADX WARN: Code duplicated, block: B:36:0x0110  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public static final void n(int i, int i2, int i3, uu5 uu5Var, sr9 sr9Var) {
        int i4;
        int i5;
        boolean z;
        f0d f0dVarW;
        int i6;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1648547574);
        int i7 = i2 | (uu5Var.g(sr9Var) ? 4 : 2);
        if ((i3 & 2) == 0) {
            i4 = i;
            int i8 = uu5Var2.e(i4) ? 32 : 16;
            i5 = i7 | i8;
            if ((i5 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i5 & 1, z)) {
                uu5Var2.d0();
                if ((i2 & 1) != 0 || uu5Var2.D()) {
                    if ((i3 & 2) != 0) {
                        i6 = R.string.no_results_found;
                    }
                    uu5Var2.s();
                    sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    String strD0 = ual.d0(i6, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(true);
                    i4 = i6;
                } else {
                    uu5Var2.b0();
                }
                i6 = i4;
                uu5Var2.s();
                sr9 sr9VarF2 = ttf.f(sr9Var, 1.0f);
                wa9 wa9VarC2 = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC2);
                tl8.P(akd.x, uu5Var2, scbVarM2);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF1);
                String strD1 = ual.d0(i6, uu5Var2);
                zk4 zk4Var2 = sl8.a;
                r4h.b(strD1, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.k, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                i4 = i6;
            } else {
                uu5Var2.b0();
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new iw4(i4, i2, i3, sr9Var);
            }
        }
        i4 = i;
        i5 = i7 | i8;
        if ((i5 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i5 & 1, z)) {
            uu5Var2.d0();
            if ((i2 & 1) != 0) {
                if ((i3 & 2) != 0) {
                    i6 = R.string.no_results_found;
                } else {
                    i6 = i4;
                }
            } else if ((i3 & 2) != 0) {
                i6 = R.string.no_results_found;
            } else {
                i6 = i4;
            }
            uu5Var2.s();
            sr9 sr9VarF3 = ttf.f(sr9Var, 1.0f);
            wa9 wa9VarC3 = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarF3);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC3);
            tl8.P(akd.x, uu5Var2, scbVarM3);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode3));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF4);
            String strD2 = ual.d0(i6, uu5Var2);
            zk4 zk4Var3 = sl8.a;
            r4h.b(strD2, null, ((pl8) uu5Var2.k(zk4Var3)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var3)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            i4 = i6;
        } else {
            uu5Var2.b0();
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new iw4(i4, i2, i3, sr9Var);
        }
    }

    public static final void o(mx6 mx6Var, tdb tdbVar, boolean z, boolean z2, gt5 gt5Var, et5 et5Var, sr9 sr9Var, do7 do7Var, float f, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2;
        uu5Var.k0(1956719818);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(mx6Var) : uu5Var.i(mx6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(tdbVar) : uu5Var.i(tdbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 131072 : 65536;
        } else {
            et5Var2 = et5Var;
        }
        if ((i & 1572864) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= uu5Var.g(do7Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= uu5Var.d(f) ? 67108864 : 33554432;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 38347923) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            Object[] objArr = new Object[0];
            int i3 = i2 & 896;
            boolean z3 = (i3 == 256) | ((i2 & 7168) == 2048);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                objT = new pt2(z, z2, (byte) 3);
                uu5Var.t0(objT);
            }
            v76.g(do7Var, 20, objArr, (et5) objT, et5Var2, uu5Var, ((i2 >> 21) & 14) | 48 | ((i2 >> 3) & 57344), 0);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            s1b s1bVarM = leg.M(0.0f, 8.0f + f + 0.0f, 0.0f, 8.0f, 5);
            boolean z4 = ((i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(mx6Var))) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && uu5Var.i(tdbVar))) | ((i2 & 57344) == 16384) | (i3 == 256);
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new mn(mx6Var, z, tdbVar, gt5Var);
                uu5Var.t0(objT2);
            }
            gk7.b(sr9VarF, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT2, uu5Var, (i2 >> 18) & 112, 0, 1016);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e2e(mx6Var, tdbVar, z, z2, gt5Var, et5Var, sr9Var, do7Var, f, i, (byte) 0);
        }
    }

    public static final void p(mx6 mx6Var, tdb tdbVar, boolean z, boolean z2, gt5 gt5Var, et5 et5Var, sr9 sr9Var, ml7 ml7Var, float f, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2;
        uu5Var.k0(1748759164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(mx6Var) : uu5Var.i(mx6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(tdbVar) : uu5Var.i(tdbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 131072 : 65536;
        } else {
            et5Var2 = et5Var;
        }
        if ((i & 1572864) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= uu5Var.g(ml7Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= uu5Var.d(f) ? 67108864 : 33554432;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 38347923) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            Object[] objArr = new Object[0];
            int i3 = i2 & 896;
            boolean z3 = (i3 == 256) | ((i2 & 7168) == 2048);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                objT = new pt2(z, z2, (byte) 4);
                uu5Var.t0(objT);
            }
            v76.f(ml7Var, 20, objArr, (et5) objT, et5Var2, uu5Var, ((i2 >> 21) & 14) | 48 | ((i2 >> 3) & 57344), 0);
            int iD = v8k.d(uu5Var);
            v56 v56Var = new v56(iD);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            s1b s1bVar = new s1b(16.0f, 8.0f + f + 0.0f, 16.0f, 8.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            boolean zE = ((i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(mx6Var))) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && uu5Var.i(tdbVar))) | ((i2 & 57344) == 16384) | (i3 == 256) | uu5Var.e(iD);
            Object objT2 = uu5Var.T();
            if (zE || objT2 == jy1Var) {
                objT2 = new kb6(mx6Var, z, tdbVar, gt5Var, iD);
                uu5Var.t0(objT2);
            }
            jn4.n(v56Var, sr9VarF, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT2, uu5Var, ((i2 >> 15) & 896) | 1769472, 1936);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e2e(mx6Var, tdbVar, z, z2, gt5Var, et5Var, sr9Var, ml7Var, f, i, (byte) 1);
        }
    }

    public static final void q(final String str, final int i, final String str2, final List list, final et5 et5Var, sr9 sr9Var, et5 et5Var2, n58 n58Var, uu5 uu5Var, final int i2, final int i3) {
        et5 et5Var3;
        int i4;
        n58 n58Var2;
        int i5;
        final sr9 sr9Var2;
        final et5 et5Var4;
        final n58 n58Var3;
        int i6;
        uu5Var.k0(-1274019688);
        int i7 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.g(list) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        int i8 = 196608 | i7;
        int i9 = i3 & 64;
        if (i9 != 0) {
            i4 = i7 | 1769472;
            et5Var3 = et5Var2;
        } else {
            et5Var3 = et5Var2;
            i4 = i8 | (uu5Var.i(et5Var3) ? 1048576 : 524288);
        }
        int i10 = i3 & 128;
        if (i10 != 0) {
            i5 = i4 | 12582912;
            n58Var2 = n58Var;
        } else {
            n58Var2 = n58Var;
            i5 = i4 | (uu5Var.g(n58Var2) ? 8388608 : 4194304);
        }
        if (uu5Var.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            if (i9 != 0) {
                i6 = i10;
                et5Var4 = null;
            } else {
                et5Var4 = et5Var3;
                i6 = i10;
            }
            n58 n58Var4 = i6 != 0 ? null : n58Var2;
            qw7 qw7Var = new qw7(str, list, e77.i(str2, "private"), null, ez1.H(i, (i5 >> 3) & 14, uu5Var), null, null, 0, null, n58Var4, 980);
            int i11 = i5 >> 9;
            pr9 pr9Var = pr9.q;
            yg7.e((i11 & 7168) | (i11 & 112) | 392, 0, et5Var, et5Var4, uu5Var, qw7Var, pr9Var);
            sr9Var2 = pr9Var;
            n58Var3 = n58Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            et5Var4 = et5Var3;
            n58Var3 = n58Var2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, i, str2, list, et5Var, sr9Var2, et5Var4, n58Var3, i2, i3) { // from class: n1e
                public final /* synthetic */ short A;
                public final /* synthetic */ String q;
                public final /* synthetic */ int t;
                public final /* synthetic */ String u;
                public final /* synthetic */ List v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ sr9 x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ n58 z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.A = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    o2e.q(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK, this.A);
                    return woi.a;
                }
            };
        }
    }

    public static final void r(String str, int i, String str2, String str3, List list, et5 et5Var, sr9 sr9Var, et5 et5Var2, String str4, n58 n58Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        String str5;
        int i5;
        n58 n58Var2;
        int i6;
        sr9 sr9Var2;
        et5 et5Var3;
        String str6;
        n58 n58Var3;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(2045786627);
        int i7 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.g(str3) ? 2048 : 1024) | (uu5Var.g(list) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        int i8 = 1572864 | i7;
        int i9 = i3 & 128;
        if (i9 != 0) {
            i4 = i7 | 14155776;
        } else {
            i4 = i8 | (uu5Var.i(et5Var2) ? 8388608 : 4194304);
        }
        int i10 = i3 & 256;
        if (i10 != 0) {
            i5 = i4 | 100663296;
            str5 = str4;
        } else {
            str5 = str4;
            i5 = i4 | (uu5Var.g(str5) ? 67108864 : 33554432);
        }
        int i11 = i3 & 512;
        if (i11 != 0) {
            i6 = i5 | 805306368;
            n58Var2 = n58Var;
        } else {
            n58Var2 = n58Var;
            i6 = i5 | (uu5Var.g(n58Var2) ? 536870912 : 268435456);
        }
        if (uu5Var.Y(i6 & 1, (306783379 & i6) != 306783378)) {
            et5Var3 = i9 != 0 ? null : et5Var2;
            String str7 = i10 != 0 ? null : str5;
            n58 n58Var4 = i11 != 0 ? null : n58Var2;
            qw7 qw7Var = new qw7(str, list, e77.i(str3, "private"), str7, ez1.H(i, (i6 >> 3) & 14, uu5Var), str2, null, 0, null, n58Var4, 900);
            pr9 pr9Var = pr9.q;
            yg7.f(8 | ((i6 >> 12) & 112) | ((i6 >> 15) & 896) | 3072, 0, et5Var, et5Var3, uu5Var, qw7Var, pr9Var);
            sr9Var2 = pr9Var;
            str6 = str7;
            n58Var3 = n58Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            et5Var3 = et5Var2;
            str6 = str5;
            n58Var3 = n58Var2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jvb(str, i, str2, str3, list, et5Var, sr9Var2, et5Var3, str6, n58Var3, i2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean, byte] */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 c1e
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void s(defpackage.et5 r59, defpackage.ut5 r60, defpackage.ut5 r61, defpackage.wt5 r62, defpackage.gt5 r63, defpackage.ut5 r64, final defpackage.z3e r65, defpackage.qnc r66, defpackage.fj3 r67, defpackage.uu5 r68, int r69) {
        /*
            Method dump skipped, instruction units count: 2746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2e.s(et5, ut5, ut5, wt5, gt5, ut5, z3e, qnc, fj3, uu5, int):void");
    }

    public static final void t(mx6 mx6Var, tdb tdbVar, tdb tdbVar2, gt5 gt5Var, sr9 sr9Var, gt5 gt5Var2, do7 do7Var, float f, uu5 uu5Var, int i) {
        int i2;
        gt5 gt5Var3;
        gt5 gt5Var4;
        int i3;
        uu5Var.k0(-334259801);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(mx6Var) : uu5Var.i(mx6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(tdbVar) : uu5Var.i(tdbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var.g(tdbVar2) : uu5Var.i(tdbVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            gt5Var3 = gt5Var;
            i2 |= uu5Var.i(gt5Var3) ? 2048 : 1024;
        } else {
            gt5Var3 = gt5Var;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            gt5Var4 = gt5Var2;
            i2 |= uu5Var.i(gt5Var4) ? 131072 : 65536;
        } else {
            gt5Var4 = gt5Var2;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(do7Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= uu5Var.d(f) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 4793491) != 4793490)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            s1b s1bVarM = leg.M(0.0f, 8.0f + f + 0.0f, 0.0f, 8.0f, 5);
            boolean z = ((i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(mx6Var))) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && uu5Var.i(tdbVar))) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && uu5Var.i(tdbVar2))) | ((458752 & i2) == 131072) | ((i2 & 7168) == 2048);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                gt5 gt5Var5 = gt5Var4;
                i3 = i2;
                b2e b2eVar = new b2e(mx6Var, tdbVar, tdbVar2, gt5Var5, gt5Var3, (byte) 1);
                uu5Var.t0(b2eVar);
                objT = b2eVar;
            } else {
                i3 = i2;
            }
            gk7.b(sr9VarF, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT, uu5Var, (i3 >> 15) & 112, 0, 1016);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ul9(mx6Var, tdbVar, tdbVar2, gt5Var, sr9Var, gt5Var2, do7Var, f, i, (byte) 4);
        }
    }

    public static final void u(mx6 mx6Var, tdb tdbVar, tdb tdbVar2, gt5 gt5Var, sr9 sr9Var, gt5 gt5Var2, ml7 ml7Var, float f, uu5 uu5Var, int i) {
        int i2;
        int i3;
        uu5Var.k0(1010477145);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(mx6Var) : uu5Var.i(mx6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(tdbVar) : uu5Var.i(tdbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var.g(tdbVar2) : uu5Var.i(tdbVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(ml7Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= uu5Var.d(f) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 4793491) != 4793490)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            v56 v56Var = new v56(v8k.d(uu5Var));
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            s1b s1bVar = new s1b(16.0f, 8.0f + f + 0.0f, 16.0f, 8.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            boolean z = ((i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(mx6Var))) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && uu5Var.i(tdbVar))) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && uu5Var.i(tdbVar2))) | ((458752 & i2) == 131072) | ((i2 & 7168) == 2048);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                i3 = i2;
                b2e b2eVar = new b2e(mx6Var, tdbVar, tdbVar2, gt5Var2, gt5Var, (byte) 0);
                uu5Var.t0(b2eVar);
                objT = b2eVar;
            } else {
                i3 = i2;
            }
            jn4.n(v56Var, sr9VarF, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, ((i3 >> 12) & 896) | 1769472, 1936);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ul9(mx6Var, tdbVar, tdbVar2, gt5Var, sr9Var, gt5Var2, ml7Var, f, i, (byte) 3);
        }
    }
}
