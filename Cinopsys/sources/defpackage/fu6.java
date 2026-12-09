package defpackage;

import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fu6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ fu6(u65 u65Var, int i, wn7 wn7Var) {
        this.q = (byte) 8;
        this.t = u65Var;
        this.u = wn7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r13v2, types: [gt5] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v99, types: [java.lang.Object, java.util.List, mx6] */
    /* JADX WARN: Type inference failed for: r3v60, types: [java.lang.Object, java.util.List, mx6] */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        cs7 cs7Var;
        byte b = 4;
        byte b2 = 5;
        float fT = 0.0f;
        byte b3 = 6;
        int i = 0;
        char c = 2;
        byte b4 = 3;
        ?? E = 0;
        byte b5 = 1;
        switch (this.q) {
            case 0:
                yz yzVar = (yz) this.t;
                yz yzVar2 = (yz) this.u;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                if (((Number) yzVar.d()).floatValue() <= 1.0f) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (((rma) yzVar2.d()).a & 4294967295L));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (xcdVar.I & 4294967295L)) / 2.0f;
                    if (fIntBitsToFloat2 < 1.0f) {
                        fIntBitsToFloat2 = 1.0f;
                    }
                    fT = zsk.t(fIntBitsToFloat / fIntBitsToFloat2, 0.0f, 1.0f);
                }
                float f = 1.0f - (0.15f * fT);
                xcdVar.o(((Number) yzVar.d()).floatValue() * f);
                xcdVar.p(((Number) yzVar.d()).floatValue() * f);
                xcdVar.w(Float.intBitsToFloat((int) (((rma) yzVar2.d()).a >> 32)));
                xcdVar.D(Float.intBitsToFloat((int) (((rma) yzVar2.d()).a & 4294967295L)));
                xcdVar.c(1.0f - fT);
                return woi.a;
            case 1:
                ev6 ev6Var = (ev6) this.t;
                b4b b4bVar = (b4b) this.u;
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                float fH = b4bVar.h();
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (xcdVar2.I >> 32)) / Float.intBitsToFloat((int) (xcdVar2.I & 4294967295L));
                float fT2 = zsk.t(ev6Var.c, 1.0f, 4.0f);
                float f2 = (fH <= 0.0f || fIntBitsToFloat3 <= 0.0f) ? 1.0f : fH / fIntBitsToFloat3;
                float fMax = ((Math.max(f2, 1.0f) * fT2) - 1.0f) / 2.0f;
                float fMax2 = ((Math.max(1.0f / f2, 1.0f) * fT2) - 1.0f) / 2.0f;
                float fT3 = zsk.t(ev6Var.a, -fMax, fMax) + 0.0f;
                float fT4 = zsk.t(ev6Var.b, -fMax2, fMax2) + 0.0f;
                xcdVar2.o(fT2);
                xcdVar2.p(fT2);
                xcdVar2.w(Float.intBitsToFloat((int) (xcdVar2.I >> 32)) * fT3);
                xcdVar2.D(Float.intBitsToFloat((int) (xcdVar2.I & 4294967295L)) * fT4);
                return woi.a;
            case 2:
                gt5 gt5Var = (gt5) this.t;
                b4b b4bVar2 = (b4b) this.u;
                gj0 gj0Var = (gj0) obj;
                gj0Var.getClass();
                long jH = gj0Var.a.h();
                if (jH != 9205357640488583168L) {
                    int i2 = (int) (jH & 4294967295L);
                    if (Float.intBitsToFloat(i2) > 0.0f) {
                        b4bVar2.i(Float.intBitsToFloat((int) (jH >> 32)) / Float.intBitsToFloat(i2));
                        gt5Var.j(Float.valueOf(b4bVar2.h()));
                    }
                }
                return woi.a;
            case 3:
                ns7 ns7Var = (ns7) this.t;
                ahk ahkVar = (ahk) this.u;
                ((kd4) obj).getClass();
                ns7Var.h().a(ahkVar);
                return new db1(ns7Var, ahkVar, b4);
            case 4:
                View view = (View) this.t;
                String str = (String) this.u;
                ((kd4) obj).getClass();
                view.getClass();
                View rootView = view.getRootView();
                Object tag = rootView.getTag(R.id.metricsStateHolder);
                if (tag == null) {
                    tag = new tbb();
                    rootView.setTag(R.id.metricsStateHolder, tag);
                }
                ih0 ih0Var = ((tbb) tag).a;
                if (ih0Var != null) {
                    synchronized (((ArrayList) ih0Var.b)) {
                        long jNanoTime = System.nanoTime();
                        ih0Var.j(jNanoTime, "screen", (ArrayList) ih0Var.a);
                        ((ArrayList) ih0Var.a).add(ih0Var.f(jNanoTime, new q5g("screen", str)));
                    }
                }
                return new sw((byte) 2);
            case 5:
                cl7 cl7Var = (cl7) this.t;
                ml7 ml7Var = (ml7) this.u;
                wm7 wm7Var = (wm7) obj;
                syf syfVarR = xw2.r();
                E = syfVarR != null ? syfVarR.e() : 0;
                syf syfVarU = xw2.u(syfVarR);
                try {
                    int iH = ((c4b) ml7Var.c.b).h();
                    xw2.x(syfVarR, syfVarU, E);
                    cl7Var.b(wm7Var, iH);
                    return woi.a;
                } catch (Throwable th) {
                    xw2.x(syfVarR, syfVarU, E);
                    throw th;
                }
            case 6:
                uk7 uk7Var = (uk7) this.t;
                tk7 tk7Var = (tk7) this.u;
                int iIntValue = ((Integer) obj).intValue();
                gl7 gl7Var = uk7Var.e;
                int i3 = gl7Var.i;
                int iE = gl7Var.e(iIntValue);
                return tk7Var.a0(iIntValue, 0, iE, tk7Var.v, uk7Var.a(0, iE));
            case 7:
                do7 do7Var = (do7) this.u;
                wm7 wm7Var2 = (wm7) obj;
                syf syfVarR2 = xw2.r();
                gt5 gt5VarE = syfVarR2 != null ? syfVarR2.e() : null;
                syf syfVarU2 = xw2.u(syfVarR2);
                try {
                    int iH2 = ((c4b) do7Var.d.b).h();
                    xw2.x(syfVarR2, syfVarU2, gt5VarE);
                    int i4 = wm7Var2.a;
                    int i5 = i4 != -1 ? i4 : 2;
                    while (i < i5) {
                        wm7Var2.a(iH2 + i);
                        i++;
                    }
                    return woi.a;
                } catch (Throwable th2) {
                    xw2.x(syfVarR2, syfVarU2, gt5VarE);
                    throw th2;
                }
            case 8:
                woi woiVar = woi.a;
                u65 u65Var = (u65) this.t;
                wn7 wn7Var = (wn7) this.u;
                bqb bqbVar = (bqb) obj;
                if (u65Var != null) {
                    vdg vdgVar = bqbVar.e;
                    int iC = vdgVar != null ? vdgVar.c() : 0;
                    int iE2 = 0;
                    while (i < iC) {
                        iE2 += (int) (wn7Var.r == dsa.q ? bqbVar.e(i) & 4294967295L : bqbVar.e(i) >> 32);
                        i++;
                    }
                    u65Var.t.j(Integer.valueOf(iE2));
                }
                return woiVar;
            case 9:
                gt5 gt5Var2 = (gt5) this.t;
                yo7 yo7Var = (yo7) this.u;
                bqb bqbVar2 = (bqb) obj;
                vdg vdgVar2 = bqbVar2.e;
                int iC2 = vdgVar2 != null ? vdgVar2.c() : 0;
                int iE3 = 0;
                while (i < iC2) {
                    iE3 += (int) (yo7Var.v == dsa.q ? bqbVar2.e(i) & 4294967295L : bqbVar2.e(i) >> 32);
                    i++;
                }
                gt5Var2.j(Integer.valueOf(iE3));
                return woi.a;
            case 10:
                ss7 ss7Var = (ss7) this.t;
                ns7 ns7Var2 = (ns7) this.u;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                ms7 ms7Var = (ms7) entry.getKey();
                rs7 rs7Var = (rs7) entry.getValue();
                while (true) {
                    ds7 ds7Var = rs7Var.a;
                    ds7 ds7Var2 = ss7Var.i;
                    ArrayList arrayList = ss7Var.h;
                    if (ds7Var.compareTo(ds7Var2) > 0 && !ss7Var.g) {
                        ai2 ai2Var = ss7Var.c;
                        ai2Var.getClass();
                        ms7Var.getClass();
                        if (((y3a) ai2Var.t).c(ms7Var)) {
                            as7 as7Var = cs7.Companion;
                            ds7 ds7Var3 = rs7Var.a;
                            as7Var.getClass();
                            ds7Var3.getClass();
                            int iOrdinal = ds7Var3.ordinal();
                            if (iOrdinal == 2) {
                                cs7Var = cs7.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                cs7Var = iOrdinal != 4 ? null : cs7.ON_PAUSE;
                            } else {
                                cs7Var = cs7.ON_STOP;
                            }
                            if (cs7Var == null) {
                                w46.r("no event down from ", rs7Var.a);
                                return null;
                            }
                            arrayList.add(cs7Var.a());
                            rs7Var.a(ns7Var2, cs7Var);
                            vl2.B0(arrayList);
                        }
                    }
                    return woi.a;
                }
            case 11:
                kib kibVar = (kib) obj;
                ArrayList arrayListA0 = leg.A0((List) this.t, (et5) ((ew7) this.u).b);
                if (arrayListA0 != null) {
                    int size = arrayListA0.size();
                    while (i < size) {
                        k3b k3bVar = (k3b) arrayListA0.get(i);
                        lib libVar = (lib) k3bVar.q;
                        et5 et5Var = (et5) k3bVar.t;
                        kib.k(kibVar, libVar, et5Var != null ? ((r47) et5Var.b()).a : 0L);
                        i++;
                    }
                }
                return woi.a;
            case 12:
                gt5 gt5Var3 = (gt5) this.t;
                e28 e28Var = (e28) this.u;
                String str2 = (String) obj;
                str2.getClass();
                String str3 = e28Var.n;
                if (str3 != null) {
                    str2 = str3;
                }
                gt5Var3.j(str2);
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                gt5 gt5Var4 = (gt5) this.t;
                pz7 pz7Var = (pz7) this.u;
                ((ej0) obj).getClass();
                gt5Var4.j(pz7Var);
                return woi.a;
            case 14:
                d28 d28Var = (d28) this.t;
                gt5 gt5Var5 = (gt5) this.u;
                String str4 = (String) obj;
                str4.getClass();
                d28Var.q(ix7.a);
                if (gt5Var5 != null) {
                    gt5Var5.j(str4);
                }
                return woi.a;
            case 15:
                e4a e4aVar = (e4a) this.t;
                d9d d9dVar = (d9d) this.u;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                List list = ((d18) e4aVar.getValue()).d;
                if (list == null) {
                    list = mp4.q;
                }
                nk7Var.t0(list.size(), new gl5(new dp7(b2), list, (byte) 13), null, new h6(list, (byte) 24), new cz2(-1942245546, true, new tb(list, d9dVar, b3)));
                return woi.a;
            case 16:
                d28 d28Var2 = (d28) this.t;
                Integer num = (Integer) this.u;
                String str5 = (String) obj;
                str5.getClass();
                d28Var2.q(new jy7(num.intValue(), str5));
                return woi.a;
            case 17:
                yz yzVar3 = (yz) this.t;
                e4a e4aVar2 = (e4a) this.u;
                xcd xcdVar3 = (xcd) obj;
                int i6 = MainActivity.M0;
                xcdVar3.getClass();
                float fT5 = zsk.t(((Number) yzVar3.d()).floatValue(), 0.0f, 1.0f);
                float fA = cg5.a(fT5, 2.0f, 3.0f, fT5 * fT5);
                float f3 = 1.0f - ((1.0f - fA) * (0.5999999f * fA));
                float fB = ee6.b(fA, 0.5f, 0.3f, 0.0f, 1.0f);
                xcdVar3.c(1.0f - ((3.0f - (fB * 2.0f)) * (fB * fB)));
                boolean zBooleanValue = ((Boolean) e4aVar2.getValue()).booleanValue();
                long j = xcdVar3.I >> 32;
                xcdVar3.w((zBooleanValue ? -Float.intBitsToFloat((int) j) : Float.intBitsToFloat((int) j)) * 0.22f * fA);
                xcdVar3.o(f3);
                xcdVar3.p(f3);
                xcdVar3.f(true);
                xcdVar3.s(ii8.a);
                return woi.a;
            case 18:
                v2 v2Var = (v2) this.t;
                ut5 ut5Var = (ut5) this.u;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : v2Var) {
                    if (hashSet.add(((ce9) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                mn7Var.u0(arrayList2.size(), new gl5(new md9(b5), arrayList2, (byte) 16), new vw(arrayList2, (byte) 2), new cz2(802480018, true, new tb(arrayList2, ut5Var, (byte) 7)));
                return woi.a;
            case 19:
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.t;
                final e4a e4aVar3 = (e4a) this.u;
                ((kd4) obj).getClass();
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: oi9
                    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                    public final void onTouchExplorationStateChanged(boolean z) {
                        e4aVar3.setValue(Boolean.valueOf(z));
                    }
                };
                if (accessibilityManager != null) {
                    accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                }
                return new db1(accessibilityManager, touchExplorationStateChangeListener, b);
            case 20:
                a6a a6aVar = (a6a) this.t;
                li9 li9Var = (li9) this.u;
                ne6 ne6Var = (ne6) obj;
                ne6Var.getClass();
                xg7.D0(ne6Var, a6aVar, li9Var);
                return woi.a;
            case 21:
                ((b2a) this.t).a0((s32) this.u, obj);
                return woi.a;
            case 22:
                ll8 ll8Var = (ll8) this.t;
                gt5 gt5Var6 = (gt5) this.u;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                ?? r3 = ll8Var.c;
                mn7Var2.u0(((k0) r3).b(), new gl5(new c7a(b4), r3, (byte) 22), new w7a(r3, (byte) 1), new cz2(802480018, true, new zt0((List) r3, ll8Var, gt5Var6, b3)));
                return woi.a;
            case 23:
                rja rjaVar = (rja) this.t;
                ti8 ti8Var = (ti8) this.u;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (zBooleanValue2 && ((kck) rjaVar.f).d()) {
                    ti8Var.P("android.permission.POST_NOTIFICATIONS", null);
                } else {
                    i53.A(e9e.r(rjaVar), null, null, new f06(zBooleanValue2, (Object) rjaVar, (ja3) E, (byte) c), 3);
                }
                return woi.a;
            case 24:
                ns7 ns7Var3 = (ns7) this.t;
                rja rjaVar2 = (rja) this.u;
                ((kd4) obj).getClass();
                h5 h5Var = new h5(rjaVar2, b5);
                ns7Var3.h().a(h5Var);
                return new db1(ns7Var3, h5Var, b2);
            case 25:
                ai2 ai2Var2 = (ai2) this.t;
                wla wlaVar = (wla) this.u;
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                Log.e("[Purchases] - ERROR", String.format("Error computing offline CustomerInfo. Will return original error. Creation error: %s", Arrays.copyOf(new Object[]{ujcVar}, 1)));
                m64 m64Var = (m64) ai2Var2.v;
                if (m64Var != null) {
                    m64Var.b(ujcVar);
                }
                wlaVar.j(ujcVar);
                return woi.a;
            case 26:
                ena enaVar = (ena) this.t;
                lib libVar2 = (lib) this.u;
                kib kibVar2 = (kib) obj;
                long j2 = ((r47) enaVar.G.j(kibVar2)).a;
                int i7 = (int) (j2 >> 32);
                int i8 = (int) (j2 & 4294967295L);
                if (enaVar.H) {
                    kib.o(kibVar2, libVar2, i7, i8, null, 12);
                } else {
                    kib.s(kibVar2, libVar2, i7, i8, null, 12);
                }
                return woi.a;
            case 27:
                ArrayList arrayList3 = (ArrayList) this.t;
                Map map = (Map) this.u;
                mn7 mn7Var3 = (mn7) obj;
                mn7Var3.getClass();
                mn7.v0(mn7Var3, arrayList3.size(), null, new cz2(-392886196, true, new b6(map, arrayList3, b2)), 6);
                return woi.a;
            case 28:
                vt5 vt5Var = (vt5) this.t;
                String str6 = (String) this.u;
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                vt5Var.g(null, ka4Var.a, str6);
                return woi.a;
            default:
                fta ftaVar = (fta) this.t;
                gt5 gt5Var7 = (gt5) this.u;
                mn7 mn7Var4 = (mn7) obj;
                mn7Var4.getClass();
                ?? r2 = ftaVar.J;
                mn7Var4.u0(((k0) r2).b(), new gl5(new c7a((byte) 20), r2, (byte) 25), new w7a(r2, (byte) 3), new cz2(802480018, true, new u21(r2, gt5Var7, b3)));
                return woi.a;
        }
    }

    public /* synthetic */ fu6(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
