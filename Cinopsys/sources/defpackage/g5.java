package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g5 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ g5(et5 et5Var, et5 et5Var2, x01 x01Var, int i) {
        this.q = (byte) 14;
        this.t = et5Var;
        this.u = et5Var2;
        this.v = x01Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        qh4 gdgVar;
        long j;
        long j2;
        byte b = this.q;
        byte b2 = 4;
        jy1 jy1Var = a13.a;
        boolean z = true;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                rpe.r((ns7) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                dg.i((ag5) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                dg.d((np7) obj5, (et5) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 3:
                sr9 sr9Var = (sr9) obj5;
                e4a e4aVar = (e4a) obj4;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new d6(e4aVar, b2);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarS = ayc.S(sr9Var, (gt5) objT);
                    wa9 wa9VarC = tn1.c(xe8.u, true);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarS);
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
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    fk2.t(0, cz2Var, uu5Var, true);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                wpa.a((gt5) obj4, (sr9) obj5, (mh) obj3, (uu5) obj, nal.K(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                k2g.b((bb0) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 6:
                id0 id0Var = (id0) obj5;
                hd0 hd0Var = (hd0) obj4;
                String str = (String) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    ed0 ed0Var = hd0Var.a;
                    if (ed0Var != ed0.t && ed0Var != ed0.v) {
                        z = false;
                    }
                    hoe.r(id0Var, z, str, uu5Var2, 0);
                }
                break;
            case 7:
                dw6 dw6Var = (dw6) obj5;
                mg0 mg0Var = (mg0) obj4;
                e4a e4aVar2 = (e4a) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    Object objT2 = uu5Var3.T();
                    if (objT2 == jy1Var) {
                        objT2 = new rd(e4aVar2, (byte) 4);
                        uu5Var3.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    boolean zI = uu5Var3.i(mg0Var) | uu5Var3.e(dw6Var.ordinal());
                    Object objT3 = uu5Var3.T();
                    if (zI || objT3 == jy1Var) {
                        objT3 = new f5((Object) mg0Var, (Object) dw6Var, (Object) e4aVar2, (byte) 11);
                        uu5Var3.t0(objT3);
                    }
                    hz1.n(dw6Var, et5Var, (gt5) objT3, uu5Var3, 48);
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                k2g.f((mg0) obj5, (et5) obj3, (vt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                k2g.h((rl0) obj5, (et5) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                hoe.g((qub) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(49));
                break;
            case 11:
                ((Integer) obj2).getClass();
                o7g.g((Uri) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                o7g.k((Bitmap) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                u6e.a((wv0) obj5, (String) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                hoe.h((et5) obj3, (et5) obj5, (x01) obj4, (uu5) obj, nal.K(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                o7g.B((String) obj5, (String) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                hb1.f((z71) obj5, (sbk) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 17:
                gfd gfdVar = (gfd) obj5;
                sr9 sr9Var2 = (sr9) obj4;
                vt5 vt5Var = (vt5) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    hfd.a(gfdVar, ul8.N(-1594352936, new nb(sr9Var2, vt5Var, (byte) 9), uu5Var4), uu5Var4, 384);
                }
                break;
            case 18:
                ((Integer) obj2).getClass();
                k2g.q((lke) obj5, (fz1) obj4, (d17) obj3, (uu5) obj, nal.K(1));
                break;
            case 19:
                b1d b1dVar = (b1d) obj4;
                xo1 xo1Var = (xo1) obj3;
                ph4 ph4Var = (ph4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                ((il1) obj5).getClass();
                boolean zJ = b1dVar.j();
                float f = b1dVar.b;
                float f2 = b1dVar.a;
                if (!zJ) {
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    float fMin = Math.min((float) Math.ceil(fFloatValue), (float) Math.ceil(b1dVar.e() / 2.0f));
                    float f3 = fMin < 0.0f ? 0.0f : fMin;
                    float f4 = f3 / 2.0f;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4 + f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2 + f4)) << 32);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((b1dVar.d - f) - f3)) & 4294967295L) | (((long) Float.floatToRawIntBits((b1dVar.c - f2) - f3)) << 32);
                    if (2.0f * f3 > b1dVar.e()) {
                        long jG = b1dVar.g();
                        long jF = b1dVar.f();
                        gdgVar = zb5.a;
                        j2 = jG;
                        j = jF;
                    } else {
                        gdgVar = new gdg(f3, 0.0f, 0, 0, null, 30);
                        j = jFloatToRawIntBits2;
                        j2 = jFloatToRawIntBits;
                    }
                    ph4.U0(ph4Var, xo1Var, j2, j, 0.0f, gdgVar, 0, 104);
                }
                break;
            case 20:
                ((Integer) obj2).getClass();
                cz1.D((ah3) obj5, (et5) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                cz1.E((ah3) obj5, (t5h) obj4, (sr9) obj3, (uu5) obj, nal.K(385));
                break;
            case 22:
                et5 et5Var2 = (et5) obj3;
                et5 et5Var3 = (et5) obj5;
                e4a e4aVar3 = (e4a) obj4;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    u6e.o(ual.d0(R.string.backup_prompt_not_now, uu5Var5), et5Var2, ual.d0(R.string.backup_prompt_choose_folder, uu5Var5), et5Var3, ((Boolean) e4aVar3.getValue()).booleanValue(), null, 0, uu5Var5, 0, 96);
                }
                break;
            case 23:
                m7a m7aVar = (m7a) obj5;
                a6a a6aVar = (a6a) obj4;
                qvb qvbVar = (qvb) obj3;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    String str2 = qvbVar.a;
                    boolean zI2 = uu5Var6.i(m7aVar);
                    Object objT4 = uu5Var6.T();
                    if (zI2 || objT4 == jy1Var) {
                        objT4 = new od2(m7aVar, (byte) 8);
                        uu5Var6.t0(objT4);
                    }
                    bki.d(m7aVar, a6aVar, str2, (et5) objT4, uu5Var6, 27648);
                }
                break;
            case 24:
                m7a m7aVar2 = (m7a) obj5;
                qge qgeVar = (qge) obj4;
                kie kieVar = (kie) obj3;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var7.b0();
                } else {
                    boolean zI3 = uu5Var7.i(m7aVar2);
                    Object objT5 = uu5Var7.T();
                    if (zI3 || objT5 == jy1Var) {
                        objT5 = new od2(m7aVar2, (byte) 24);
                        uu5Var7.t0(objT5);
                    }
                    et5 et5Var4 = (et5) objT5;
                    boolean zI4 = uu5Var7.i(m7aVar2);
                    Object objT6 = uu5Var7.T();
                    if (zI4 || objT6 == jy1Var) {
                        objT6 = new rd2(m7aVar2, b2);
                        uu5Var7.t0(objT6);
                    }
                    a7e.d0(et5Var4, qgeVar, (ut5) objT6, kieVar, null, uu5Var7, 0);
                }
                break;
            case 25:
                g98 g98Var = (g98) obj5;
                kie kieVar2 = (kie) obj4;
                m7a m7aVar3 = (m7a) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var8.b0();
                } else {
                    boolean z2 = g98Var.a;
                    boolean zI5 = uu5Var8.i(m7aVar3);
                    Object objT7 = uu5Var8.T();
                    if (zI5 || objT7 == jy1Var) {
                        objT7 = new od2(m7aVar3, (byte) 19);
                        uu5Var8.t0(objT7);
                    }
                    dbg.d(kieVar2, (et5) objT7, z2, null, uu5Var8, 0);
                }
                break;
            case 26:
                ((Integer) obj2).getClass();
                hz1.g((sm1) obj5, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                cf2.a((a6a) obj5, (ooe) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                ((x03) obj5).a((gt) obj4, (cz2) obj3, (uu5) obj, nal.K(521));
                break;
            default:
                ((Integer) obj2).getClass();
                yy1.l((sr9) obj5, (z2h) obj4, (cz2) obj3, (uu5) obj, nal.K(449));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ g5(et5 et5Var, et5 et5Var2, e4a e4aVar) {
        this.q = (byte) 22;
        this.t = et5Var;
        this.u = et5Var2;
        this.v = e4aVar;
    }

    public /* synthetic */ g5(gt5 gt5Var, sr9 sr9Var, mh mhVar, int i) {
        this.q = (byte) 4;
        this.v = gt5Var;
        this.u = sr9Var;
        this.t = mhVar;
    }

    public /* synthetic */ g5(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }

    public /* synthetic */ g5(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }

    public /* synthetic */ g5(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
        this.v = obj3;
    }
}
