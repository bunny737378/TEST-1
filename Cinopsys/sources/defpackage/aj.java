package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aj implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ aj(x44 x44Var, gt5 gt5Var, sr9 sr9Var, l8g l8gVar) {
        this.q = (byte) 20;
        this.u = x44Var;
        this.w = gt5Var;
        this.v = sr9Var;
        this.t = l8gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v13 */
    private final Object a(Object obj, Object obj2) {
        ?? r15;
        Object obj3;
        zd9 zd9Var;
        l8g l8gVar;
        uu5 uu5Var;
        uu5 uu5Var2;
        wu3 wu3Var;
        x44 x44Var = (x44) this.u;
        gt5 gt5Var = (gt5) this.w;
        sr9 sr9Var = (sr9) this.v;
        l8g l8gVar2 = (l8g) this.t;
        uu5 uu5Var3 = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        float f = c44.c;
        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            ea6 ea6VarQ = n86.q(uu5Var3);
            z9h z9hVar = x44Var.c;
            zd9 zd9Var2 = x44Var.h;
            tdb tdbVar = x44Var.d;
            int iOrdinal = z9hVar.ordinal();
            ws4<z9h> ws4Var = z9h.w;
            boolean zI = uu5Var3.i(ws4Var);
            Object objT = uu5Var3.T();
            Object obj4 = a13.a;
            if (zI || objT == obj4) {
                objT = new o34(ws4Var, (byte) 0);
                uu5Var3.t0(objT);
            }
            qx3 qx3VarB = w2b.b(iOrdinal, (et5) objT, uu5Var3, 0, 2);
            Object objT2 = uu5Var3.T();
            if (objT2 == obj4) {
                objT2 = jn4.B(uu5Var3);
                uu5Var3.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            uu5Var3.i0(1369657987);
            ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
            Iterator it = ws4Var.iterator();
            while (true) {
                Iterator it2 = it;
                if (!it.hasNext()) {
                    break;
                }
                arrayList.add(fo7.a(0, 3, uu5Var3));
                it = it2;
            }
            uu5Var3.r(false);
            uu5Var3.i0(1369660045);
            ArrayList arrayList2 = new ArrayList(rl2.t0(ws4Var, 10));
            for (z9h z9hVar2 : ws4Var) {
                hc3 hc3Var2 = hc3Var;
                l8g l8gVar3 = l8gVar2;
                arrayList2.add(wpa.k((do7) arrayList.get(z9hVar2.ordinal()), ((ccb) jk8.R(z9hVar2, tdbVar)).b != null, uu5Var3));
                l8gVar2 = l8gVar3;
                hc3Var = hc3Var2;
            }
            hc3 hc3Var3 = hc3Var;
            l8g l8gVar4 = l8gVar2;
            uu5Var3.r(false);
            do7 do7Var = (do7) arrayList.get(((c4b) qx3VarB.e.u).h());
            z9h z9hVar3 = (z9h) ws4Var.get(qx3VarB.q());
            yj2 yj2VarX = ual.X(f, uu5Var3);
            Object objT3 = uu5Var3.T();
            if (objT3 == obj4) {
                objT3 = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT3);
            }
            e4a e4aVar = (e4a) objT3;
            Object objT4 = uu5Var3.T();
            if (objT4 == obj4) {
                objT4 = new b4b(0.0f);
                uu5Var3.t0(objT4);
            }
            b4b b4bVar = (b4b) objT4;
            c44.d(yj2VarX, e4aVar, b4bVar, uu5Var3, 432);
            c44.c(do7Var, yj2VarX, e4aVar, uu5Var3, 384);
            uu5Var3.i0(1369685066);
            g2 g2Var = new g2(ws4Var);
            while (g2Var.hasNext()) {
                g2 g2Var2 = g2Var;
                z9h z9hVar4 = (z9h) g2Var.next();
                c44.k(((ccb) jk8.R(z9hVar4, tdbVar)).a, zd9Var2, (do7) arrayList.get(z9hVar4.ordinal()), uu5Var3, 0);
                arrayList = arrayList;
                g2Var = g2Var2;
                tdbVar = tdbVar;
            }
            tdb tdbVar2 = tdbVar;
            ArrayList arrayList3 = arrayList;
            uu5Var3.r(false);
            z9h z9hVar5 = x44Var.c;
            boolean zG = uu5Var3.g(gt5Var);
            Object objT5 = uu5Var3.T();
            if (zG || objT5 == obj4) {
                objT5 = new ln(gt5Var, (byte) 27);
                uu5Var3.t0(objT5);
            }
            c44.j(z9hVar5, qx3VarB, (gt5) objT5, uu5Var3, 0);
            boolean zG2 = uu5Var3.g(yj2VarX) | uu5Var3.g(do7Var);
            Object objT6 = uu5Var3.T();
            if (zG2 || objT6 == obj4) {
                objT6 = new b44(e4aVar, yj2VarX, b4bVar, do7Var);
                uu5Var3.t0(objT6);
            }
            b44 b44Var = (b44) objT6;
            Object objT7 = uu5Var3.T();
            if (objT7 == obj4) {
                objT7 = tl8.B(new cf4(0.0f));
                uu5Var3.t0(objT7);
            }
            e4a e4aVar2 = (e4a) objT7;
            Object[] objArr = new Object[0];
            Object objT8 = uu5Var3.T();
            if (objT8 == obj4) {
                objT8 = new k23((byte) 26);
                uu5Var3.t0(objT8);
            }
            e4a e4aVar3 = (e4a) bf3.W(objArr, (et5) objT8, uu5Var3, 48);
            Object[] objArr2 = new Object[0];
            Object objT9 = uu5Var3.T();
            if (objT9 == obj4) {
                objT9 = new k23((byte) 27);
                uu5Var3.t0(objT9);
            }
            e4a e4aVar4 = (e4a) bf3.W(objArr2, (et5) objT9, uu5Var3, 48);
            Object[] objArr3 = new Object[0];
            Object objT10 = uu5Var3.T();
            if (objT10 == obj4) {
                objT10 = new k23((byte) 28);
                uu5Var3.t0(objT10);
            }
            e4a e4aVar5 = (e4a) bf3.W(objArr3, (et5) objT10, uu5Var3, 48);
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var3).f, uu5Var3).d() + 56.0f + 0.0f + f + 0.0f + (x44Var.a ? ((cf4) e4aVar2.getValue()).q : 0.0f) + 0.0f;
            sr9 sr9VarL = e77.L(ttf.d(sr9Var, 1.0f), b44Var, null);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarL);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(ci7.l0);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, wa9VarC);
            tl8.P(akd.x, uu5Var3, scbVarM);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF0);
            c44.f(ea6VarQ, uu5Var3, 0);
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            boolean zI2 = uu5Var3.i(ws4Var);
            Object objT11 = uu5Var3.T();
            if (zI2 || objT11 == obj4) {
                objT11 = new vf0(ws4Var, (byte) 1);
                uu5Var3.t0(objT11);
            }
            e77.d(qx3VarB, sr9VarD, null, null, 0, 0.0f, null, null, false, (gt5) objT11, null, null, null, null, ul8.N(-411235938, new n34(ws4Var, x44Var, gt5Var, fD, l8gVar4, arrayList3, ea6VarQ, arrayList2, e4aVar5), uu5Var3), uu5Var3, 48, 196608, 31740);
            y9h y9hVar = ((ccb) jk8.R(z9hVar3, tdbVar2)).a;
            boolean z = x44Var.a;
            boolean zI3 = uu5Var3.i(hc3Var3) | uu5Var3.g(qx3VarB);
            Object objT12 = uu5Var3.T();
            if (zI3 || objT12 == obj4) {
                objT12 = new sj1(hc3Var3, qx3VarB, (byte) 1);
                uu5Var3.t0(objT12);
            }
            gt5 gt5Var2 = (gt5) objT12;
            et5 et5Var = l8gVar4.a;
            boolean zG3 = uu5Var3.g(gt5Var);
            Object objT13 = uu5Var3.T();
            if (zG3 || objT13 == obj4) {
                objT13 = new ln(gt5Var, (byte) 28);
                uu5Var3.t0(objT13);
            }
            gt5 gt5Var3 = (gt5) objT13;
            boolean zE = uu5Var3.e(z9hVar3.ordinal()) | uu5Var3.g(e4aVar3) | uu5Var3.g(e4aVar4);
            Object objT14 = uu5Var3.T();
            if (zE || objT14 == obj4) {
                objT14 = new u01((byte) 12, e4aVar3, (Object) z9hVar3, (Object) e4aVar4);
                uu5Var3.t0(objT14);
            }
            et5 et5Var2 = (et5) objT14;
            Object objT15 = uu5Var3.T();
            byte b = 4;
            if (objT15 == obj4) {
                objT15 = new vj3(e4aVar2, b);
                uu5Var3.t0(objT15);
            }
            c44.g(z9hVar3, y9hVar, zd9Var2, z, yj2VarX, ea6VarQ, do7Var, gt5Var2, et5Var, gt5Var3, et5Var2, (gt5) objT15, uu5Var3, 0);
            uu5 uu5Var4 = uu5Var3;
            uu5Var4.r(true);
            if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                uu5Var4.i0(-486395215);
                mx6 mx6Var = x44Var.e;
                y9h y9hVar2 = ((ccb) jk8.R(z9h.t, tdbVar2)).a;
                w9h w9hVar = y9hVar2 instanceof w9h ? (w9h) y9hVar2 : null;
                boolean zG4 = uu5Var4.g(gt5Var) | uu5Var4.g(e4aVar3);
                Object objT16 = uu5Var4.T();
                if (zG4 || objT16 == obj4) {
                    objT16 = new bd2((Object) gt5Var, (Object) e4aVar3, (byte) 28);
                    uu5Var4.t0(objT16);
                }
                ut5 ut5Var = (ut5) objT16;
                boolean zG5 = uu5Var4.g(e4aVar3);
                Object objT17 = uu5Var4.T();
                if (zG5 || objT17 == obj4) {
                    objT17 = new kt2(e4aVar3, (byte) 17);
                    uu5Var4.t0(objT17);
                }
                h7e.k(mx6Var, w9hVar, ut5Var, (et5) objT17, uu5Var4, 0);
                r15 = 0;
                uu5Var4.r(false);
            } else {
                r15 = 0;
                uu5Var4.i0(-485952194);
                uu5Var4.r(false);
            }
            v2 v2Var = x44Var.i;
            if (v2Var == null) {
                uu5Var4.i0(-485913910);
                uu5Var4.r(r15);
                obj3 = obj4;
                l8gVar = l8gVar4;
                zd9Var = zd9Var2;
                uu5Var = uu5Var4;
            } else {
                uu5Var4.i0(-485913909);
                y9h y9hVar3 = x44Var.b().a;
                boolean zG6 = uu5Var4.g(gt5Var);
                Object objT18 = uu5Var4.T();
                if (zG6 || objT18 == obj4) {
                    objT18 = new hu2(gt5Var, (byte) 4);
                    uu5Var4.t0(objT18);
                }
                obj3 = obj4;
                n7b.p(y9hVar3, zd9Var2, v2Var, l8gVar4, (et5) objT18, uu5Var4, 0);
                zd9Var = zd9Var2;
                l8gVar = l8gVar4;
                uu5 uu5Var5 = uu5Var4;
                uu5Var5.r(r15);
                uu5Var = uu5Var5;
            }
            v2 v2Var2 = x44Var.j;
            if (v2Var2 == null) {
                uu5Var.i0(-485586798);
                uu5Var.r(r15);
            } else {
                uu5Var.i0(-485586797);
                boolean zG7 = uu5Var.g(gt5Var);
                Object objT19 = uu5Var.T();
                if (zG7 || objT19 == obj3) {
                    objT19 = new hu2(gt5Var, (byte) 5);
                    uu5Var.t0(objT19);
                }
                vbb.J(v2Var2, l8gVar, (et5) objT19, uu5Var, r15);
                uu5Var.r(r15);
            }
            if (((Boolean) e4aVar5.getValue()).booleanValue()) {
                uu5Var.i0(-485354576);
                ArrayList arrayListZ = c6e.Z(x44Var.c(), x44Var.b().a, zd9Var);
                t8g t8gVar = (t8g) uu5Var.k(w8g.a);
                eh ehVar = x44Var.c().C;
                ea8 ea8Var = (ehVar == null || (wu3Var = ehVar.a.e) == null) ? null : wu3Var.a;
                boolean zG8 = uu5Var.g(e4aVar5);
                Object objT20 = uu5Var.T();
                if (zG8 || objT20 == obj3) {
                    objT20 = new kt2(e4aVar5, (byte) 18);
                    uu5Var.t0(objT20);
                }
                uu5 uu5Var6 = uu5Var;
                o7g.j(arrayListZ, t8gVar, ea8Var, zd9Var, (et5) objT20, uu5Var6, 0);
                uu5 uu5Var7 = uu5Var6;
                uu5Var7.r(r15);
                uu5Var2 = uu5Var7;
            } else {
                uu5Var.i0(-485033602);
                uu5Var.r(r15);
                uu5Var2 = uu5Var;
            }
            if (((Boolean) e4aVar4.getValue()).booleanValue()) {
                uu5Var2.i0(-484991287);
                mx6 mx6Var2 = x44Var.f;
                y9h y9hVar4 = ((ccb) jk8.R(z9h.u, tdbVar2)).a;
                x9h x9hVar = y9hVar4 instanceof x9h ? (x9h) y9hVar4 : null;
                boolean zG9 = uu5Var2.g(gt5Var) | uu5Var2.g(e4aVar4);
                Object objT21 = uu5Var2.T();
                if (zG9 || objT21 == obj3) {
                    objT21 = new fp2(gt5Var, e4aVar4, (byte) 3);
                    uu5Var2.t0(objT21);
                }
                gt5 gt5Var4 = (gt5) objT21;
                boolean zG10 = uu5Var2.g(e4aVar4);
                Object objT22 = uu5Var2.T();
                if (zG10 || objT22 == obj3) {
                    objT22 = new kt2(e4aVar4, (byte) 15);
                    uu5Var2.t0(objT22);
                }
                h7e.G(mx6Var2, x9hVar, gt5Var4, (et5) objT22, uu5Var2, 0);
                uu5Var2.r(r15);
            } else {
                uu5Var2.i0(-484571330);
                uu5Var2.r(r15);
            }
        } else {
            uu5Var3.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Object acdVar;
        gce gceVar;
        Object acdVar2;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        byte b2 = 4;
        byte b3 = 17;
        byte b4 = 15;
        jy1 jy1Var = a13.a;
        byte b5 = 2;
        byte b6 = 0;
        byte b7 = 1;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.w;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                o7g.b((yc5) obj4, (rc5) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                dbg.o((jw6) obj4, (String) obj3, (String) obj5, (et5) obj6, (uu5) obj, nal.K(1));
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                hoe.f((hd0) obj4, (String) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(1));
                return woiVar;
            case 3:
                mg0 mg0Var = (mg0) obj4;
                m2b m2bVar = ((qx3) obj3).e;
                ws4 ws4Var = (ws4) obj5;
                e4a e4aVar = (e4a) obj6;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dw6 dw6Var = ((cg0) e4aVar.getValue()).a;
                    boolean zI = uu5Var.i(mg0Var);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new un(1, mg0Var, mg0.class, "selectTab", "selectTab(Lcom/cinopsys/movieshows/ui/screens/detail/image/ImageType;)V", 0, (byte) 1);
                        uu5Var.t0(objT);
                    }
                    mbc.d(ws4Var, dw6Var, (gt5) ((fu5) objT), new j5(b5), ttf.f(pr9Var, 1.0f), ((c4b) m2bVar.u).h(), ((b4b) m2bVar.v).h(), 0.0f, 0.0f, uu5Var, 24576, 800);
                    String strD0 = ual.d0(R.string.artwork_picker_hint, uu5Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, leg.G0(pr9Var, 16.0f, 8.0f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131064);
                    if (((cg0) e4aVar.getValue()).e) {
                        uu5Var.i0(1187027684);
                        r4c.d(ttf.f(pr9Var, 1.0f), 0L, 0L, 0, 0.0f, uu5Var, 6, 30);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1187107447);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 4:
                ((Integer) obj2).getClass();
                o7g.e((ome) obj4, (tme) obj3, (kf0) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 5:
                wv0 wv0Var = (wv0) obj4;
                et5 et5Var = (et5) obj6;
                et5 et5Var2 = (et5) obj3;
                e4a e4aVar2 = (e4a) obj5;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var2, 6);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    u6e.a(wv0Var, ual.d0(R.string.library_hold_upload, uu5Var2), et5Var, uu5Var2, 0);
                    u6e.p(ual.d0(R.string.library_hold_keep, uu5Var2), et5Var2, ttf.f(pr9Var, 1.0f), null, 0L, uu5Var2, 384, 24);
                    String strD1 = ual.d0(R.string.library_hold_remove, uu5Var2);
                    Object objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new rd(e4aVar2, (byte) 11);
                        uu5Var2.t0(objT2);
                    }
                    u6e.p(strD1, (et5) objT2, ttf.f(pr9Var, 1.0f), null, ((pl8) uu5Var2.k(sl8.a)).a.w, uu5Var2, 432, 8);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 6:
                ((Integer) obj2).getClass();
                d81.a((z71) obj4, (sbk) obj3, (s1b) obj5, (sr9) obj6, (uu5) obj, nal.K(1));
                return woiVar;
            case 7:
                sr9 sr9Var = (sr9) obj4;
                e4a e4aVar3 = (e4a) obj3;
                cz2 cz2Var = (cz2) obj5;
                re1 re1Var = (re1) obj6;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    Object objT3 = uu5Var3.T();
                    if (objT3 == jy1Var) {
                        objT3 = new d6(e4aVar3, (byte) 11);
                        uu5Var3.t0(objT3);
                    }
                    sr9 sr9VarS = ayc.S(sr9Var, (gt5) objT3);
                    wa9 wa9VarC = tn1.c(xe8.u, true);
                    int iHashCode2 = Long.hashCode(uu5Var3.U);
                    scb scbVarM2 = uu5Var3.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarS);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9VarC);
                    tl8.P(akd.x, uu5Var3, scbVarM2);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF1);
                    cz2Var.p(uu5Var3, 0);
                    Object objT4 = uu5Var3.T();
                    if (objT4 == jy1Var) {
                        objT4 = new rd(e4aVar3, (byte) 15);
                        uu5Var3.t0(objT4);
                    }
                    re1Var.b((et5) objT4, uu5Var3, 6);
                    uu5Var3.r(true);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 8:
                b1d b1dVar = (b1d) obj3;
                ghd ghdVar = (ghd) obj5;
                xo1 xo1Var = (xo1) obj6;
                ph4 ph4Var = (ph4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                ((il1) obj4).getClass();
                boolean zJ = b1dVar.j();
                float f = b1dVar.d;
                float f2 = b1dVar.c;
                float f3 = b1dVar.b;
                float f4 = b1dVar.a;
                if (!zJ) {
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    float fMin = Math.min((float) Math.ceil(fFloatValue), (float) Math.ceil(b1dVar.e() / 2.0f));
                    float f5 = fMin < 0.0f ? 0.0f : fMin;
                    float f6 = f5 / 2.0f;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4 + f6)) << 32) | (((long) Float.floatToRawIntBits(f3 + f6)) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((f2 - f4) - f5)) << 32) | (((long) Float.floatToRawIntBits((f - f3) - f5)) & 4294967295L);
                    b6 = f5 * 2.0f > b1dVar.e() ? (byte) 1 : (byte) 0;
                    long j = ghdVar.e;
                    gdg gdgVar = new gdg(f5, 0.0f, 0, 0, null, 30);
                    if (b6 != 0) {
                        ph4.g1(ph4Var, xo1Var, b1dVar.g(), b1dVar.f(), j, null, 240);
                    } else if (Float.intBitsToFloat((int) (j >> 32)) < f6) {
                        float f7 = f4 + f5;
                        float f8 = f3 + f5;
                        float f9 = f2 - f5;
                        float f10 = f - f5;
                        ai2 ai2VarE0 = ph4Var.E0();
                        long jO = ai2VarE0.O();
                        ai2VarE0.H().j();
                        try {
                            ((p26) ai2VarE0.t).h(f7, f8, f9, f10, 0);
                            ph4.g1(ph4Var, xo1Var, b1dVar.g(), b1dVar.f(), j, null, 240);
                        } finally {
                            lra.v(ai2VarE0, jO);
                        }
                    } else {
                        ph4.g1(ph4Var, xo1Var, jFloatToRawIntBits, jFloatToRawIntBits2, u6e.m0(f6, j), gdgVar, 208);
                    }
                }
                return woiVar;
            case 9:
                ((Integer) obj2).getClass();
                h8e.d((mx6) obj4, (tv1) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                h8e.e((mx6) obj4, (ew1) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 11:
                ((Integer) obj2).getClass();
                h8e.f((mx6) obj4, (bx1) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 12:
                ((Integer) obj2).getClass();
                cz1.c((et5) obj6, (gt5) obj5, (gt5) obj4, (v12) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                m7a m7aVar = (m7a) obj4;
                a6a a6aVar = (a6a) obj3;
                Resources resources = (Resources) obj5;
                sz7 sz7Var = (sz7) obj6;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    wzi wziVarA = zl9.a(uu5Var4);
                    d28 d28Var = (d28) d26.R(r1d.a(d28.class), wziVarA, null, new ge2((gc0) uu5Var4.k(zl9.a), sz7Var, (byte) 8), wziVarA instanceof q76 ? ((q76) wziVarA).c() : ug3.b, uu5Var4);
                    boolean zI2 = uu5Var4.i(m7aVar);
                    Object objT5 = uu5Var4.T();
                    if (zI2 || objT5 == jy1Var) {
                        objT5 = new zc2(m7aVar, (byte) 23);
                        uu5Var4.t0(objT5);
                    }
                    et5 et5Var3 = (et5) objT5;
                    boolean zI3 = uu5Var4.i(a6aVar) | uu5Var4.i(m7aVar);
                    Object objT6 = uu5Var4.T();
                    if (zI3 || objT6 == jy1Var) {
                        objT6 = new ad2((byte) 3, a6aVar, m7aVar);
                        uu5Var4.t0(objT6);
                    }
                    ut5 ut5Var = (ut5) objT6;
                    boolean zI4 = uu5Var4.i(a6aVar) | uu5Var4.i(m7aVar);
                    Object objT7 = uu5Var4.T();
                    if (zI4 || objT7 == jy1Var) {
                        objT7 = new ad2(b2, a6aVar, m7aVar);
                        uu5Var4.t0(objT7);
                    }
                    ut5 ut5Var2 = (ut5) objT7;
                    boolean zI5 = uu5Var4.i(m7aVar);
                    Object objT8 = uu5Var4.T();
                    if (zI5 || objT8 == jy1Var) {
                        objT8 = new gd2(m7aVar, (byte) 1);
                        uu5Var4.t0(objT8);
                    }
                    vt5 vt5Var = (vt5) objT8;
                    boolean zI6 = uu5Var4.i(m7aVar);
                    Object objT9 = uu5Var4.T();
                    byte b8 = 18;
                    if (zI6 || objT9 == jy1Var) {
                        objT9 = new xc2(m7aVar, b8);
                        uu5Var4.t0(objT9);
                    }
                    ut5 ut5Var3 = (ut5) objT9;
                    boolean zI7 = uu5Var4.i(m7aVar);
                    Object objT10 = uu5Var4.T();
                    byte b9 = 19;
                    if (zI7 || objT10 == jy1Var) {
                        objT10 = new dd2(m7aVar, b9);
                        uu5Var4.t0(objT10);
                    }
                    gt5 gt5Var = (gt5) objT10;
                    boolean zI8 = uu5Var4.i(m7aVar);
                    Object objT11 = uu5Var4.T();
                    if (zI8 || objT11 == jy1Var) {
                        objT11 = new xc2(m7aVar, b9);
                        uu5Var4.t0(objT11);
                    }
                    ut5 ut5Var4 = (ut5) objT11;
                    boolean zI9 = uu5Var4.i(m7aVar);
                    Object objT12 = uu5Var4.T();
                    if (zI9 || objT12 == jy1Var) {
                        objT12 = new gd2(m7aVar, (byte) 2);
                        uu5Var4.t0(objT12);
                    }
                    vt5 vt5Var2 = (vt5) objT12;
                    boolean zI10 = uu5Var4.i(m7aVar) | uu5Var4.i(resources);
                    Object objT13 = uu5Var4.T();
                    if (zI10 || objT13 == jy1Var) {
                        objT13 = new md2(m7aVar, resources, b6);
                        uu5Var4.t0(objT13);
                    }
                    xt5 xt5Var = (xt5) objT13;
                    boolean zI11 = uu5Var4.i(m7aVar) | uu5Var4.i(resources);
                    Object objT14 = uu5Var4.T();
                    if (zI11 || objT14 == jy1Var) {
                        objT14 = new nd2(m7aVar, resources, b6);
                        uu5Var4.t0(objT14);
                    }
                    wt5 wt5Var = (wt5) objT14;
                    boolean zI12 = uu5Var4.i(a6aVar) | uu5Var4.i(m7aVar);
                    Object objT15 = uu5Var4.T();
                    if (zI12 || objT15 == jy1Var) {
                        objT15 = new kd2((byte) 0, a6aVar, m7aVar);
                        uu5Var4.t0(objT15);
                    }
                    wt5 wt5Var2 = (wt5) objT15;
                    boolean zI13 = uu5Var4.i(m7aVar);
                    Object objT16 = uu5Var4.T();
                    if (zI13 || objT16 == jy1Var) {
                        objT16 = new dd2(m7aVar, b4);
                        uu5Var4.t0(objT16);
                    }
                    gt5 gt5Var2 = (gt5) objT16;
                    boolean zI14 = uu5Var4.i(m7aVar);
                    Object objT17 = uu5Var4.T();
                    if (zI14 || objT17 == jy1Var) {
                        objT17 = new dd2(m7aVar, (byte) 16);
                        uu5Var4.t0(objT17);
                    }
                    gt5 gt5Var3 = (gt5) objT17;
                    boolean zI15 = uu5Var4.i(m7aVar);
                    Object objT18 = uu5Var4.T();
                    if (zI15 || objT18 == jy1Var) {
                        objT18 = new dd2(m7aVar, b3);
                        uu5Var4.t0(objT18);
                    }
                    gt5 gt5Var4 = (gt5) objT18;
                    boolean zI16 = uu5Var4.i(m7aVar);
                    Object objT19 = uu5Var4.T();
                    if (zI16 || objT19 == jy1Var) {
                        objT19 = new dd2(m7aVar, b8);
                        uu5Var4.t0(objT19);
                    }
                    a18.m(d28Var, et5Var3, ut5Var, ut5Var2, vt5Var, ut5Var3, gt5Var, ut5Var4, vt5Var2, xt5Var, wt5Var, wt5Var2, gt5Var2, gt5Var3, gt5Var4, (gt5) objT19, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 14:
                ((Integer) obj2).getClass();
                bki.d((m7a) obj4, (a6a) obj3, (String) obj5, (et5) obj6, (uu5) obj, nal.K(27649));
                return woiVar;
            case 15:
                ekg ekgVar = (ekg) obj4;
                kie kieVar = (kie) obj3;
                qge qgeVar = (qge) obj5;
                m7a m7aVar2 = (m7a) obj6;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    String str = ekgVar.a;
                    Object obj7 = null;
                    if (str != null) {
                        try {
                            acdVar = gce.valueOf(str);
                        } catch (Throwable th) {
                            acdVar = new acd(th);
                        }
                        boolean z = acdVar instanceof acd;
                        Object obj8 = acdVar;
                        if (z) {
                            obj8 = null;
                        }
                        gceVar = (gce) obj8;
                    } else {
                        gceVar = null;
                    }
                    String str2 = ekgVar.b;
                    if (str2 != null) {
                        try {
                            acdVar2 = wv0.valueOf(str2);
                        } catch (Throwable th2) {
                            acdVar2 = new acd(th2);
                        }
                        obj7 = (wv0) (acdVar2 instanceof acd ? null : acdVar2);
                    }
                    wv0 wv0Var2 = obj7;
                    boolean z2 = ekgVar.c;
                    boolean zI17 = uu5Var5.i(m7aVar2);
                    Object objT20 = uu5Var5.T();
                    if (zI17 || objT20 == jy1Var) {
                        objT20 = new zc2(m7aVar2, (byte) 9);
                        uu5Var5.t0(objT20);
                    }
                    et5 et5Var4 = (et5) objT20;
                    boolean zI18 = uu5Var5.i(m7aVar2);
                    Object objT21 = uu5Var5.T();
                    if (zI18 || objT21 == jy1Var) {
                        objT21 = new zc2(m7aVar2, (byte) 10);
                        uu5Var5.t0(objT21);
                    }
                    et5 et5Var5 = (et5) objT21;
                    boolean zI19 = uu5Var5.i(m7aVar2);
                    Object objT22 = uu5Var5.T();
                    if (zI19 || objT22 == jy1Var) {
                        objT22 = new zc2(m7aVar2, (byte) 11);
                        uu5Var5.t0(objT22);
                    }
                    et5 et5Var6 = (et5) objT22;
                    boolean zI20 = uu5Var5.i(m7aVar2);
                    Object objT23 = uu5Var5.T();
                    if (zI20 || objT23 == jy1Var) {
                        objT23 = new dd2(m7aVar2, (byte) 3);
                        uu5Var5.t0(objT23);
                    }
                    qkg.j(kieVar, qgeVar, et5Var4, et5Var5, et5Var6, (gt5) objT23, gceVar, wv0Var2, z2, null, uu5Var5, 0);
                    break;
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 16:
                m7a m7aVar3 = (m7a) obj4;
                a6a a6aVar2 = (a6a) obj3;
                l0a l0aVar = (l0a) obj5;
                tx9 tx9Var = (tx9) obj6;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    boolean zI21 = uu5Var6.i(m7aVar3);
                    Object objT24 = uu5Var6.T();
                    if (zI21 || objT24 == jy1Var) {
                        objT24 = new zc2(m7aVar3, (byte) 4);
                        uu5Var6.t0(objT24);
                    }
                    et5 et5Var7 = (et5) objT24;
                    boolean zI22 = uu5Var6.i(a6aVar2) | uu5Var6.i(m7aVar3);
                    Object objT25 = uu5Var6.T();
                    if (zI22 || objT25 == jy1Var) {
                        objT25 = new cd2((byte) 0, a6aVar2, m7aVar3);
                        uu5Var6.t0(objT25);
                    }
                    gt5 gt5Var5 = (gt5) objT25;
                    boolean zI23 = uu5Var6.i(m7aVar3) | uu5Var6.i(l0aVar);
                    Object objT26 = uu5Var6.T();
                    if (zI23 || objT26 == jy1Var) {
                        objT26 = new zh1(m7aVar3, l0aVar, (byte) 7);
                        uu5Var6.t0(objT26);
                    }
                    gt5 gt5Var6 = (gt5) objT26;
                    boolean zI24 = uu5Var6.i(m7aVar3);
                    Object objT27 = uu5Var6.T();
                    if (zI24 || objT27 == jy1Var) {
                        objT27 = new dd2(m7aVar3, b6);
                        uu5Var6.t0(objT27);
                    }
                    gt5 gt5Var7 = (gt5) objT27;
                    boolean zI25 = uu5Var6.i(m7aVar3);
                    Object objT28 = uu5Var6.T();
                    if (zI25 || objT28 == jy1Var) {
                        objT28 = new dd2(m7aVar3, b7);
                        uu5Var6.t0(objT28);
                    }
                    gt5 gt5Var8 = (gt5) objT28;
                    boolean zI26 = uu5Var6.i(m7aVar3);
                    Object objT29 = uu5Var6.T();
                    if (zI26 || objT29 == jy1Var) {
                        objT29 = new xc2(m7aVar3, (byte) 13);
                        uu5Var6.t0(objT29);
                    }
                    ut5 ut5Var5 = (ut5) objT29;
                    boolean zI27 = uu5Var6.i(m7aVar3) | uu5Var6.i(tx9Var);
                    Object objT30 = uu5Var6.T();
                    if (zI27 || objT30 == jy1Var) {
                        objT30 = new ed2(m7aVar3, tx9Var, b6);
                        uu5Var6.t0(objT30);
                    }
                    xt5 xt5Var2 = (xt5) objT30;
                    boolean zI28 = uu5Var6.i(m7aVar3) | uu5Var6.i(tx9Var);
                    Object objT31 = uu5Var6.T();
                    if (zI28 || objT31 == jy1Var) {
                        objT31 = new bd2((Object) m7aVar3, (Object) tx9Var, (byte) 5);
                        uu5Var6.t0(objT31);
                    }
                    ut5 ut5Var6 = (ut5) objT31;
                    boolean zI29 = uu5Var6.i(m7aVar3);
                    Object objT32 = uu5Var6.T();
                    if (zI29 || objT32 == jy1Var) {
                        objT32 = new xc2(m7aVar3, (byte) 14);
                        uu5Var6.t0(objT32);
                    }
                    ut5 ut5Var7 = (ut5) objT32;
                    boolean zI30 = uu5Var6.i(m7aVar3);
                    Object objT33 = uu5Var6.T();
                    if (zI30 || objT33 == jy1Var) {
                        objT33 = new xc2(m7aVar3, b4);
                        uu5Var6.t0(objT33);
                    }
                    xg7.A(et5Var7, gt5Var5, gt5Var6, gt5Var7, gt5Var8, ut5Var5, xt5Var2, ut5Var6, ut5Var7, (ut5) objT33, l0aVar, uu5Var6, 0);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 17:
                sr9 sr9Var2 = (sr9) obj4;
                String str3 = (String) obj3;
                gfd gfdVar = (gfd) obj5;
                String str4 = (String) obj6;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    s6e.l(true, sr9Var2, str3, true, ul8.N(-2126168825, new bd2(gfdVar, str4, b3), uu5Var7), uu5Var7, 27654, 0);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 18:
                ((Integer) obj2).getClass();
                yy1.m((String) obj4, (et5) obj6, (gt5) obj5, (wd3) obj3, (uu5) obj, nal.K(49));
                return woiVar;
            case 19:
                ((Integer) obj2).getClass();
                yy1.b((rd3) obj4, (String) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(1));
                return woiVar;
            case 20:
                return a(obj, obj2);
            case 21:
                ((Integer) obj2).getClass();
                hz1.r((String) obj4, (String) obj3, (ev6) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 22:
                ((Integer) obj2).getClass();
                cs4.g((ArrayList) obj4, (h75) obj3, (String) obj5, (sr9) obj6, (uu5) obj, nal.K(1));
                return woiVar;
            case 23:
                ((Integer) obj2).getClass();
                cs4.e((w35) obj4, (et5) obj6, (et5) obj3, (sr9) obj5, (uu5) obj, nal.K(1));
                return woiVar;
            case 24:
                ((Integer) obj2).getClass();
                ick.a((e84) obj4, (mx6) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 25:
                ((Integer) obj2).getClass();
                ick.l((na4) obj4, (mx6) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 26:
                ((Integer) obj2).getClass();
                ick.t((mx6) obj4, (List) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 27:
                ((Integer) obj2).getClass();
                ick.o((zb4) obj4, (mx6) obj3, (gt5) obj5, (et5) obj6, (uu5) obj, nal.K(3073));
                return woiVar;
            case 28:
                ((Integer) obj2).getClass();
                lt4.c((et5) obj6, (gt5) obj5, (sr9) obj4, (ml5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                gq4.l((et5) obj6, (gt5) obj5, (gt5) obj4, (zm5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ aj(wv0 wv0Var, et5 et5Var, et5 et5Var2, e4a e4aVar) {
        this.q = (byte) 5;
        this.u = wv0Var;
        this.t = et5Var;
        this.v = et5Var2;
        this.w = e4aVar;
    }

    public /* synthetic */ aj(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = obj4;
    }

    public /* synthetic */ aj(w35 w35Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i) {
        this.q = (byte) 23;
        this.u = w35Var;
        this.t = et5Var;
        this.v = et5Var2;
        this.w = sr9Var;
    }

    public /* synthetic */ aj(et5 et5Var, gt5 gt5Var, Object obj, pzi pziVar, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.w = gt5Var;
        this.u = obj;
        this.v = pziVar;
    }

    public /* synthetic */ aj(ekg ekgVar, kie kieVar, qge qgeVar, m7a m7aVar, pe8 pe8Var) {
        this.q = (byte) 15;
        this.u = ekgVar;
        this.v = kieVar;
        this.w = qgeVar;
        this.t = m7aVar;
    }

    public /* synthetic */ aj(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = obj4;
    }

    public /* synthetic */ aj(String str, et5 et5Var, gt5 gt5Var, wd3 wd3Var, int i) {
        this.q = (byte) 18;
        this.u = str;
        this.t = et5Var;
        this.w = gt5Var;
        this.v = wd3Var;
    }
}
