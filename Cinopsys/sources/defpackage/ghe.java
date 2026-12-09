package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ghe implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ghe(z4h z4hVar, a40 a40Var, lsi lsiVar) {
        this.q = (byte) 29;
        this.t = a40Var;
        this.u = lsiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    @Override // defpackage.et5
    public final Object b() {
        float fT;
        long j;
        v4h v4hVarE;
        eq7 eq7Var;
        b40 b40Var;
        x23 x23Var;
        byte b = this.q;
        byte b2 = 3;
        byte b3 = 2;
        ?? r6 = 0;
        woi woiVar = woi.a;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                ((gt5) obj2).j((q6h) obj);
                return woiVar;
            case 1:
                ((gt5) obj2).j((boe) obj);
                return woiVar;
            case 2:
                tme tmeVar = (tme) obj2;
                bz1 bz1Var = (bz1) obj;
                tmeVar.getClass();
                tmeVar.l(new mje(null, bz1Var.name(), null, null, null, null, null, null, 253), new njc(bz1Var, (byte) 19));
                return woiVar;
            case 3:
                ((gt5) obj2).j(((h4) obj).a);
                return woiVar;
            case 4:
                tme tmeVar2 = (tme) obj2;
                nz1 nz1Var = (nz1) obj;
                tmeVar2.getClass();
                tmeVar2.l(new mje(null, null, nz1Var.name(), null, null, null, null, null, 251), new njc(nz1Var, (byte) 18));
                return woiVar;
            case 5:
                tme tmeVar3 = (tme) obj2;
                wv0 wv0Var = (wv0) obj;
                tmeVar3.getClass();
                wv0Var.getClass();
                tmeVar3.l(null, new njc(wv0Var, (byte) 20));
                return woiVar;
            case 6:
                moe moeVar = (moe) obj2;
                moeVar.k();
                moeVar.n();
                ((fn1) obj).d();
                ipe ipeVarC = moeVar.c();
                if (ipeVarC != null) {
                    ipeVarC.c();
                }
                return woiVar;
            case 7:
                fj3 fj3Var = (fj3) obj2;
                cte cteVar = (cte) obj;
                String str = cteVar.a;
                String str2 = cteVar.b;
                Integer num = cteVar.c;
                String str3 = cteVar.e;
                String str4 = cteVar.d;
                Double d = cteVar.h;
                ea8 ea8Var = cteVar.k;
                String string = ea8Var != null ? ea8Var.toString() : null;
                String strP = h7e.P(cteVar);
                Integer numW = h7e.W(cteVar);
                String strS = h7e.S(cteVar);
                Integer numX = h7e.X(cteVar);
                str.getClass();
                str2.getClass();
                fj3Var.o(new nj3(r48.t, str, str2, num != null ? String.valueOf(num.intValue()) : 0, str3, str4, d, string, strP, numW, strS, numX, null, null, null, null, null, null, 258048));
                return woiVar;
            case 8:
                cte cteVar2 = (cte) obj;
                ((ut5) obj2).p(cteVar2.a, cteVar2.b);
                return woiVar;
            case 9:
                ((e4a) obj).setValue((oba) obj2);
                return woiVar;
            case 10:
                String str5 = (String) obj;
                try {
                    return new bcd(p7b.d0((byte[]) obj2).a);
                } catch (rpc e) {
                    Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' failed verification.", Arrays.copyOf(new Object[]{str5}, 1)), e);
                    return new zbd(l2f.INVALID_RESPONSE_PAYLOAD);
                }
            case 11:
                ((j1d) obj2).q = true;
                ((rof) obj).l(new ctg(cng.v, (nlg) null, (String) null, 0, 0, (String) null, 126));
                return woiVar;
            case 12:
                wxf wxfVar = (wxf) obj2;
                g35 g35Var = (g35) obj;
                if (!e77.i(wxfVar, g35Var.a)) {
                    vl2.z0(new tof(wxfVar, b2), g35Var.b);
                    f0d f0dVar = g35Var.c;
                    if (f0dVar != null) {
                        f0dVar.b();
                    }
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((gt5) obj2).j((gf5) obj);
                return Boolean.TRUE;
            case 14:
                ((gt5) obj2).j((y9h) obj);
                return woiVar;
            case 15:
                yv1 yv1Var = (yv1) obj;
                ((gt5) obj2).j(new w9h(yv1Var.a, yv1Var.b));
                return woiVar;
            case 16:
                ((gt5) obj2).j(new c34(((kv2) obj).a));
                return woiVar;
            case 17:
                ((l8g) obj2).b.j(Integer.valueOf(((lgb) obj).a));
                return woiVar;
            case 18:
                ((gt5) obj2).j((e9g) obj);
                return woiVar;
            case 19:
                ((gt5) obj2).j((v9g) obj);
                return woiVar;
            case 20:
                return ((gt5) obj2).j((WorkDatabase) obj);
            case 21:
                ea8 ea8Var2 = (ea8) obj2;
                e4a e4aVar = (e4a) obj;
                e4aVar.setValue(e77.i((ea8) e4aVar.getValue(), ea8Var2) ? null : ea8Var2);
                return woiVar;
            case 22:
                ((ohg) obj2).c.b(rp.a);
                ez1.P((Context) obj, "https://play.google.com/store/account/subscriptions");
                return woiVar;
            case 23:
                eu0 eu0Var = (eu0) obj2;
                kb9 kb9Var = (kb9) obj;
                if (eu0Var.a()) {
                    fT = kb9Var.d.h();
                } else {
                    float fH = kb9Var.d.h();
                    float fFloatValue = ((Number) eu0Var.b.d()).floatValue();
                    float fR = ul8.R(fH / 360.0f) * 360.0f;
                    fT = (zsk.t(fFloatValue, 0.0f, 1.0f) * (fH - fR)) + fR;
                }
                return Float.valueOf(fT);
            case 24:
                kie kieVar = (kie) obj2;
                tof tofVar = new tof(obj, (byte) 11);
                kieVar.getClass();
                i53.A(e9e.r(kieVar), null, null, new sbe(b3, (ja3) r6, kieVar, tofVar), 3);
                return woiVar;
            case 25:
                ((e4a) obj).setValue(null);
                ((qge) obj2).n.b();
                return woiVar;
            case 26:
                w0h w0hVar = (w0h) obj2;
                m1d m1dVar = (m1d) obj;
                w0hVar.L.f();
                if (w0hVar.F && ((lp7) ((c9k) bki.p(w0hVar, x13.q))).c()) {
                    b3 = 1;
                }
                int i = m1dVar.q;
                int i2 = b3 * i;
                m1dVar.q = i * (-1);
                return Integer.valueOf(i2);
            case 27:
                h1h h1hVar = (h1h) obj;
                if (!((s3h) obj2).h) {
                    rk5 rk5Var = h1hVar.Q;
                    if (rk5Var.F) {
                        rk5Var.M.A1(7);
                    }
                }
                return woiVar;
            case 28:
                z2h z2hVar = (z2h) obj2;
                long j2 = ((a57) ((e4a) obj).getValue()).a;
                rma rmaVarG = z2hVar.g();
                long jFloatToRawIntBits = 9205357640488583168L;
                if (rmaVarG != null) {
                    long j3 = rmaVarG.a;
                    b40 b40VarK = z2hVar.k();
                    if (b40VarK != null && b40VarK.t.length() != 0) {
                        y66 y66Var = (y66) z2hVar.q.getValue();
                        int i3 = y66Var == null ? -1 : b3h.a[y66Var.ordinal()];
                        if (i3 != -1) {
                            if (i3 == 1 || i3 == 2) {
                                long j4 = z2hVar.l().b;
                                int i4 = h5h.c;
                                j = j4 >> 32;
                            } else {
                                if (i3 != 3) {
                                    qp3.c();
                                    return null;
                                }
                                long j5 = z2hVar.l().b;
                                int i5 = h5h.c;
                                j = j5 & 4294967295L;
                            }
                            int i6 = (int) j;
                            eq7 eq7Var2 = z2hVar.d;
                            if (eq7Var2 != null && (v4hVarE = eq7Var2.e()) != null && (eq7Var = z2hVar.d) != null && (b40Var = eq7Var.a.a) != null) {
                                int iU = zsk.u(z2hVar.b.g(i6), 0, b40Var.t.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (v4hVarE.d(j3) >> 32));
                                u4h u4hVar = v4hVarE.a;
                                q1a q1aVar = u4hVar.b;
                                int iD = q1aVar.d(iU);
                                float fH2 = u4hVar.h(iD);
                                float fI = u4hVar.i(iD);
                                float fT2 = zsk.t(fIntBitsToFloat, Math.min(fH2, fI), Math.max(fH2, fI));
                                if (a57.b(j2, 0L) || Math.abs(fIntBitsToFloat - fT2) <= ((int) (j2 >> 32)) / 2) {
                                    float f = q1aVar.f(iD);
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fT2)) << 32) | (((long) Float.floatToRawIntBits(((q1aVar.b(iD) - f) / 2.0f) + f)) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return new rma(jFloatToRawIntBits);
            default:
                lsi lsiVar = (lsi) obj;
                pv7 pv7Var = (pv7) ((a40) obj2).a;
                if (pv7Var instanceof ov7) {
                    x23 x23Var2 = ((ov7) pv7Var).d;
                    if (x23Var2 != null) {
                        ((ixa) x23Var2.q).j((String) x23Var2.t);
                    } else {
                        try {
                            ((zy) lsiVar).a(((ov7) pv7Var).b);
                            break;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                } else if ((pv7Var instanceof nv7) && (x23Var = ((nv7) pv7Var).d) != null) {
                    ((ixa) x23Var.q).j((String) x23Var.t);
                }
                return woiVar;
        }
    }

    public /* synthetic */ ghe(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
