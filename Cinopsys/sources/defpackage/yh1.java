package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yh1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ yh1(bb6 bb6Var, String str, String str2, qpb qpbVar) {
        this.q = (byte) 5;
        this.u = str;
        this.t = str2;
        this.v = qpbVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strL;
        String str;
        yfi yfiVar;
        ja3 ja3Var;
        nh4 nh4Var;
        byte b = this.q;
        byte b2 = 3;
        byte b3 = 0;
        ja3 ja3Var2 = null;
        woi woiVar = woi.a;
        Object obj2 = this.v;
        Object obj3 = this.t;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                ((ki1) obj4).z(new ai1((gt5) obj2, list), (gt5) obj3, "inapp");
                return woiVar;
            case 1:
                am3 am3Var = (am3) obj4;
                String str2 = (String) obj2;
                gt5 gt5Var = (gt5) obj3;
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                qe8 qe8Var = qe8.RC_SUCCESS;
                ec ecVar = new ec(qe8Var, (byte) 14);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.c.h();
                        gy0 gy0Var = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var.t).c(pl3Var, str2);
                        ((fsc) gy0Var.u).l(pl3Var, str2);
                        gy0Var.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.c.h();
                        gy0 gy0Var2 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var2.t).c(pl3Var, str2);
                        ((fsc) gy0Var2.u).l(pl3Var, str2);
                        gy0Var2.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.c.h();
                        gy0 gy0Var3 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var3.t).c(pl3Var, str2);
                        ((fsc) gy0Var3.u).l(pl3Var, str2);
                        gy0Var3.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.c.h();
                        gy0 gy0Var4 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var4.t).c(pl3Var, str2);
                        ((fsc) gy0Var4.u).l(pl3Var, str2);
                        gy0Var4.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.c.h();
                        gy0 gy0Var5 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var5.t).c(pl3Var, str2);
                        ((fsc) gy0Var5.u).l(pl3Var, str2);
                        gy0Var5.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.c.h();
                        gy0 gy0Var6 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var6.t).c(pl3Var, str2);
                        ((fsc) gy0Var6.u).l(pl3Var, str2);
                        gy0Var6.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.c.h();
                        gy0 gy0Var7 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var7.t).c(pl3Var, str2);
                        ((fsc) gy0Var7.u).l(pl3Var, str2);
                        gy0Var7.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.c.h();
                        gy0 gy0Var8 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var8.t).c(pl3Var, str2);
                        ((fsc) gy0Var8.u).l(pl3Var, str2);
                        gy0Var8.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        am3Var.c.h();
                        gy0 gy0Var9 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var9.t).c(pl3Var, str2);
                        ((fsc) gy0Var9.u).l(pl3Var, str2);
                        gy0Var9.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.c.h();
                        gy0 gy0Var10 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var10.t).c(pl3Var, str2);
                        ((fsc) gy0Var10.u).l(pl3Var, str2);
                        gy0Var10.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.c.h();
                        gy0 gy0Var11 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var11.t).c(pl3Var, str2);
                        ((fsc) gy0Var11.u).l(pl3Var, str2);
                        gy0Var11.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.c.h();
                        gy0 gy0Var12 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var12.t).c(pl3Var, str2);
                        ((fsc) gy0Var12.u).l(pl3Var, str2);
                        gy0Var12.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        am3Var.c.h();
                        gy0 gy0Var13 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var13.t).c(pl3Var, str2);
                        ((fsc) gy0Var13.u).l(pl3Var, str2);
                        gy0Var13.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        am3Var.c.h();
                        gy0 gy0Var14 = am3Var.d;
                        str2.getClass();
                        ((u54) gy0Var14.t).c(pl3Var, str2);
                        ((fsc) gy0Var14.u).l(pl3Var, str2);
                        gy0Var14.B(pl3Var, str2);
                        am3Var.a(new tl3(gt5Var, pl3Var, b3));
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
            case 2:
                yfi yfiVar2 = (yfi) obj4;
                wr4 wr4Var = (wr4) obj3;
                h15 h15Var = (h15) obj2;
                int iOrdinal = ((kr4) obj).ordinal();
                if (iOrdinal == 0) {
                    wnd wndVarE = wr4Var.a.e();
                    if (wndVarE != null) {
                        yfiVar = new yfi(wndVarE.c());
                    } else {
                        wnd wndVarE2 = h15Var.a.e();
                        yfiVar = wndVarE2 != null ? new yfi(wndVarE2.c()) : null;
                    }
                } else if (iOrdinal == 1) {
                    yfiVar = yfiVar2;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    wnd wndVarE3 = h15Var.a.e();
                    yfiVar = new yfi(wndVarE3 != null ? wndVarE3.c() : v7h.I(0.5f, 0.5f));
                }
                return new yfi(yfiVar != null ? yfiVar.a : v7h.I(0.5f, 0.5f));
            case 3:
                tq0 tq0Var = (tq0) obj3;
                String str3 = (String) obj2;
                Map map = (Map) obj;
                map.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((Map) obj4).entrySet()) {
                    if (e77.i((String) entry.getKey(), "Authorization")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return tq0Var.h(((k90) tq0Var.a).m, pq4.B, map, null, linkedHashMap, false, (480 & 64) != 0 ? mp4.q : null, 0, false, (480 & 512) != 0 ? null : str3);
            case 4:
                return n86.p((UiModeManager) obj4, (Context) obj3, (b4b) obj2, (kd4) obj);
            case 5:
                String str4 = (String) obj4;
                String str5 = (String) obj3;
                qpb qpbVar = (qpb) obj2;
                t3a t3aVar = (t3a) obj;
                qpb qpbVar2 = bb6.c;
                qpb qpbVar3 = bb6.d;
                String str6 = "";
                if (((String) bki.C(t3aVar, qpbVar3, "")).equals(str4)) {
                    qpb qpbVarC = bb6.c(t3aVar, str4);
                    if (qpbVarC != null && !qpbVarC.a.equals(str5)) {
                        qpb qpbVarC2 = bb6.c(t3aVar, str4);
                        if (qpbVarC2 != null) {
                            HashSet hashSet = new HashSet((Collection) bki.C(t3aVar, qpbVarC2, new HashSet()));
                            hashSet.remove(str4);
                            if (hashSet.isEmpty()) {
                                t3aVar.d(qpbVarC2);
                            } else {
                                t3aVar.f(qpbVarC2, hashSet);
                            }
                        }
                        HashSet hashSet2 = new HashSet((Collection) bki.C(t3aVar, qpbVar, new HashSet()));
                        hashSet2.add(str4);
                        t3aVar.f(qpbVar, hashSet2);
                    }
                    return null;
                }
                long jLongValue = ((Long) bki.C(t3aVar, qpbVar2, 0L)).longValue();
                if (jLongValue + 1 == 30) {
                    long jLongValue2 = ((Long) bki.C(t3aVar, qpbVar2, 0L)).longValue();
                    Set hashSet3 = new HashSet();
                    String str7 = null;
                    for (Map.Entry entry2 : t3aVar.a().entrySet()) {
                        if (entry2.getValue() instanceof Set) {
                            Set<String> set = (Set) entry2.getValue();
                            for (String str8 : set) {
                                ja3 ja3Var3 = ja3Var2;
                                if (str7 == null || str7.compareTo(str8) > 0) {
                                    str6 = ((qpb) entry2.getKey()).a;
                                    str7 = str8;
                                    hashSet3 = set;
                                }
                                ja3Var2 = ja3Var3;
                            }
                        }
                        ja3Var2 = ja3Var2;
                    }
                    ja3Var = ja3Var2;
                    HashSet hashSet4 = new HashSet(hashSet3);
                    hashSet4.remove(str7);
                    str6.getClass();
                    t3aVar.f(new qpb(str6), hashSet4);
                    jLongValue = jLongValue2 - 1;
                    t3aVar.f(qpbVar2, Long.valueOf(jLongValue));
                } else {
                    ja3Var = null;
                }
                HashSet hashSet5 = new HashSet((Collection) bki.C(t3aVar, qpbVar, new HashSet()));
                hashSet5.add(str4);
                t3aVar.f(qpbVar, hashSet5);
                t3aVar.f(qpbVar2, Long.valueOf(jLongValue + 1));
                t3aVar.f(qpbVar3, str4);
                return ja3Var;
            case 6:
                qx3 qx3Var = (qx3) obj4;
                hc3 hc3Var = (hc3) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                int iIntValue = ((Integer) obj).intValue();
                if (((c4b) qx3Var.e.u).h() == iIntValue) {
                    i53.A(hc3Var, null, null, new fl0(arrayList, iIntValue, ja3Var2, b2), 3);
                } else {
                    i53.A(hc3Var, null, null, new mj6(qx3Var, iIntValue, ja3Var2, b3), 3);
                }
                return woiVar;
            case 7:
                ei7 ei7Var = (ei7) obj4;
                oy1 oy1Var = ei7Var.q;
                gt5 gt5Var2 = (gt5) obj3;
                ph4 ph4Var = (ph4) obj;
                nh4 nh4Var2 = ei7Var.t;
                ei7Var.t = (nh4) obj2;
                try {
                    w04 w04VarB = ph4Var.E0().b();
                    eh7 eh7VarJ = ph4Var.E0().J();
                    my1 my1VarH = ph4Var.E0().H();
                    long jO = ph4Var.E0().O();
                    j56 j56Var = (j56) ph4Var.E0().u;
                    w04 w04VarB2 = oy1Var.t.b();
                    eh7 eh7VarJ2 = oy1Var.t.J();
                    my1 my1VarH2 = oy1Var.t.H();
                    long jO2 = oy1Var.t.O();
                    ai2 ai2Var = oy1Var.t;
                    try {
                        j56 j56Var2 = (j56) ai2Var.u;
                        ai2Var.h0(w04VarB);
                        ai2Var.i0(eh7VarJ);
                        ai2Var.g0(my1VarH);
                        ai2Var.j0(jO);
                        ai2Var.u = j56Var;
                        my1VarH.j();
                        try {
                            gt5Var2.j(ei7Var);
                            my1VarH.q();
                            ai2 ai2Var2 = oy1Var.t;
                            ai2Var2.h0(w04VarB2);
                            ai2Var2.i0(eh7VarJ2);
                            ai2Var2.g0(my1VarH2);
                            ai2Var2.j0(jO2);
                            ai2Var2.u = j56Var2;
                            ei7Var.t = nh4Var2;
                            return woiVar;
                        } catch (Throwable th) {
                            nh4Var = nh4Var2;
                            try {
                                my1VarH.q();
                                ai2 ai2Var3 = oy1Var.t;
                                ai2Var3.h0(w04VarB2);
                                ai2Var3.i0(eh7VarJ2);
                                ai2Var3.g0(my1VarH2);
                                ai2Var3.j0(jO2);
                                ai2Var3.u = j56Var2;
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                ei7Var.t = nh4Var;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        nh4Var = nh4Var2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    nh4Var = nh4Var2;
                }
                break;
            case 8:
                ns7 ns7Var = (ns7) obj4;
                final xs7 xs7Var = (xs7) obj2;
                final gt5 gt5Var3 = (gt5) obj3;
                final o1d o1dVar = new o1d();
                ls7 ls7Var = new ls7() { // from class: is7
                    @Override // defpackage.ls7
                    public final void c(ns7 ns7Var2, cs7 cs7Var) {
                        int i = ks7.a[cs7Var.ordinal()];
                        o1d o1dVar2 = o1dVar;
                        if (i == 1) {
                            o1dVar2.q = gt5Var3.j(xs7Var);
                        } else {
                            if (i != 2) {
                                return;
                            }
                            ys7 ys7Var = (ys7) o1dVar2.q;
                            if (ys7Var != null) {
                                ys7Var.a();
                            }
                            o1dVar2.q = null;
                        }
                    }
                };
                ns7Var.h().a(ls7Var);
                return new js7(ns7Var, ls7Var, o1dVar, b3);
            case 9:
                n6a n6aVar = (n6a) obj4;
                f03 f03Var = (f03) obj3;
                c6a c6aVar = (c6a) obj2;
                if (n6aVar.e != null) {
                    vbd.o("NavigationEventState '", n6aVar, "' is already registered with a NavigationEventHandler '", f03Var, "'.");
                    return null;
                }
                n6aVar.e = f03Var;
                c6a.a(c6aVar, f03Var);
                return new cv0(f03Var, n6aVar, (byte) 5);
            case 10:
                q29 q29Var = (q29) obj4;
                ne4 ne4Var = (ne4) obj2;
                nn6 nn6Var = (nn6) obj;
                nn6Var.getClass();
                z9a z9aVar = new z9a(ne4Var, ja3Var2, b3);
                aaa aaaVar = new aaa(ne4Var, ja3Var2, b3);
                nn6Var.a(zy8.a, new pn6(q29Var, (byte) 8));
                nn6Var.a(zy8.b, new pn6(z9aVar, (byte) 9));
                nn6Var.a(zy8.c, new ju0((Object) q29Var, obj3, (byte) 23));
                nn6Var.a(lg1.b, new pn6(aaaVar, (byte) 10));
                return woiVar;
            case 11:
                yid yidVar = (yid) obj;
                yidVar.getClass();
                wid.g(yidVar, (i06) obj4, ((uid) obj3).b);
                jz5 jz5Var = ((oy5) obj2).e;
                if (jz5Var != null) {
                    wid.e(yidVar, jz5Var);
                    yidVar.d(jz5Var.d, "interactionRefractionMultiplier");
                }
                return woiVar;
            case 12:
                ekd ekdVar = (ekd) obj4;
                kkd kkdVar = (kkd) obj2;
                y3a y3aVar = ekdVar.t;
                if (y3aVar.b(obj3)) {
                    ds.g(bjb.m(obj3, "Key ", " was used multiple times "));
                    return null;
                }
                ekdVar.q.remove(obj3);
                y3aVar.m(obj3, kkdVar);
                return new js7(ekdVar, obj3, kkdVar, b2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ab9 ab9Var = (ab9) obj4;
                jqe jqeVar = (jqe) obj3;
                lib libVar = (lib) obj2;
                kib kibVar = (kib) obj;
                dh7 dh7VarC = kibVar.c();
                if (dh7VarC != null) {
                    boolean zU0 = ab9Var.u0();
                    eqe eqeVar = jqeVar.G;
                    if (zU0) {
                        eqeVar.x = dh7VarC;
                    } else {
                        eqeVar.w = dh7VarC;
                    }
                }
                kibVar.g(libVar, 0, 0, 0.0f);
                return woiVar;
            case 14:
                e00 e00Var = (e00) obj2;
                Throwable th5 = (Throwable) obj;
                ((d2) obj4).j(th5);
                rp1 rp1Var = (rp1) ((gy0) obj3).v;
                rp1Var.c(th5, false);
                while (true) {
                    Object objA = j42.a(rp1Var.q());
                    if (objA == null) {
                        return woiVar;
                    }
                    e00Var.p(objA, th5);
                }
                break;
            case 15:
                pl3 pl3Var2 = (pl3) obj;
                pl3Var2.getClass();
                ((bm2) obj4).v(null, (Date) obj3);
                ((lkc) obj2).j(pl3Var2);
                return woiVar;
            case 16:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ((bm2) obj4).v(ujcVar, (Date) obj3);
                ((lkc) obj2).j(ujcVar);
                return woiVar;
            default:
                nxj nxjVar = (nxj) obj;
                nxjVar.getClass();
                nxjVar.a = (pxj) obj4;
                nxjVar.b = (ehj) obj3;
                nxjVar.c = (k60) obj2;
                return woiVar;
        }
    }

    public /* synthetic */ yh1(byte b, gt5 gt5Var, Object obj, Object obj2) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = gt5Var;
    }

    public /* synthetic */ yh1(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
        this.v = obj3;
    }
}
