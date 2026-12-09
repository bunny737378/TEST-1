package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class au0 {
    public static final Map a = jk8.S(new k3b(0, Integer.valueOf(R.string.avatar_mood_smile)), new k3b(2, Integer.valueOf(R.string.avatar_mood_wink)), new k3b(3, Integer.valueOf(R.string.avatar_mood_wow)), new k3b(4, Integer.valueOf(R.string.avatar_mood_sleepy)), new k3b(6, Integer.valueOf(R.string.avatar_mood_starry)), new k3b(8, Integer.valueOf(R.string.avatar_mood_grumpy)));

    public static final void a(bu0 bu0Var, boolean z, sr9 sr9Var, gt5 gt5Var, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        boolean z2;
        gt5 gt5Var2;
        byte b;
        za7 za7Var;
        int i2;
        Object obj;
        int i3;
        jy1 jy1Var;
        int i4;
        jy1 jy1Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1440548119);
        int i5 = i | (uu5Var2.i(bu0Var) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.g(sr9Var) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192) | (uu5Var2.i(et5Var2) ? 131072 : 65536) | (uu5Var2.i(et5Var3) ? 1048576 : 524288);
        if (uu5Var2.Y(i5 & 1, (599187 & i5) != 599186)) {
            int i6 = i5 >> 6;
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 8.0f, 0.0f, 20.0f, 0.0f, 10);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            ick.g(et5Var, null, false, null, null, null, wpa.e, uu5Var2, ((i5 >> 12) & 14) | 1572864, 62);
            String strD0 = ual.d0(R.string.avatar_picker_customise, uu5Var2);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.g;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(strD0, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131068);
            String strD1 = ual.d0(R.string.avatar_picker_surprise, uu5Var);
            jw6 jw6VarB = s6e.d;
            if (jw6VarB != null) {
                b = 0;
            } else {
                iw6 iw6Var = new iw6("Outlined.Shuffle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(10.59f, 9.17f, 5.41f, 4.0f);
                q6bVarE.h(4.0f, 5.41f);
                tb2.B(q6bVarE, 5.17f, 5.17f, 1.42f, -1.41f);
                q6bVarE.j(14.5f, 4.0f);
                q6bVarE.i(2.04f, 2.04f);
                q6bVarE.h(4.0f, 18.59f);
                q6bVarE.h(5.41f, 20.0f);
                q6bVarE.h(17.96f, 7.46f);
                q6bVarE.h(20.0f, 9.5f);
                q6bVarE.h(20.0f, 4.0f);
                q6bVarE.g(-5.5f);
                q6bVarE.c();
                q6bVarE.j(14.83f, 13.41f);
                q6bVarE.i(-1.41f, 1.41f);
                q6bVarE.i(3.13f, 3.13f);
                q6bVarE.h(14.5f, 20.0f);
                q6bVarE.h(20.0f, 20.0f);
                q6bVarE.o(-5.5f);
                tb2.B(q6bVarE, -2.04f, 2.04f, -3.13f, -3.13f);
                b = 0;
                iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                s6e.d = jw6VarB;
            }
            int i7 = i5 & 7168;
            int i8 = (i7 == 2048 ? (byte) 1 : b) | (uu5Var.i(bu0Var) ? 1 : 0);
            Object objT = uu5Var.T();
            jy1 jy1Var3 = a13.a;
            if (i8 != 0 || objT == jy1Var3) {
                gt5Var2 = gt5Var;
                objT = new nt0(gt5Var2, bu0Var, b);
                uu5Var.t0(objT);
            } else {
                gt5Var2 = gt5Var;
            }
            qf2.b(b, (et5) objT, uu5Var, jw6VarB, strD1);
            uu5Var.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarH0 = leg.H0(bf3.c0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), bf3.a0(uu5Var), true), 20.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, b);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            d77.a(bu0Var, dtk.g(ttf.p(leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), 128.0f), khd.a).K(new tk6(xe8.H)), null, uu5Var, i5 & 14, 4);
            boolean z4 = bu0Var.g;
            int i9 = bu0Var.a;
            sr9 sr9VarJ1 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13);
            hgd hgdVar = new hgd(2);
            boolean zI = (i7 == 2048) | uu5Var.i(bu0Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var3) {
                objT2 = new ot0(gt5Var2, bu0Var, (byte) 0);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarJ = ttf.j(o7g.v0(sr9VarJ1, z4, hgdVar, (gt5) objT2), 48.0f, 0.0f, 2);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarJ);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            String strD2 = ual.d0(R.string.avatar_picker_animated, uu5Var);
            t5h t5hVar2 = ((pl8) uu5Var.k(zk4Var)).b.j;
            za7 za7Var3 = za7Var;
            long j = ((pl8) uu5Var.k(zk4Var)).a.q;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(strD2, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 0, 0, 131064);
            byte b2 = 2;
            lt4.g(bu0Var.g, null, null, false, uu5Var, 48, 12);
            uu5Var.r(true);
            f(R.string.avatar_picker_mood, 48, 0, uu5Var, leg.J0(pr9Var, 0.0f, 16.0f, 0.0f, 0.0f, 13));
            ee0 ee0Var = new ee0(10.0f, true, new ds());
            s1b s1bVarL = leg.L(1, 0.0f);
            boolean zI2 = uu5Var.i(bu0Var) | (i7 == 2048);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == jy1Var3) {
                objT3 = new ot0(bu0Var, gt5Var2);
                uu5Var.t0(objT3);
            }
            gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT3, uu5Var, 24960, 0, 1003);
            f(R.string.avatar_picker_background, 0, 2, uu5Var, null);
            int[] iArr = bu0.m;
            int i10 = bu0Var.c;
            int[] iArr2 = bu0.n;
            boolean zI3 = (i7 == 2048) | uu5Var.i(bu0Var);
            Object objT4 = uu5Var.T();
            if (zI3 || objT4 == jy1Var3) {
                objT4 = new ot0(gt5Var2, bu0Var, b2);
                uu5Var.t0(objT4);
            }
            uu5Var2 = uu5Var;
            g(iArr, i10, iArr2, (gt5) objT4, uu5Var2, 0, 0);
            HashMap map = ys0.a;
            Integer numValueOf2 = Integer.valueOf(i9);
            Object obj2 = map.get(numValueOf2);
            if (obj2 == null) {
                i2 = i9;
                Boolean boolValueOf = Boolean.valueOf(ys0.b(i2, new p60((byte) 13)));
                map.put(numValueOf2, boolValueOf);
                obj = boolValueOf;
            } else {
                i2 = i9;
                obj = obj2;
            }
            byte b3 = 3;
            if (((Boolean) obj).booleanValue()) {
                uu5Var2.i0(646438891);
                f(i2 >= 24 ? R.string.avatar_picker_glow : R.string.avatar_picker_colour, 0, 2, uu5Var2, null);
                int[] iArr3 = bu0.o;
                int i11 = bu0Var.d;
                boolean zI4 = (i7 == 2048) | uu5Var2.i(bu0Var);
                Object objT5 = uu5Var2.T();
                if (zI4) {
                    jy1Var2 = jy1Var3;
                } else {
                    jy1Var2 = jy1Var3;
                    if (objT5 == jy1Var2) {
                    }
                    i3 = i2;
                    jy1Var = jy1Var2;
                    g(iArr3, i11, null, (gt5) objT5, uu5Var2, 0, 4);
                    uu5Var2.r(false);
                }
                objT5 = new ot0(gt5Var2, bu0Var, b3);
                uu5Var2.t0(objT5);
                i3 = i2;
                jy1Var = jy1Var2;
                g(iArr3, i11, null, (gt5) objT5, uu5Var2, 0, 4);
                uu5Var2.r(false);
            } else {
                i3 = i2;
                jy1Var = jy1Var3;
                uu5Var2.i0(646757943);
                uu5Var2.r(false);
            }
            HashMap map2 = ys0.b;
            Integer numValueOf3 = Integer.valueOf(i3);
            Object obj3 = map2.get(numValueOf3);
            Object obj4 = obj3;
            if (obj3 == null) {
                Boolean boolValueOf2 = Boolean.valueOf(ys0.b(i3, new p60((byte) 12)));
                map2.put(numValueOf3, boolValueOf2);
                obj4 = boolValueOf2;
            }
            if (((Boolean) obj4).booleanValue()) {
                uu5Var2.i0(646796972);
                f(R.string.avatar_picker_skin, 0, 2, uu5Var2, null);
                int[] iArr4 = bu0.p;
                int i12 = bu0Var.e;
                boolean zI5 = (i7 == 2048) | uu5Var2.i(bu0Var);
                Object objT6 = uu5Var2.T();
                if (zI5 || objT6 == jy1Var) {
                    objT6 = new ot0(gt5Var2, bu0Var, (byte) 4);
                    uu5Var2.t0(objT6);
                }
                g(iArr4, i12, null, (gt5) objT6, uu5Var2, 0, 4);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(646961303);
                uu5Var2.r(false);
            }
            bvc.s(pr9Var, 16.0f, uu5Var2, true);
            sr9 sr9VarI0 = leg.I0(20.0f, 8.0f, 20.0f, 20.0f, ttf.f(pr9Var, 1.0f));
            bo2 bo2VarA3 = zn2.a(new ee0(6.0f, true, new ds()), pg1Var, uu5Var2, 6);
            int iHashCode5 = Long.hashCode(uu5Var2.U);
            scb scbVarM5 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarI0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var3);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA3);
            tl8.P(e00Var2, uu5Var2, scbVarM5);
            tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            if (bu0Var.c(z)) {
                uu5Var2.i0(-492510145);
                rpe.j(et5Var3, ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), false, null, qr1.b(-60215441489920L, -59928761012846592L, 0L, 0L, uu5Var2, 12), null, null, null, null, wpa.f, uu5Var, ((i5 >> 18) & 14) | 805306368, 492);
                if (z4) {
                    z2 = z;
                    if (!bu0.a(bu0Var, 0, 0, 0, 0, false, 63).c(z2)) {
                        i4 = R.string.avatar_picker_note_still;
                    }
                    r4h.b(ual.d0(i4, uu5Var), ttf.f(pr9Var, 1.0f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 130040);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    z2 = z;
                }
                i4 = R.string.avatar_picker_note_all;
                r4h.b(ual.d0(i4, uu5Var), ttf.f(pr9Var, 1.0f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 130040);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                z2 = z;
                uu5Var2.i0(-491470219);
                in4.d((i6 & 7168) | 432, 16, et5Var2, uu5Var2, null, ual.d0(R.string.avatar_picker_use, uu5Var2), true, false);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            z2 = z;
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pt0(bu0Var, z2, sr9Var, gt5Var2, et5Var, et5Var2, et5Var3, i);
        }
    }

    public static final void b(int i, boolean z, sr9 sr9Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        Object next;
        int i3 = i;
        uu5Var.k0(777478659);
        int i4 = i2 | (uu5Var.e(i3) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z2 = (i4 & 14) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z2 || objT == obj) {
                ArrayList arrayList = bu0.l;
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i5 = 0;
                int i6 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    int iIntValue = ((Number) obj2).intValue();
                    List list = bu0.h;
                    int i8 = (i3 * 31) + i6;
                    int i9 = i8 >> 31;
                    int i10 = ~i8;
                    yfk yfkVar = new yfk();
                    yfkVar.u = i8;
                    yfkVar.v = i9;
                    yfkVar.w = 0;
                    yfkVar.x = 0;
                    yfkVar.y = i10;
                    yfkVar.z = (i8 << 10) ^ (i9 >>> 4);
                    if ((i8 | i9 | i10) == 0) {
                        ds.i("Initial state must have at least one non-zero element.");
                        return;
                    }
                    for (int i11 = 0; i11 < 64; i11++) {
                        yfkVar.b();
                    }
                    arrayList2.add(ae0.n(yfkVar, false, Integer.valueOf(iIntValue), 44));
                    i3 = i;
                    i6 = i7;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size2 = arrayList2.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj3 = arrayList2.get(i12);
                    i12++;
                    bu0 bu0Var = (bu0) obj3;
                    bu0Var.getClass();
                    Iterator it = cu0.v.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((cu0) next).q.contains(Integer.valueOf(bu0Var.a)));
                    cu0 cu0Var = (cu0) next;
                    Object arrayList3 = linkedHashMap.get(cu0Var);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(cu0Var, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                uu5Var.t0(linkedHashMap);
                objT = linkedHashMap;
            }
            Object obj4 = (Map) objT;
            v56 v56Var = new v56(4);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            s1b s1bVarM = leg.M(20.0f, 0.0f, 20.0f, 24.0f, 2);
            boolean zI = ((i4 & 112) == 32) | uu5Var.i(obj4) | ((i4 & 7168) == 2048);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new qt0(obj4, z, (Object) gt5Var, (byte) 0);
                uu5Var.t0(objT2);
            }
            jn4.n(v56Var, sr9Var, null, s1bVarM, ee0Var2, ee0Var, null, false, null, null, (gt5) objT2, uu5Var, ((i4 >> 3) & 112) | 1769472, 1940);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rt0(i, z, sr9Var, gt5Var, i2);
        }
    }

    public static final void c(boolean z, bu0 bu0Var, et5 et5Var, ut5 ut5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        bu0 bu0VarH;
        et5Var.getClass();
        ut5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(731846931);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(bu0Var) ? 32 : 16) | (uu5Var.i(ut5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new q10((byte) 16);
                uu5Var.t0(objT);
            }
            c4b c4bVar = (c4b) bf3.W(objArr, (et5) objT, uu5Var, 48);
            Object[] objArr2 = new Object[0];
            boolean zI = uu5Var.i(bu0Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new qi(bu0Var, (byte) 11);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) bf3.W(objArr2, (et5) objT2, uu5Var, 0);
            String str = (String) e4aVar.getValue();
            if (str != null) {
                List list = bu0.h;
                bu0VarH = ae0.h(str);
            } else {
                bu0VarH = null;
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-568174420, new ld0(bu0VarH, z, e4aVar, ut5Var, gt5Var, c4bVar), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob(z, bu0Var, et5Var, ut5Var, gt5Var, i);
        }
    }

    public static final void d(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5 uu5Var2;
        uu5Var.k0(1474963918);
        byte b = 2;
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            uu5Var2 = uu5Var;
            rs6.a(uh7.Q(), null, leg.F0(v76.w(ttf.p(sr9Var, 22.0f), -60215441489920L, khd.a), 4.0f), -59928761012846592L, uu5Var2, 3120, 0);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, b);
        }
    }

    public static final void e(bu0 bu0Var, int i, boolean z, et5 et5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        long j;
        float f;
        po5 po5Var;
        long j2;
        uu5Var.k0(1785064186);
        int i3 = i2 | (uu5Var.i(bu0Var) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            hgd hgdVar = new hgd(3);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarI0 = u6e.i0(pr9Var, z, false, hgdVar, et5Var, 10);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.H, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarI0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarP = ttf.p(pr9Var, 52.0f);
            if (z) {
                uu5Var.i0(1290179355);
                j = akd.n(uu5Var).q;
                f = 2.0f;
            } else {
                uu5Var.i0(1290181312);
                j = akd.n(uu5Var).B;
                f = 1.0f;
            }
            ll1 ll1VarC = h8e.c(f, j);
            uu5Var.r(false);
            jhd jhdVar = khd.a;
            d77.a(bu0Var, dtk.g(leg.F0(ual.e(sr9VarP, ll1VarC.a, ll1VarC.b, jhdVar), 3.0f), jhdVar), null, uu5Var, i3 & 14, 4);
            String strD0 = ual.d0(i, uu5Var);
            t5h t5hVar = akd.o(uu5Var).n;
            if (z) {
                po5Var = po5.z;
                uu5Var.i0(1290195533);
                j2 = akd.n(uu5Var).q;
            } else {
                po5Var = po5.x;
                uu5Var.i0(1290196852);
                j2 = akd.n(uu5Var).s;
            }
            uu5Var.r(false);
            r4h.b(strD0, null, j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVar, uu5Var, 0, 24576, 114618);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rt0(bu0Var, i, z, et5Var, i2);
        }
    }

    public static final void f(final int i, final int i2, final int i3, uu5 uu5Var, sr9 sr9Var) {
        final sr9 sr9Var2;
        uu5Var.k0(-729346033);
        int i4 = (uu5Var.e(i) ? 4 : 2) | i2;
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            sr9 sr9VarJ0 = i5 != 0 ? leg.J0(pr9.q, 0.0f, 14.0f, 0.0f, 0.0f, 13) : sr9Var;
            String strD0 = ual.d0(i, uu5Var);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.n;
            r4h.b(strD0, leg.J0(sr9VarJ0, 0.0f, 0.0f, 0.0f, 6.0f, 7), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            sr9Var2 = sr9VarJ0;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: tt0
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    au0.f(i, iK, i3, (uu5) obj, sr9Var2);
                    return woi.a;
                }
            };
        }
    }

    public static final void g(int[] iArr, int i, int[] iArr2, gt5 gt5Var, uu5 uu5Var, int i2, int i3) {
        int[] iArr3;
        int i4;
        int[] iArr4;
        uu5Var.k0(1406183013);
        int i5 = i2 | (uu5Var.i(iArr) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            iArr3 = iArr2;
        } else {
            iArr3 = iArr2;
            i4 = i5 | (uu5Var.i(iArr3) ? 256 : 128);
        }
        int i7 = i4 | (uu5Var.i(gt5Var) ? 2048 : 1024);
        if (uu5Var.Y(i7 & 1, (i7 & 1171) != 1170)) {
            iArr4 = i6 != 0 ? null : iArr3;
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            s1b s1bVar = new s1b(4.0f, 4.0f, 4.0f, 4.0f);
            boolean zI = uu5Var.i(iArr) | uu5Var.i(iArr4) | ((i7 & 112) == 32) | ((i7 & 7168) == 2048);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new w6(iArr, iArr4, i, gt5Var);
                uu5Var.t0(objT);
            }
            gk7.d(null, null, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24960, 0, 1003);
        } else {
            uu5Var.b0();
            iArr4 = iArr3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new st0(iArr, i, iArr4, gt5Var, i2, i3);
        }
    }
}
