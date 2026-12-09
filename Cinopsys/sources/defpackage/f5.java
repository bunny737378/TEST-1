package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver;
import com.amazon.device.iap.model.UserData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f5 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ f5(g73 g73Var, fri friVar, u97 u97Var, krd krdVar) {
        this.q = (byte) 21;
        this.t = g73Var;
        this.u = u97Var;
        this.v = krdVar;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0452  */
    /* JADX WARN: Code duplicated, block: B:168:0x0456  */
    /* JADX WARN: Code duplicated, block: B:214:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:215:0x05ce  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object, java.util.List, mx6] */
    /* JADX WARN: Type inference failed for: r0v98, types: [java.lang.Object, java.util.List, mx6] */
    /* JADX WARN: Type inference failed for: r10v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r11v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws Throwable {
        wag wagVar;
        wag wagVar2;
        se8 se8Var;
        StringBuilder sb;
        String str;
        View viewPeekDecorView;
        p26 p26VarK;
        byte b = this.q;
        float f = 1.0f;
        float fFloatValue = 0.0f;
        byte b2 = 2;
        byte b3 = 3;
        ?? r10 = 0;
        windowToken = null;
        IBinder windowToken = null;
        Object obj2 = null;
        ?? r11 = 0;
        byte b4 = 1;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                ns7 ns7Var = (ns7) obj5;
                h5 h5Var = new h5((gt5) obj4, r11);
                ns7Var.h().a(h5Var);
                return new i5((et5) obj3, ns7Var, h5Var, r11);
            case 1:
                ((j1d) obj5).q = ((boolean[]) obj4)[0];
                ((txi) obj3).d();
                return woiVar;
            case 2:
                ri7 ri7Var = (ri7) obj;
                int i = ActionCallbackBroadcastReceiver.a;
                aj7 aj7VarQ = bj7.q();
                aj7VarQ.d();
                ((bj7) aj7VarQ.t).t((String) obj5);
                int i2 = ((hc0) obj4).a;
                aj7VarQ.d();
                ((bj7) aj7VarQ.t).s(i2);
                Map mapUnmodifiableMap = Collections.unmodifiableMap(((v2a) obj3).a);
                ArrayList arrayList = new ArrayList(mapUnmodifiableMap.size());
                for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                    arrayList.add(new k3b(((ne) entry.getKey()).a, entry.getValue()));
                }
                k3b[] k3bVarArr = (k3b[]) arrayList.toArray(new k3b[0]);
                Bundle bundleV = jn4.v(new k3b("ActionCallbackBroadcastReceiver:parameters", jn4.v((k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length))));
                Parcel parcelObtain = Parcel.obtain();
                bundleV.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                tt1 tt1VarE = yt1.e(bArrMarshall, 0, bArrMarshall.length);
                aj7VarQ.d();
                ((bj7) aj7VarQ.t).r(tt1VarE);
                bj7 bj7Var = (bj7) aj7VarQ.b();
                ri7Var.d();
                ((ej7) ri7Var.t).D(bj7Var);
                return woiVar;
            case 3:
                et5 et5Var = (et5) obj5;
                np7 np7Var = (np7) obj4;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue2 = ((Number) ((et5) obj3).b()).floatValue();
                if (0.001f <= fFloatValue2 && fFloatValue2 <= 0.999f) {
                    fFloatValue = ((Number) et5Var.b()).floatValue();
                }
                xcdVar.c(fFloatValue);
                long j = dg.j(nl4.e.b(fFloatValue2), dg.m(np7Var.b, xcdVar), dg.m(np7Var.c, xcdVar), dg.m(np7Var.d, xcdVar));
                xcdVar.w(Float.intBitsToFloat((int) (j >> 32)) - ((xcdVar.K.b() * 20.0f) / 2.0f));
                xcdVar.D(Float.intBitsToFloat((int) (j & 4294967295L)) - ((xcdVar.K.b() * 20.0f) / 2.0f));
                return woiVar;
            case 4:
                ?? r0 = (mx6) obj5;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(((k0) r0).b(), new g6(new mh(b4), r0, (byte) 4), new h6(r0, (byte) 3), new cz2(802480018, true, new di(r0, (li) obj4, (e4a) obj3, b4)));
                return woiVar;
            case 5:
                final vn vnVar = (vn) obj5;
                final gt5 gt5Var = (gt5) obj4;
                final gt5 gt5Var2 = (gt5) obj3;
                ujc ujcVar = (ujc) obj;
                if (ujcVar == null) {
                    vnVar.E.c(new gt5(vnVar, gt5Var2, gt5Var) { // from class: kn
                        public final /* synthetic */ gt5 q;
                        public final /* synthetic */ gt5 t;

                        {
                            this.q = gt5Var2;
                            this.t = gt5Var;
                        }

                        @Override // defpackage.gt5
                        public final Object j(Object obj6) {
                            vn.z(this.q, this.t, (UserData) obj6);
                            return woi.a;
                        }
                    }, new ln(gt5Var, (byte) 0));
                } else {
                    Log.e("[Purchases] - ERROR", String.format("Error connecting to billing client to get store country: %s", Arrays.copyOf(new Object[]{ujcVar}, 1)));
                    gt5Var.j(ujcVar);
                }
                return woiVar;
            case 6:
                ujc ujcVar2 = (ujc) obj;
                ujcVar2.getClass();
                ((vn) obj5).H(false, (Date) obj3, null);
                ((gt5) obj4).j(ujcVar2);
                return woiVar;
            case 7:
                gkc gkcVar = (gkc) obj5;
                String str2 = (String) obj4;
                xva xvaVar = (xva) obj3;
                List list = (List) obj;
                list.getClass();
                for (Object obj6 : list) {
                    if (e77.i(str2, ((wag) obj6).t.get(0))) {
                        r10 = obj6;
                        wagVar = (wag) r10;
                        if (wagVar != null) {
                            gkcVar.j(wagVar);
                        } else {
                            xvaVar.j(new ujc(wjc.PurchaseInvalidError, String.format("Couldn't find existing purchase for SKU: %s", Arrays.copyOf(new Object[]{str2}, 1))));
                        }
                        return woiVar;
                    }
                }
                wagVar = (wag) r10;
                if (wagVar != null) {
                    gkcVar.j(wagVar);
                } else {
                    xvaVar.j(new ujc(wjc.PurchaseInvalidError, String.format("Couldn't find existing purchase for SKU: %s", Arrays.copyOf(new Object[]{str2}, 1))));
                }
                return woiVar;
            case 8:
                hzi hziVar = (hzi) obj5;
                ci7 ci7Var = (ci7) obj4;
                hzi hziVar2 = (hzi) obj3;
                my1 my1VarH = ((ph4) obj).E0().H();
                if (hziVar.t.getVisibility() != 8) {
                    hziVar.Q = true;
                    gt gtVar = ci7Var.G;
                    gt gtVar2 = gtVar != null ? gtVar : null;
                    if (gtVar2 != null) {
                        Canvas canvasC = gs.c(my1VarH);
                        if (gtVar2.k0 != null) {
                            hziVar2.draw(canvasC);
                        }
                    }
                    hziVar.Q = false;
                }
                return woiVar;
            case 9:
                return new i5((kzf) obj5, obj4, (t00) obj3, b4);
            case 10:
                hc3 hc3Var = (hc3) obj5;
                e4a e4aVar = (e4a) obj4;
                xqe xqeVar = (xqe) obj3;
                et5 et5Var2 = (et5) obj;
                et5Var2.getClass();
                if (!((Boolean) e4aVar.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.TRUE);
                    i53.A(hc3Var, null, null, new sa0(xqeVar, r10, r11), 3).W(new qf(et5Var2, (byte) 7));
                }
                return woiVar;
            case 11:
                String str3 = (String) obj;
                str3.getClass();
                ((mg0) obj5).f((dw6) obj4, str3);
                ((e4a) obj3).setValue(null);
                return woiVar;
            case 12:
                uj0 uj0Var = (uj0) obj4;
                vj0 vj0Var = (vj0) obj3;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                float[] fArr = ok0.b;
                float f2 = fIntBitsToFloat / fArr[2];
                List list2 = (List) ((e4a) obj5).getValue();
                if (list2 != null) {
                    ok0.h(ph4Var, list2, uj0Var.c, f2, (-fArr[0]) * f2, (-fArr[1]) * f2, vj0Var);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                tme tmeVar = (tme) obj4;
                String str4 = (String) obj;
                str4.getClass();
                ((e4a) obj3).setValue(str4);
                if (((a21) obj5).a != null) {
                    tmeVar.e();
                }
                return woiVar;
            case 14:
                i53.A((hc3) obj5, null, null, new c0(obj, obj4, obj3, (ja3) null, (byte) 14), 3);
                return woiVar;
            case 15:
                sf1 sf1Var = new sf1((hc3) obj4, (lqh) obj3);
                hd7[] hd7VarArr = j8e.a;
                ((l8e) obj).b(u7e.c, new k4((String) obj5, sf1Var));
                return woiVar;
            case 16:
                zh1 zh1Var = (zh1) obj5;
                ki1 ki1Var = (ki1) obj4;
                String str5 = (String) obj3;
                if (((Boolean) obj).booleanValue()) {
                    zh1Var.j(ntb.SUBS);
                } else {
                    ki1Var.A("inapp", str5, zh1Var, new vh1(zh1Var, r11));
                }
                return woiVar;
            case 17:
                gt5 gt5Var3 = (gt5) obj4;
                String str6 = (String) obj5;
                gt5 gt5Var4 = (gt5) obj3;
                List list3 = (List) obj;
                list3.getClass();
                for (Object obj7 : list3) {
                    if (((wag) obj7).t.contains(str6)) {
                        obj2 = obj7;
                        wagVar2 = (wag) obj2;
                        if (wagVar2 != null) {
                            gt5Var3.j(wagVar2);
                        } else {
                            gt5Var4.j(new ujc(wjc.PurchaseInvalidError, String.format("Couldn't find existing purchase for SKU: %s", Arrays.copyOf(new Object[]{str6}, 1))));
                        }
                        return woiVar;
                    }
                }
                wagVar2 = (wag) obj2;
                if (wagVar2 != null) {
                    gt5Var3.j(wagVar2);
                } else {
                    gt5Var4.j(new ujc(wjc.PurchaseInvalidError, String.format("Couldn't find existing purchase for SKU: %s", Arrays.copyOf(new Object[]{str6}, 1))));
                }
                return woiVar;
            case 18:
                wx6 wx6Var = (wx6) obj4;
                qs7 qs7Var = (qs7) obj3;
                xg1 xg1Var = (xg1) obj;
                xg1Var.getClass();
                Activity activity = (Activity) ((WeakReference) obj5).get();
                if (activity != null) {
                    if (activity.isFinishing()) {
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            sb = new StringBuilder("[Purchases] - ");
                            str = "Activity is finishing, not showing Google Play in-app message.";
                            q8k.i(se8Var, sb, str);
                        }
                    } else if (activity.isDestroyed()) {
                        se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            sb = new StringBuilder("[Purchases] - ");
                            str = "Activity is destroyed, not showing Google Play in-app message.";
                            q8k.i(se8Var, sb, str);
                        }
                    } else {
                        Window window = activity.getWindow();
                        if (window != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            windowToken = viewPeekDecorView.getWindowToken();
                        }
                        if (windowToken == null) {
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                sb = new StringBuilder("[Purchases] - ");
                                str = "Activity is not attached to a window, not showing Google Play in-app message.";
                                q8k.i(se8Var, sb, str);
                            }
                        } else {
                            try {
                                xg1Var.g(activity, wx6Var, new cc(qs7Var, b3)).getClass();
                            } catch (RuntimeException e) {
                                Log.e("[Purchases] - ERROR", String.format("Error showing Google Play in-app message: %s", Arrays.copyOf(new Object[]{e}, 1)), e);
                            }
                        }
                    }
                    break;
                } else {
                    se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        sb = new StringBuilder("[Purchases] - ");
                        str = "Activity is null, not showing Google Play in-app message.";
                        q8k.i(se8Var, sb, str);
                    }
                }
                return woiVar;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj5;
                ki1 ki1Var2 = (ki1) obj3;
                wag wagVar3 = (wag) obj;
                wagVar3.getClass();
                arrayList2.add(wagVar3);
                if (arrayList2.size() == ((List) obj4).size() && (p26VarK = ki1Var2.k()) != null) {
                    p26VarK.u(arrayList2);
                }
                return woiVar;
            case 20:
                hod hodVar = (hod) obj5;
                float[] fArr2 = (float[]) obj4;
                float[] fArr3 = (float[]) obj3;
                god godVar = (god) obj;
                godVar.getClass();
                while (r11 < 2) {
                    int i3 = (r11 << 1) - 1;
                    hodVar.r();
                    hodVar.n(fArr2[r11], 50.0f - (i3 * 25.0f), 22.0f);
                    godVar.e(i3 > 0 ? 85.0f : 15.0f, 18.5f);
                    float f3 = i3 > 0 ? 93.0f : 7.0f;
                    float f4 = (fArr3[r11] * 0.1f) + 8.0f;
                    if (i3 > 0) {
                        f4 = 100.0f - f4;
                    }
                    godVar.h(f3, 30.0f, f4, 50.0f);
                    hodVar.m();
                    r11++;
                }
                return woiVar;
            case 21:
                g73 g73Var = (g73) obj5;
                u97 u97Var = (u97) obj4;
                krd krdVar = (krd) obj3;
                float fFloatValue3 = ((Float) obj).floatValue();
                f = g73Var.I ? 1.0f : -1.0f;
                nrd nrdVar = g73Var.H;
                long jF = nrdVar.f(nrdVar.i(f * fFloatValue3));
                nrd nrdVar2 = krdVar.a;
                float fH = nrdVar.h(nrdVar.f(nrdVar2.d(nrdVar2.k, jF, 1))) * f;
                if (Math.abs(fH) < Math.abs(fFloatValue3)) {
                    u97Var.l(v76.b(lra.o("Scroll animation cancelled because scroll was not consumed (|", fH, "| < |", fFloatValue3, "|)"), null));
                }
                return woiVar;
            case 22:
                eq7 eq7Var = (eq7) obj5;
                c4h c4hVar = (c4h) obj4;
                ana anaVar = (ana) obj3;
                ph4 ph4Var2 = (ph4) obj;
                v4h v4hVarE = eq7Var.e();
                if (v4hVarE != null) {
                    my1 my1VarH2 = ph4Var2.E0().H();
                    long j2 = ((h5h) eq7Var.A.getValue()).a;
                    long j3 = ((h5h) eq7Var.B.getValue()).a;
                    u4h u4hVar = v4hVarE.a;
                    xv xvVar = eq7Var.y;
                    long j4 = eq7Var.z;
                    if (!h5h.d(j2)) {
                        xvVar.f(j4);
                        int iG = anaVar.g(h5h.g(j2));
                        int iG2 = anaVar.g(h5h.f(j2));
                        if (iG != iG2) {
                            my1VarH2.f(u4hVar.l(iG, iG2), xvVar);
                        }
                    } else if (!h5h.d(j3)) {
                        long jC = u4hVar.a.b.c();
                        wl2 wl2Var = jC != 16 ? new wl2(jC) : null;
                        long j5 = wl2Var != null ? wl2Var.a : -72057594037927936L;
                        xvVar.f(wl2.c(wl2.d(j5) * 0.2f, j5));
                        int iG3 = anaVar.g(h5h.g(j3));
                        int iG4 = anaVar.g(h5h.f(j3));
                        if (iG3 != iG4) {
                            my1VarH2.f(u4hVar.l(iG3, iG4), xvVar);
                        }
                    } else if (!h5h.d(c4hVar.b)) {
                        xvVar.f(j4);
                        long j6 = c4hVar.b;
                        int iG5 = anaVar.g(h5h.g(j6));
                        int iG6 = anaVar.g(h5h.f(j6));
                        if (iG5 != iG6) {
                            my1VarH2.f(u4hVar.l(iG5, iG6), xvVar);
                        }
                    }
                    s6e.Q(my1VarH2, u4hVar);
                }
                return woiVar;
            case 23:
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                ?? r1 = ((rd3) obj5).g;
                nk7Var.t0(((k0) r1).b(), new g6(new v52((byte) 23), r1, (byte) 16), null, new h6(r1, (byte) 13), new cz2(-1117249557, true, new zd3(r1, (String) obj3, (gt5) obj4, r11)));
                return woiVar;
            case 24:
                am3 am3Var = (am3) obj5;
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                am3Var.d.B(pl3Var, (String) obj3);
                am3Var.a(new tl3((gt5) obj4, pl3Var, (byte) 1));
                return woiVar;
            case 25:
                ((ujc) obj).getClass();
                ((am3) obj5).a(new ul3((gt5) obj4, (ujc) obj3, (byte) 1));
                return woiVar;
            case 26:
                l1d l1dVar = (l1d) obj5;
                a30 a30Var = (a30) obj;
                float fFloatValue4 = ((Number) a30Var.e.getValue()).floatValue() - l1dVar.q;
                float fA = ((hqd) obj4).a(fFloatValue4);
                l1dVar.q = ((Number) a30Var.e.getValue()).floatValue();
                ((l1d) obj3).q = ((Number) a30Var.b()).floatValue();
                if (Math.abs(fFloatValue4 - fA) > 0.5f) {
                    a30Var.a();
                }
                return woiVar;
            case 27:
                Context context = (Context) obj4;
                f0h f0hVar = (f0h) obj3;
                aa3 aa3Var = (aa3) obj;
                List list4 = ((pzg) obj5).a;
                int size = list4.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ozg ozgVar = (ozg) list4.get(i4);
                    if (ozgVar instanceof a0h) {
                        a0h a0hVar = (a0h) ozgVar;
                        aa3.b(aa3Var, new f6(a0hVar, (byte) 19), a0hVar.c == 0 ? null : new cz2(-1930700965, true, new zzg(a0hVar, b2)), new m12(a0hVar, f0hVar, (byte) 14), 6);
                    } else if (ozgVar instanceof g0h) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            kjb.d(aa3Var, context, (g0h) ozgVar);
                        }
                    } else if (ozgVar instanceof e0h) {
                        aa3Var.a.add(wpa.q);
                    }
                }
                return woiVar;
            case 28:
                hf4 hf4Var = (hf4) obj5;
                nf4 nf4Var = (nf4) obj4;
                j1d j1dVar = (j1d) obj3;
                nf4 nf4Var2 = (nf4) obj;
                if (!nf4Var2.F) {
                    return thi.t;
                }
                if (nf4Var2.I != null) {
                    j17.c("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                gt5 gt5Var5 = nf4Var2.G;
                of4 of4Var = gt5Var5 != null ? (of4) gt5Var5.j(hf4Var) : null;
                nf4Var2.I = of4Var;
                boolean z = of4Var != null;
                if (z) {
                    ((ru) ((gt) rn3.T(nf4Var)).getDragAndDropManager()).b.add(nf4Var2);
                }
                j1dVar.q = j1dVar.q || z;
                return thi.q;
            default:
                ab9 ab9Var = (ab9) obj5;
                yg4 yg4Var = (yg4) obj4;
                lib libVar = (lib) obj3;
                kib kibVar = (kib) obj;
                boolean zU0 = ab9Var.u0();
                jr jrVar = yg4Var.G;
                float f5 = zU0 ? jrVar.c().f(yg4Var.G.i.getValue()) : jrVar.j.h();
                boolean zU1 = ab9Var.u0();
                if (Float.isNaN(f5)) {
                    throw new kr(zU1, yg4Var.J, yg4Var.G.c(), yg4Var.G.i.getValue());
                }
                eh7 eh7Var = rn3.S(yg4Var).S;
                eh7 eh7Var2 = eh7.t;
                dsa dsaVar = dsa.t;
                if (eh7Var == eh7Var2 && yg4Var.I == dsaVar) {
                    f = -1.0f;
                }
                dsa dsaVar2 = yg4Var.I;
                float f6 = dsaVar2 == dsaVar ? f * f5 : 0.0f;
                fFloatValue = dsaVar2 == dsa.q ? f5 : 0.0f;
                kibVar.q = true;
                kibVar.g(libVar, ul8.R(f6), ul8.R(fFloatValue), 0.0f);
                kibVar.q = false;
                return woiVar;
        }
    }

    public /* synthetic */ f5(byte b, gt5 gt5Var, Object obj, Object obj2) {
        this.q = b;
        this.t = obj;
        this.v = obj2;
        this.u = gt5Var;
    }

    public /* synthetic */ f5(et5 et5Var, et5 et5Var2, np7 np7Var) {
        this.q = (byte) 3;
        this.v = et5Var;
        this.t = et5Var2;
        this.u = np7Var;
    }

    public /* synthetic */ f5(gt5 gt5Var, gt5 gt5Var2, String str) {
        this.q = (byte) 17;
        this.u = gt5Var;
        this.t = str;
        this.v = gt5Var2;
    }

    public /* synthetic */ f5(l1d l1dVar, hqd hqdVar, l1d l1dVar2, vw3 vw3Var) {
        this.q = (byte) 26;
        this.t = l1dVar;
        this.u = hqdVar;
        this.v = l1dVar2;
    }

    public /* synthetic */ f5(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
