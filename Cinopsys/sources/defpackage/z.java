package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ z(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ph4 ph4Var;
        List list;
        float f;
        String strL;
        String str;
        String strL2;
        String str2;
        byte b = 4;
        byte b2 = 22;
        float f2 = 6.0f;
        byte b3 = 3;
        float fFloatValue = 0.0f;
        long j = 4294967295L;
        char c = ' ';
        ja3 ja3Var = null;
        char c2 = 1;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        switch (this.q) {
            case 0:
                ((c3a) this.t).c((nqb) this.u);
                return woi.a;
            case 1:
                r78 r78Var = (r78) this.t;
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.u;
                if (((cs7) obj) == cs7.ON_RESUME) {
                    r78Var.e(accessibilityManager);
                }
                return woi.a;
            case 2:
                e4a e4aVar = (e4a) this.t;
                e17 e17Var = (e17) this.u;
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                rt6 rt6Var = (rt6) e4aVar.getValue();
                if (rt6Var != null) {
                    ph4.C(ph4Var2, rt6Var, 0L, null, 62);
                    if (e17Var != null) {
                        z6.e(ph4Var2, e17Var);
                    }
                }
                return woi.a;
            case 3:
                omb ombVar = (omb) this.t;
                kb9 kb9Var = (kb9) this.u;
                rma rmaVar = (rma) obj;
                float[] fArr = w71.a;
                if (w71.e(Float.intBitsToFloat((int) (rmaVar.a >> 32)), Float.intBitsToFloat((int) (rmaVar.a & 4294967295L)), (int) (((vjg) ombVar).Q >> 32))) {
                    kb9Var.e();
                }
                return woi.a;
            case 4:
                d5g d5gVar = (d5g) this.t;
                ew ewVar = (ew) this.u;
                ph4 ph4Var3 = (ph4) obj;
                ph4Var3.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var3.i() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(ph4Var3.y0(106.0f))) & 4294967295L);
                float fY0 = ph4Var3.y0(6.0f);
                ArrayList arrayList = ((ib) d5gVar.getValue()).i;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    int i2 = i + 1;
                    kb kbVar = (kb) obj2;
                    long j2 = kbVar.g;
                    float f3 = kbVar.c;
                    long jC = wl2.c(kbVar.d, j2 << c);
                    long j3 = j;
                    long jI = rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(ph4Var3.y0(kbVar.a + fFloatValue))) << c) | (((long) Float.floatToRawIntBits(ph4Var3.y0(kbVar.b + fFloatValue))) & j3));
                    if (kbVar.f) {
                        ph4 ph4Var4 = ph4Var3;
                        ph4.X0(ph4Var4, jC, ph4Var3.y0(3.0f) * f3, jI, 0.0f, null, 0, 120);
                        ph4Var = ph4Var4;
                    } else {
                        ph4Var = ph4Var3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> c));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & j3));
                        ((p26) ph4Var.E0().t).E(fIntBitsToFloat, fIntBitsToFloat2);
                        try {
                            float f4 = kbVar.e;
                            ai2 ai2VarE0 = ph4Var.E0();
                            long jO = ai2VarE0.O();
                            ai2VarE0.H().j();
                            try {
                                ((p26) ai2VarE0.t).z(f4, 0L);
                                float f5 = fY0 * f3;
                                ai2 ai2VarE1 = ph4Var.E0();
                                long jO2 = ai2VarE1.O();
                                ai2VarE1.H().j();
                                try {
                                    ((p26) ai2VarE1.t).A(f5, f5, 0L);
                                    ph4.d1(ph4Var, ewVar, jC, 0.0f, null, 60);
                                    ai2VarE1.H().q();
                                    ai2VarE1.j0(jO2);
                                    ai2VarE0.H().q();
                                    ai2VarE0.j0(jO);
                                    ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                                } catch (Throwable th) {
                                    ai2VarE1.H().q();
                                    ai2VarE1.j0(jO2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                ai2VarE0.H().q();
                                ai2VarE0.j0(jO);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                            throw th3;
                        }
                    }
                    i = i2;
                    fY0 = fY0;
                    ph4Var3 = ph4Var;
                    c = c;
                    arrayList = arrayList;
                    j = j3;
                    fFloatValue = 0.0f;
                }
                return woi.a;
            case 5:
                cqc cqcVar = (cqc) this.t;
                nb1 nb1Var = (nb1) this.u;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                v2 v2Var = cqcVar.b;
                mn7Var.u0(v2Var.b(), new g6(new k5((byte) 19), v2Var, c2 == true ? 1 : 0), new h6(v2Var, (byte) 1), new cz2(802480018, true, new tb(v2Var, nb1Var, objArr == true ? 1 : 0)));
                return woi.a;
            case 6:
                nb1 nb1Var2 = (nb1) this.t;
                e4a e4aVar2 = (e4a) this.u;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7.s0(nk7Var, "header", new k5(b2), new cz2(-101039948, true, new wb(e4aVar2, objArr2 == true ? 1 : 0)), 4);
                ac.e(nk7Var, "earned", R.string.achievements_group_earned, ((cre) e4aVar2.getValue()).c, nb1Var2);
                ac.e(nk7Var, "not_yet", R.string.achievements_group_not_yet, ((cre) e4aVar2.getValue()).d, nb1Var2);
                return woi.a;
            case 7:
                e4a e4aVar3 = (e4a) this.t;
                li liVar = (li) this.u;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                mx6 mx6Var = ((ei) e4aVar3.getValue()).c;
                mn7Var2.u0(((k0) mx6Var).b(), new g6(new mh((byte) 2), mx6Var, b3), new h6(mx6Var, (byte) 2), new cz2(802480018, true, new di(mx6Var, liVar, e4aVar3, objArr3 == true ? 1 : 0)));
                return woi.a;
            case 8:
                yc5 yc5Var = (yc5) this.t;
                e4a e4aVar4 = (e4a) this.u;
                List list2 = (List) obj;
                list2.getClass();
                if (yc5Var.e) {
                    List listE1 = ql2.e1(list2, (List) e4aVar4.getValue());
                    if (!listE1.isEmpty()) {
                        list2 = listE1;
                    }
                }
                e4aVar4.setValue(list2);
                return woi.a;
            case 9:
                fn fnVar = (fn) this.t;
                List list3 = (List) this.u;
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                synchronized (fnVar) {
                    list = (List) fnVar.b.remove(list3);
                }
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((gt5) ((k3b) it.next()).t).j(ujcVar);
                    }
                }
                return woi.a;
            case 10:
                vn.t((vn) this.t, (wag) this.u, (ujc) obj);
                return woi.a;
            case 11:
                dr drVar = (dr) this.t;
                ir irVar = (ir) this.u;
                long j4 = rma.j(drVar.P1() ? -1.0f : 1.0f, ((wf4) obj).a);
                irVar.a(drVar.d0.e(Float.intBitsToFloat((int) (drVar.I == dsa.q ? j4 & 4294967295L : j4 >> 32))), 0.0f);
                return woi.a;
            case 12:
                Resources resources = (Resources) this.t;
                d8e d8eVar = (d8e) obj;
                ti tiVar = (ti) ((p47) this.u).b(d8eVar.f);
                return Boolean.valueOf(bf3.M(d8eVar, resources, tiVar != null && tiVar.c));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new k27((ekb) this.t, new qi((lw) this.u, b3));
            case 14:
                nnb nnbVar = (nnb) this.t;
                nnbVar.setPositionProvider((qnb) this.u);
                nnbVar.r();
                return new sw((byte) 0);
            case 15:
                ((ci7) this.t).h0(((sr9) obj).K((sr9) this.u));
                return woi.a;
            case 16:
                c30 c30Var = (c30) this.t;
                zz zzVar = (zz) this.u;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fSin = (((float) Math.sin(((Number) c30Var.t.getValue()).floatValue() * 2.0f * 2.0f * 3.1415927f)) * 0.08f) + 1.0f;
                xcdVar.o(fSin);
                xcdVar.p(fSin);
                xcdVar.c(zsk.t(((Number) zzVar.getValue()).floatValue(), 0.0f, 1.0f) * 0.16f);
                return woi.a;
            case 17:
                l76 l76Var = (l76) this.t;
                eb0 eb0Var = (eb0) this.u;
                ha0 ha0Var = (ha0) obj;
                ha0Var.getClass();
                l76Var.a(16);
                bb0 bb0Var = (bb0) eb0Var.e.q.getValue();
                if (bb0Var != null && !ha0Var.equals(bb0Var.a)) {
                    List list4 = ia0.a;
                    boolean z = bb0Var.b;
                    if (ha0Var.b || z) {
                        i53.A(eb0Var.c, null, null, new p6(b, ja3Var, eb0Var, ha0Var), 3);
                    }
                }
                return woi.a;
            case 18:
                bu0 bu0Var = (bu0) this.t;
                d5g d5gVar2 = (d5g) this.u;
                ph4 ph4Var5 = (ph4) obj;
                ph4Var5.getClass();
                if (bu0Var.g && d5gVar2 != null) {
                    fFloatValue = ((Number) d5gVar2.getValue()).floatValue();
                }
                d77.c(ph4Var5, bu0Var, fFloatValue);
                return woi.a;
            case 19:
                e4a e4aVar5 = (e4a) this.t;
                b4b b4bVar = (b4b) this.u;
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.w(Float.intBitsToFloat((int) (((rma) e4aVar5.getValue()).a >> 32)));
                xcdVar2.D(Float.intBitsToFloat((int) (((rma) e4aVar5.getValue()).a & 4294967295L)));
                xcdVar2.o(b4bVar.h());
                xcdVar2.p(b4bVar.h());
                return woi.a;
            case 20:
                tme tmeVar = (tme) this.t;
                et5 et5Var = (et5) this.u;
                String str3 = (String) obj;
                str3.getClass();
                tmeVar.getClass();
                tmeVar.l(null, new bj9(str3, b2));
                et5Var.b();
                return woi.a;
            case 21:
                t81.b.remove((r81) this.t, (zy3) this.u);
                return woi.a;
            case 22:
                lib libVar = (lib) this.t;
                lib libVar2 = (lib) this.u;
                kib kibVar = (kib) obj;
                if (libVar.q > kibVar.N0(6.0f)) {
                    f2 = 14.0f;
                    f = 12.0f;
                } else {
                    f = 6.0f;
                }
                kib.m(kibVar, libVar2, 0, 0);
                kib.m(kibVar, libVar, Math.min(libVar2.q - kibVar.N0(f), ((int) kibVar.a(wpa.c, Float.POSITIVE_INFINITY)) - libVar.q), Math.max(kibVar.N0(f2) + (-libVar.t), (int) kibVar.a(wpa.b, Float.NEGATIVE_INFINITY)));
                return woi.a;
            case 23:
                nb1 nb1Var3 = (nb1) this.t;
                kb9 kb9Var2 = (kb9) this.u;
                ((kd4) obj).getClass();
                nb1Var3.k = kb9Var2;
                return new db1(nb1Var3, kb9Var2, objArr4 == true ? 1 : 0);
            case 24:
                c4h c4hVar = (c4h) this.t;
                gt5 gt5Var = (gt5) this.u;
                c4h c4hVar2 = (c4h) obj;
                if (!e77.i(c4hVar, c4hVar2)) {
                    gt5Var.j(c4hVar2);
                }
                return woi.a;
            case 25:
                t9 t9Var = (t9) this.t;
                o46 o46Var = (o46) this.u;
                ((wag) obj).getClass();
                qe8 qe8Var = qe8.PURCHASE;
                zh zhVar = new zh(qe8Var, o46Var, (byte) 5);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) zhVar.b();
                            Log.d(strL, str);
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) zhVar.b();
                            Log.d(strL, str);
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) zhVar.b();
                            Log.d(strL, str);
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) zhVar.b();
                            Log.d(strL, str);
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                        }
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                        t9Var.j(Boolean.FALSE);
                        return woi.a;
                    default:
                        qp3.c();
                        return null;
                }
            case 26:
                ki1 ki1Var = (ki1) this.t;
                t9 t9Var2 = (t9) this.u;
                ujc ujcVar2 = (ujc) obj;
                ujcVar2.getClass();
                if (ujcVar2.q == wjc.StoreProblemError && e77.i(ujcVar2.t, "Timed out waiting for the billing service to connect.")) {
                    p26 p26VarK = ki1Var.k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVar2);
                    }
                } else {
                    t9Var2.j(Boolean.TRUE);
                }
                return woi.a;
            case 27:
                ki1 ki1Var2 = (ki1) this.t;
                gt5 gt5Var2 = (gt5) this.u;
                gt5 gt5Var3 = (gt5) obj;
                gt5Var3.getClass();
                ki1Var2.D(gt5Var2, gt5Var3);
                return woi.a;
            case 28:
                Activity activity = (Activity) this.t;
                fh1 fh1Var = (fh1) this.u;
                xg1 xg1Var = (xg1) obj;
                xg1Var.getClass();
                ih1 ih1VarD = xg1Var.d(activity, fh1Var);
                if (ih1VarD.a == 0) {
                    ih1VarD = null;
                }
                if (ih1VarD != null) {
                    qe8 qe8Var2 = qe8.GOOGLE_ERROR;
                    ei1 ei1Var = new ei1(qe8Var2, ih1VarD, objArr5 == true ? 1 : 0);
                    switch (ye8.a[qe8Var2.ordinal()]) {
                        case 1:
                            se8 se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                str2 = (String) ei1Var.b();
                                Log.d(strL2, str2);
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                            break;
                        case 3:
                            se8 se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                            }
                            break;
                        case 4:
                            se8 se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                            }
                            break;
                        case 5:
                            se8 se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                str2 = (String) ei1Var.b();
                                Log.d(strL2, str2);
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                            break;
                        case 7:
                            se8 se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                            }
                            break;
                        case 8:
                            se8 se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                str2 = (String) ei1Var.b();
                                Log.d(strL2, str2);
                            }
                            break;
                        case 9:
                            se8 se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                str2 = (String) ei1Var.b();
                                Log.d(strL2, str2);
                            }
                            break;
                        case 10:
                            se8 se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                            }
                            break;
                        case 11:
                            se8 se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                }
                return woi.a;
            default:
                ki1 ki1Var3 = (ki1) this.t;
                th1 th1Var = (th1) this.u;
                gt5 gt5Var4 = (gt5) obj;
                gt5Var4.getClass();
                ki1Var3.D(th1Var, gt5Var4);
                return woi.a;
        }
    }
}
