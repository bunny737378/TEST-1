package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class yf0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ yf0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    @Override // defpackage.et5
    public final Object b() {
        String str;
        String str2;
        ut5 ut5Var;
        Boolean bool;
        switch (this.q) {
            case 0:
                ((l76) this.t).a(0);
                mg0 mg0Var = (mg0) this.u;
                ejh ejhVar = (ejh) this.v;
                dw6 dw6Var = (dw6) this.w;
                mg0Var.getClass();
                ejhVar.getClass();
                dw6Var.getClass();
                String strA = ejhVar.a("original");
                if (strA != null) {
                    mg0Var.f(dw6Var, strA);
                }
                return woi.a;
            case 1:
                it6 it6Var = (it6) this.t;
                String str3 = (String) this.v;
                String str4 = (String) this.w;
                synchronized (it6Var) {
                    qe8 qe8Var = qe8.USER;
                    dm3 dm3Var = new dm3(qe8Var, str4, str3, (byte) 2);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8 se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                str = "[Purchases] - " + se8Var.name();
                                str2 = (String) dm3Var.b();
                                Log.d(str, str2);
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 3:
                            se8 se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w("[Purchases] - " + se8Var2.name(), (String) dm3Var.b());
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 4:
                            se8 se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i("[Purchases] - " + se8Var3.name(), (String) dm3Var.b());
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 5:
                            se8 se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                str = "[Purchases] - " + se8Var4.name();
                                str2 = (String) dm3Var.b();
                                Log.d(str, str2);
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 7:
                            se8 se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i("[Purchases] - " + se8Var5.name(), (String) dm3Var.b());
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 8:
                            se8 se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                str = "[Purchases] - " + se8Var6.name();
                                str2 = (String) dm3Var.b();
                                Log.d(str, str2);
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 9:
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                str = "[Purchases] - " + se8Var7.name();
                                str2 = (String) dm3Var.b();
                                Log.d(str, str2);
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 10:
                            se8 se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w("[Purchases] - " + se8Var8.name(), (String) dm3Var.b());
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 11:
                            se8 se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w("[Purchases] - " + se8Var9.name(), (String) dm3Var.b());
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w("[Purchases] - " + se8Var10.name(), (String) dm3Var.b());
                            }
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) dm3Var.b());
                            it6Var.b(str3);
                            it6Var.a.d(str3);
                            it6Var.f.h();
                            break;
                        default:
                            throw new wv2();
                    }
                }
                fy1 fy1Var = (fy1) this.u;
                woi woiVar = woi.a;
                dbg.m0(fy1Var, woiVar);
                return woiVar;
            case 2:
                a6a a6aVar = (a6a) this.t;
                qrc qrcVar = (qrc) this.u;
                String str5 = qrcVar.c;
                String str6 = qrcVar.c;
                boolean z = qrcVar.l;
                rh9.a(a6aVar, str6, z ? wh9.t : wh9.u, qrcVar.d, z, qrcVar.e, qrcVar.f, qrcVar.g, null, qrcVar.h, null, null, null, null, null, null, qrcVar.i, null, null, true, 228992);
                if (qrcVar.l) {
                    ut5Var = (ut5) this.v;
                    bool = Boolean.TRUE;
                } else {
                    ut5Var = (ut5) this.w;
                    bool = null;
                }
                ut5Var.p(str5, bool);
                return woi.a;
            default:
                ((et5) this.t).b();
                l8g l8gVar = (l8g) this.u;
                a6a a6aVar2 = (a6a) this.v;
                fed fedVar = (fed) this.w;
                String str7 = fedVar.a;
                String str8 = fedVar.b;
                if (str8 == null) {
                    str8 = "";
                }
                h9g.p(l8gVar, a6aVar2, str7, str8, fedVar.c, false, true, (256 & 64) != 0 ? null : null, fedVar.e, null);
                return woi.a;
        }
    }
}
