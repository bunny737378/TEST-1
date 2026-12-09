package defpackage;

import android.graphics.Bitmap;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ybg implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ ybg(float f, go goVar, aah aahVar, et5 et5Var) {
        this.q = (byte) 11;
        this.u = goVar;
        this.v = aahVar;
        this.t = et5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        d17 d17Var;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        jy1 jy1Var = a13.a;
        byte b2 = 1;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                et5 et5Var = (et5) obj5;
                dcg dcgVar = (dcg) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    a7e.e0(ual.d0(R.string.streaming_services_title, uu5Var), et5Var, uu5Var, 0);
                    sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 12.0f);
                    xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 48);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    String str = ((ccg) e4aVar.getValue()).c;
                    boolean zI = uu5Var.i(dcgVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new kne(1, dcgVar, dcg.class, "onSearchChange", "onSearchChange(Ljava/lang/String;)V", 0, (byte) 14);
                        uu5Var.t0(objT);
                    }
                    String strD0 = ual.d0(R.string.streaming_services_search_hint, uu5Var);
                    xj7 xj7Var = new xj7(1.0f, true);
                    gt5 gt5Var = (gt5) ((fu5) objT);
                    boolean zI2 = uu5Var.i(dcgVar);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new zbg(dcgVar, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    as4.d(str, gt5Var, strD0, xj7Var, (et5) objT2, uu5Var, 0);
                    String str2 = ((ccg) e4aVar.getValue()).a;
                    boolean z = !e77.i(((ccg) e4aVar.getValue()).a, ((ccg) e4aVar.getValue()).b);
                    boolean zI3 = uu5Var.i(dcgVar);
                    Object objT3 = uu5Var.T();
                    if (zI3 || objT3 == jy1Var) {
                        objT3 = new zbg(dcgVar, (byte) 2);
                        uu5Var.t0(objT3);
                    }
                    as4.e(str2, z, (et5) objT3, null, true, null, uu5Var, 24576, 40);
                    uu5Var.r(true);
                    if (!e77.i(((ccg) e4aVar.getValue()).a, ((ccg) e4aVar.getValue()).b)) {
                        uu5Var.i0(-1903987290);
                        String strE0 = ual.e0(R.string.streaming_services_region_note, new Object[]{dbb.U(((ccg) e4aVar.getValue()).b, ((ccg) e4aVar.getValue()).b)}, uu5Var);
                        zk4 zk4Var = sl8.a;
                        r4h.b(strE0, leg.H0(pr9Var, 16.0f, 0.0f, 2), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131064);
                        bvc.s(pr9Var, 8.0f, uu5Var, false);
                    } else {
                        uu5Var.i0(-1903450091);
                        uu5Var.r(false);
                    }
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                c6e.N((zr7) obj4, (et5) obj5, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 2:
                gfg gfgVar = (gfg) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    qg1 qg1Var = xe8.F;
                    boolean zI4 = uu5Var2.i(gfgVar) | uu5Var2.g(str3);
                    Object objT4 = uu5Var2.T();
                    if (zI4 || objT4 == jy1Var) {
                        objT4 = new hyd((Object) gfgVar, (Object) str3, (byte) 22);
                        uu5Var2.t0(objT4);
                    }
                    pr9 pr9Var2 = pr9.q;
                    sr9 sr9VarA = a8e.a(pr9Var2, (gt5) objT4);
                    xhd xhdVarA2 = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarA);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    String str5 = gfgVar.c;
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(str5, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.h, uu5Var2, 1572864, 0, 131006);
                    r4h.b(str4, leg.J0(pr9Var2, 2.0f, 0.0f, 0.0f, 2.0f, 6), ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.o, uu5Var2, 48, 0, 131064);
                    uu5Var2.r(true);
                }
                break;
            case 3:
                dr6 dr6Var = (dr6) obj5;
                qfe qfeVar = (qfe) obj4;
                gce gceVar = (gce) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    qkg.h(qkg.a, dr6Var, qfeVar, gceVar, uu5Var3, 0);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                qkg.f((kie) obj5, (wv0) obj4, (rkg) obj3, (uu5) obj, nal.K(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                jlg.c((hji) obj4, (et5) obj5, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                z6e.A((gt5) obj4, (et5) obj5, (j87) obj3, (uu5) obj, nal.K(1));
                break;
            case 7:
                t5h t5hVar = (t5h) obj5;
                sr9 sr9Var = (sr9) obj4;
                vt5 vt5Var = (vt5) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    ((ifd) uu5Var4.k(jfd.a)).b.n(t5hVar, ul8.N(545809484, new twg(sr9Var, vt5Var, b2), uu5Var4), uu5Var4, 48);
                }
                break;
            case 8:
                n1d n1dVar = (n1d) obj5;
                s3h s3hVar = (s3h) obj4;
                jmb jmbVar = (jmb) obj;
                long jI = rma.i(n1dVar.q, ((rma) obj2).a);
                n1dVar.q = jI;
                s3hVar.C(y66.q, rma.i(((n1d) obj3).q, jI));
                if (s3hVar.v(s3hVar.o())) {
                    jmbVar.a();
                    l76 l76Var = s3hVar.j;
                    if (l76Var != null) {
                        l76Var.a(9);
                    }
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                ((z4h) obj5).b((Object[]) obj4, (gt5) obj3, (uu5) obj, nal.K(513));
                break;
            case 10:
                String str6 = (String) obj5;
                rke rkeVar = (rke) obj4;
                d17 d17Var2 = (d17) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    xhd xhdVarA3 = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var5, 54);
                    int iHashCode3 = Long.hashCode(uu5Var5.U);
                    scb scbVarM3 = uu5Var5.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var5, pr9Var);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, xhdVarA3);
                    tl8.P(akd.x, uu5Var5, scbVarM3);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF2);
                    Float fQ0 = ddg.q0(str6);
                    if (fQ0 != null) {
                        uu5Var5.i0(705811875);
                        fke.j(fQ0.floatValue(), (32.0f * (rkeVar.l ? 1.45f : 1.0f)) + 0.0f, d17Var2, rkeVar.l, uu5Var5, 0);
                        d17Var = d17Var2;
                        uu5Var5.r(false);
                    } else {
                        d17Var = d17Var2;
                        uu5Var5.i0(705996790);
                        fke.l(32.0f, d17Var.a, uu5Var5, 6);
                        uu5Var5.r(false);
                    }
                    leg.H(ch2.q(str6, d17Var, 42), null, ch2.r(d17Var), null, 0, false, 0, 0, null, null, uu5Var5, 0, 0, 2042);
                    uu5Var5.r(true);
                }
                break;
            case 11:
                go goVar = (go) obj4;
                aah aahVar = (aah) obj3;
                et5 et5Var2 = (et5) obj5;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    xhd xhdVarA4 = uhd.a(jn4.a, xe8.D, uu5Var6, 0);
                    int iHashCode4 = Long.hashCode(uu5Var6.U);
                    scb scbVarM4 = uu5Var6.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var6, pr9Var);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, xhdVarA4);
                    tl8.P(akd.x, uu5Var6, scbVarM4);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF3);
                    sr9 sr9VarQ = ttf.q(pr9Var, 96.0f, 80.0f);
                    boolean zI5 = uu5Var6.i(goVar);
                    Object objT5 = uu5Var6.T();
                    if (zI5 || objT5 == jy1Var) {
                        objT5 = new gah(goVar, (byte) 0);
                        uu5Var6.t0(objT5);
                    }
                    oah.l(pyk.p(sr9VarQ, (gt5) objT5).K(goVar != null ? d77.d(pr9Var, goVar.x) : pr9Var), oah.q(goVar), goVar, 0, oah.x(aahVar, uu5Var6), et5Var2, uu5Var6, 196608);
                    oah.e(0, uu5Var6, ttf.q(pr9Var, 24.0f, 80.0f));
                    sr9 sr9VarQ2 = ttf.q(pr9Var, 96.0f, 80.0f);
                    boolean zI6 = uu5Var6.i(goVar);
                    Object objT6 = uu5Var6.T();
                    if (zI6 || objT6 == jy1Var) {
                        objT6 = new gah(goVar, (byte) 1);
                        uu5Var6.t0(objT6);
                    }
                    sr9 sr9VarP = pyk.p(sr9VarQ2, (gt5) objT6);
                    boolean zI7 = uu5Var6.i(goVar);
                    Object objT7 = uu5Var6.T();
                    if (zI7 || objT7 == jy1Var) {
                        objT7 = new gah(goVar, (byte) 2);
                        uu5Var6.t0(objT7);
                    }
                    oah.l(f81.g(sr9VarP, (gt5) objT7).K(d77.d(pr9Var, goVar.y)), goVar.q.v.h(), goVar, 1, oah.x(aahVar, uu5Var6), et5Var2, uu5Var6, 196608);
                    uu5Var6.r(true);
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                q6e.i((et5) obj5, (gt5) obj4, (adh) obj3, (uu5) obj, nal.K(1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                jpi.a((m9) obj5, (do7) obj4, (String) obj3, (uu5) obj, nal.K(385));
                break;
            case 14:
                hc3 hc3Var = (hc3) obj5;
                e4a e4aVar2 = (e4a) obj3;
                xqe xqeVar = (xqe) obj4;
                gt5 gt5Var2 = (gt5) obj;
                gri griVar = (gri) obj2;
                gt5Var2.getClass();
                griVar.getClass();
                if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar2.setValue(Boolean.TRUE);
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 19), 3).W(new b5h(gt5Var2, griVar, (byte) 8));
                }
                break;
            case 15:
                ((Integer) obj2).getClass();
                rqh.c((qti) obj4, (et5) obj5, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                rqh.g((lq2) obj4, (et5) obj5, (sr9) obj3, (uu5) obj, nal.K(385));
                break;
            case 17:
                ((Integer) obj2).getClass();
                zti.a((fui) obj4, (et5) obj5, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                c2i.f((nk8) obj5, (cpd) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case 19:
                lqh lqhVar = (lqh) obj5;
                hc3 hc3Var2 = (hc3) obj4;
                w2j w2jVar = (w2j) obj3;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var7.b0();
                } else {
                    jhd jhdVarB = khd.b(4.0f);
                    long jC = wl2.c(0.06f, ((pl8) uu5Var7.k(sl8.a)).a.q);
                    boolean zI8 = uu5Var7.i(lqhVar) | uu5Var7.i(hc3Var2);
                    Object objT8 = uu5Var7.T();
                    if (zI8 || objT8 == jy1Var) {
                        objT8 = new sf1(lqhVar, hc3Var2);
                        uu5Var7.t0(objT8);
                    }
                    gjg.a(ayc.q(pr9.q, false, null, null, (et5) objT8, 15), jhdVarB, jC, 0L, 0.0f, 0.0f, null, ul8.N(1688165966, new x2j(w2jVar, false ? (byte) 1 : (byte) 0), uu5Var7), uu5Var7, 12582912, 120);
                }
                break;
            case 20:
                ((Integer) obj2).getClass();
                c2i.j((lke) obj5, (fz1) obj4, (tke) obj3, (uu5) obj, nal.K(1));
                break;
            case 21:
                tke tkeVar = (tke) obj5;
                d17 d17Var3 = (d17) obj4;
                kn5 kn5Var = (kn5) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var8.b0();
                } else {
                    leg.I(tkeVar.c, null, g9h.m(new t5h(d17Var3.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), tkeVar.c, 144.0f, -0.03d), null, 0, false, 1, 0, null, uu5Var8, 1769472, 922);
                }
                break;
            case 22:
                ((Integer) obj2).getClass();
                c2i.d((tke) obj5, (fz1) obj4, (d17) obj3, (uu5) obj, nal.K(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                xuh.i((Bitmap) obj5, (String) obj4, (cz2) obj3, (uu5) obj, nal.K(385));
                break;
            default:
                ((Integer) obj2).getClass();
                bgk.b((lke) obj5, (fz1) obj4, (hke) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ybg(hc3 hc3Var, e4a e4aVar, xqe xqeVar) {
        this.q = (byte) 14;
        this.t = hc3Var;
        this.v = e4aVar;
        this.u = xqeVar;
    }

    public /* synthetic */ ybg(ued uedVar, t5h t5hVar, sr9 sr9Var, vt5 vt5Var) {
        this.q = (byte) 7;
        this.t = t5hVar;
        this.u = sr9Var;
        this.v = vt5Var;
    }

    public /* synthetic */ ybg(Object obj, et5 et5Var, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = et5Var;
        this.v = obj2;
    }

    public /* synthetic */ ybg(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    public /* synthetic */ ybg(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
