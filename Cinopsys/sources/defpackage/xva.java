package defpackage;

import android.util.Log;
import android.view.MotionEvent;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xva implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ xva(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strL;
        String str;
        byte b = 7;
        byte b2 = 8;
        byte b3 = 19;
        byte b4 = 2;
        switch (this.q) {
            case 0:
                return awa.l(true, (Double) this.t, (k3b) this.u, (ym9) obj);
            case 1:
                ((gt5) this.t).j(Integer.valueOf(((ai2) this.u).M().b));
                return woi.a;
            case 2:
                qhb qhbVar = (qhb) this.t;
                qhb qhbVar2 = (qhb) this.u;
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.s(l8eVar, qhbVar == qhbVar2);
                return woi.a;
            case 3:
                zn7 zn7Var = (zn7) this.t;
                qmb qmbVar = (qmb) this.u;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    zn7Var.c = ((Boolean) ((ez) qmbVar.b()).j(motionEvent)).booleanValue() ? pmb.t : pmb.u;
                } else {
                    ((ez) qmbVar.b()).j(motionEvent);
                }
                return woi.a;
            case 4:
                wl3 wl3Var = (wl3) this.t;
                ujc ujcVar = (ujc) this.u;
                ((ujc) obj).getClass();
                if (wl3Var != null) {
                    wl3Var.j(new ymg(ujcVar));
                }
                return woi.a;
            case 5:
                ut5 ut5Var = (ut5) this.t;
                wag wagVar = (wag) this.u;
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                if (ut5Var != null) {
                    ut5Var.p(wagVar, pl3Var);
                }
                return woi.a;
            case 6:
                xu0 xu0Var = (xu0) this.t;
                k03 k03Var = (k03) this.u;
                xu0Var.a(k03Var);
                return new db1(xu0Var, k03Var, (byte) 6);
            case 7:
                eu0 eu0Var = (eu0) this.t;
                e4a e4aVar = (e4a) this.u;
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                e4aVar.setValue(new rma(dh7Var.F(0L)));
                float fMin = Math.min((int) (dh7Var.a() >> 32), (int) (dh7Var.a() & 4294967295L));
                eu0Var.f = fMin >= 1.0f ? fMin : 1.0f;
                eu0Var.d(true);
                return woi.a;
            case 8:
                yec yecVar = (yec) this.t;
                th9 th9Var = (th9) this.u;
                m9c m9cVar = (m9c) obj;
                m9cVar.getClass();
                yecVar.B(new xzb(m9cVar, th9Var));
                return woi.a;
            case 9:
                ns7 ns7Var = (ns7) this.t;
                yec yecVar2 = (yec) this.u;
                ((kd4) obj).getClass();
                h5 h5Var = new h5(yecVar2, b4);
                ns7Var.h().a(h5Var);
                return new db1(ns7Var, h5Var, b);
            case 10:
                yec yecVar3 = (yec) this.t;
                Integer num = (Integer) this.u;
                String str2 = (String) obj;
                str2.getClass();
                yecVar3.B(new o1c(num.intValue(), str2));
                return woi.a;
            case 11:
                i1f i1fVar = (i1f) this.t;
                s4c s4cVar = (s4c) this.u;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.t0(mn7Var, null, new cz2(-918803139, true, new k08(i1fVar, s4cVar, b3)), 3);
                return woi.a;
            case 12:
                a1a a1aVar = (a1a) this.t;
                s4c s4cVar2 = (s4c) this.u;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                mn7.t0(mn7Var2, null, new cz2(-537822234, true, new k08((Object) a1aVar, (Object) s4cVar2, (byte) 18)), 3);
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                w04 w04Var = (w04) this.t;
                ut5 ut5Var2 = (ut5) this.u;
                dh7 dh7Var2 = (dh7) obj;
                dh7Var2.getClass();
                ut5Var2.p(new cf4(w04Var.k0(Float.intBitsToFloat((int) (i53.H(dh7Var2) >> 32)))), new cf4(w04Var.h0((int) (dh7Var2.a() >> 32))));
                return woi.a;
            case 14:
                vkc vkcVar = (vkc) this.t;
                vic vicVar = (vic) this.u;
                ujc ujcVar2 = (ujc) obj;
                ujcVar2.getClass();
                qe8 qe8Var = qe8.GOOGLE_ERROR;
                tn tnVar = new tn(qe8Var, ujcVar2, (byte) 3);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        vkcVar.h();
                        vkcVar.g();
                        vkcVar.d(vicVar, ujcVar2);
                        return woi.a;
                    default:
                        qp3.c();
                        return null;
                }
            case 15:
                vkc vkcVar2 = (vkc) this.t;
                j27 j27Var = (j27) this.u;
                String str3 = (String) obj;
                str3.getClass();
                vkcVar2.h0 = str3;
                ((ek1) j27Var.t).j(str3);
                return woi.a;
            case 16:
                vkc vkcVar3 = (vkc) this.t;
                j1d j1dVar = (j1d) this.u;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                vkcVar3.l0.set(false);
                vkcVar3.O.a(new qs(new w10(vkcVar3, j1dVar, zBooleanValue, b2), (byte) 7), lz3.NONE);
                return woi.a;
            case 17:
                wlc wlcVar = (wlc) this.t;
                Set set = (Set) this.u;
                xg1 xg1Var = (xg1) obj;
                xg1Var.getClass();
                String strH0 = dbb.h0(((xlc) wlcVar.i).d);
                if (strH0 == null) {
                    strH0 = "inapp";
                }
                try {
                    cc ccVar = new cc(wlcVar, (byte) 11);
                    synchronized (wlcVar) {
                        try {
                            try {
                                xg1Var.e(o7g.M(strH0, set), new tlc(new AtomicBoolean(false), wlcVar, set, strH0, new Date(), ccVar));
                            } catch (Throwable th) {
                                th = th;
                                wlcVar = wlcVar;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (rlc e) {
                    gt5 gt5Var = wlcVar.h;
                    wjc wjcVar = wjc.StoreProblemError;
                    StringBuilder sb = new StringBuilder();
                    sb.append(e.getMessage());
                    sb.append(": ");
                    Throwable cause = e.getCause();
                    sb.append(cause != null ? cause.getMessage() : null);
                    gt5Var.j(new ujc(wjcVar, sb.toString()));
                }
                return woi.a;
            case 18:
                wlc wlcVar2 = (wlc) this.t;
                Map map = (Map) this.u;
                Map map2 = (Map) obj;
                map2.getClass();
                wlcVar2.g.j(jk8.W(map, map2));
                return woi.a;
            case 19:
                qnc qncVar = (qnc) this.t;
                e4a e4aVar2 = (e4a) this.u;
                ((kd4) obj).getClass();
                return new db1(qncVar, e4aVar2, b2);
            case 20:
                d5g d5gVar = (d5g) this.t;
                zz zzVar = (zz) this.u;
                ph4 ph4Var = (ph4) obj;
                float fY0 = ph4Var.y0(2.0f);
                float f = fY0 / 2.0f;
                ph4.X0(ph4Var, ((wl2) d5gVar.getValue()).a, ph4Var.y0(10.0f) - f, 0L, 0.0f, new gdg(fY0, 0.0f, 0, 0, null, 30), 0, 108);
                if (cf4.b(((cf4) zzVar.getValue()).q, 0.0f) > 0) {
                    ph4.X0(ph4Var, ((wl2) d5gVar.getValue()).a, ph4Var.y0(((cf4) zzVar.getValue()).q) - f, 0L, 0.0f, zb5.a, 0, 108);
                }
                return woi.a;
            case 21:
                ((msc) this.t).l(new irc((src) this.u, ((Double) obj).doubleValue()));
                return woi.a;
            case 22:
                l76 l76Var = (l76) this.t;
                gt5 gt5Var2 = (gt5) this.u;
                iyc iycVar = (iyc) obj;
                iycVar.getClass();
                l76Var.a(16);
                gt5Var2.j(iycVar);
                return woi.a;
            case 23:
                p0d p0dVar = (p0d) this.t;
                Throwable th3 = (Throwable) this.u;
                Throwable th4 = (Throwable) obj;
                synchronized (p0dVar.d) {
                    if (th3 == null) {
                        th3 = null;
                    } else if (th4 != null) {
                        if (th4 instanceof CancellationException) {
                            th4 = null;
                        }
                        if (th4 != null) {
                            gq4.G(th3, th4);
                        }
                    }
                    p0dVar.f = th3;
                    n5g n5gVar = p0dVar.v;
                    j0d j0dVar = j0d.q;
                    n5gVar.getClass();
                    n5gVar.n(null, j0dVar);
                }
                return woi.a;
            case 24:
                String str4 = (String) this.t;
                e4a e4aVar3 = (e4a) this.u;
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.e(l8eVar2, str4, new wnc(e4aVar3, (byte) 19));
                return woi.a;
            case 25:
                zy5 zy5Var = (zy5) this.t;
                j56 j56Var = (j56) this.u;
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                w47 w47Var = zy5Var.b;
                w47 w47Var2 = zy5Var.a;
                int i = w47Var2.a;
                int i2 = -i;
                int i3 = w47Var2.b;
                int i4 = -i3;
                int i5 = w47Var.a + i2;
                int i6 = w47Var.b + i4;
                int i7 = w47Var.c + i2;
                int i8 = w47Var.d + i4;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i)) << 32) | (((long) Float.floatToRawIntBits(i3)) & 4294967295L);
                if (((((jFloatToRawIntBits & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(jFloatToRawIntBits, 0L)) {
                    float f2 = i5;
                    float f3 = i6;
                    float f4 = i7;
                    float f5 = i8;
                    ai2 ai2VarE0 = ph4Var2.E0();
                    long jO = ai2VarE0.O();
                    ai2VarE0.H().j();
                    try {
                        ((p26) ai2VarE0.t).h(f2, f3, f4, f5, 1);
                        qt.t(ph4Var2, j56Var);
                    } finally {
                        lra.v(ai2VarE0, jO);
                    }
                } else {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    ((p26) ph4Var2.E0().t).E(fIntBitsToFloat, fIntBitsToFloat2);
                    float f6 = i5;
                    float f7 = i6;
                    float f8 = i7;
                    float f9 = i8;
                    try {
                        ai2 ai2VarE1 = ph4Var2.E0();
                        long jO2 = ai2VarE1.O();
                        ai2VarE1.H().j();
                        try {
                            ((p26) ai2VarE1.t).h(f6, f7, f8, f9, 1);
                            qt.t(ph4Var2, j56Var);
                            ai2VarE1.H().q();
                            ai2VarE1.j0(jO2);
                            ((p26) ph4Var2.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                        } catch (Throwable th5) {
                            ai2VarE1.H().q();
                            ai2VarE1.j0(jO2);
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        ((p26) ph4Var2.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                        throw th6;
                    }
                }
                return woi.a;
            case 26:
                ((j4a) this.t).a.setValue(new f05((e9k) this.u, (e9k) obj));
                return woi.a;
            case 27:
                krd krdVar = (krd) this.t;
                nrd nrdVar = (nrd) this.u;
                wf4 wf4Var = (wf4) obj;
                float f10 = wf4Var.b ? -1.0f : 1.0f;
                long j = wf4Var.a;
                krdVar.a(1, rma.j(f10, nrdVar.d == dsa.t ? rma.a(0.0f, 1, j) : rma.a(0.0f, 2, j)));
                return woi.a;
            case 28:
                xtd xtdVar = (xtd) this.t;
                ut5 ut5Var3 = (ut5) this.u;
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                xtdVar.f(new bsd(null));
                ut5Var3.p(ka4Var.a, ka4Var.i);
                return woi.a;
            default:
                fj3 fj3Var = (fj3) this.t;
                e4a e4aVar4 = (e4a) this.u;
                zwh zwhVar = (zwh) obj;
                zwhVar.getClass();
                String strValueOf = String.valueOf(zwhVar.f.a);
                int i9 = zwhVar.a;
                int i10 = zwhVar.b;
                String str5 = zwhVar.d;
                String str6 = ((tyd) e4aVar4.getValue()).b;
                String str7 = ((tyd) e4aVar4.getValue()).j;
                Integer num2 = ((tyd) e4aVar4.getValue()).k0;
                String str8 = ((tyd) e4aVar4.getValue()).n;
                String str9 = zwhVar.g;
                Double d = zwhVar.i;
                Integer num3 = ((tyd) e4aVar4.getValue()).l;
                strValueOf.getClass();
                str6.getClass();
                String strC = str5;
                r48 r48Var = r48.v;
                if (strC == null) {
                    strC = bjb.C(i10, "Episode ");
                }
                fj3Var.o(new nj3(r48Var, strValueOf, strC, str7, str8, str9, d, null, null, num2, null, null, Integer.valueOf(i9), Integer.valueOf(i10), str6, num2, str7, num3, 3456));
                return woi.a;
        }
    }
}
