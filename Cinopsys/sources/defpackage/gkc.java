package defpackage;

import android.app.Activity;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gkc implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ gkc(String str, String str2, String str3, String str4, String str5, d5g d5gVar, kb9 kb9Var, eu0 eu0Var) {
        this.q = (byte) 2;
        this.v = str;
        this.t = str2;
        this.u = str3;
        this.w = str4;
        this.x = str5;
        this.y = d5gVar;
        this.z = kb9Var;
        this.A = eu0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strL;
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.u;
        Object obj8 = this.t;
        Object obj9 = this.v;
        switch (b) {
            case 0:
                vkc vkcVar = (vkc) obj8;
                Activity activity = (Activity) obj7;
                String str2 = (String) obj9;
                blc blcVar = (blc) obj6;
                rag ragVar = (rag) obj5;
                hqb hqbVar = (hqb) obj4;
                Boolean bool = (Boolean) obj3;
                wag wagVar = (wag) obj;
                wagVar.getClass();
                qe8 qe8Var = qe8.PURCHASE;
                rkc rkcVar = new rkc(qe8Var, (o1d) obj2, (byte) 0);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar.b();
                            Log.d(strL, str);
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                        }
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                        vkcVar.u.m(activity, str2, blcVar, new k9d(wagVar, ragVar), hqbVar, bool);
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
            case 1:
                lrc lrcVar = (lrc) obj8;
                e4a e4aVar = (e4a) obj7;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mx6 mx6VarC = ((csc) e4aVar.getValue()).c(lrcVar);
                adb adbVar = new adb((byte) 14);
                mn7Var.u0(((k0) mx6VarC).b(), new nv1(adbVar, mx6VarC, (byte) 20), new nv1(mx6VarC, (byte) 21), new cz2(2039820996, true, new v7d(mx6VarC, (a6a) obj9, (ut5) obj6, (ut5) obj5, (vt5) obj4, (wt5) obj3, (msc) obj2, e4aVar)));
                if (((csc) e4aVar.getValue()).d(lrcVar).c) {
                    mn7.t0(mn7Var, null, wpa.P, 3);
                }
                return woiVar;
            default:
                String str3 = (String) obj8;
                String str4 = (String) obj7;
                String str5 = (String) obj6;
                String str6 = (String) obj5;
                kb9 kb9Var = (kb9) obj3;
                eu0 eu0Var = (eu0) obj2;
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.r(l8eVar, 5);
                j8e.j(l8eVar, (String) obj9);
                if (!((Boolean) ((d5g) obj4).getValue()).booleanValue()) {
                    str3 = str4;
                }
                j8e.u(l8eVar, str3);
                j8e.e(l8eVar, str5, new o9(kb9Var, (byte) 3));
                j8e.l(l8eVar, bn1.N(new ei3(str5, new o9(kb9Var, (byte) 4))));
                j8e.b(l8eVar, str6, new xhg(eu0Var, (byte) 0));
                return woiVar;
        }
    }

    public /* synthetic */ gkc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
        this.z = obj7;
        this.A = obj8;
    }
}
