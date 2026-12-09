package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class it6 {
    public static final z1d j = new z1d("^\\$RCAnonymousID:([a-f0-9]{32})$");
    public static final ujc k = new ujc(wjc.OperationAlreadyInProgressError, "The current user changed while this request was in flight; its result was discarded");
    public final u54 a;
    public final y9e b;
    public final pla c;
    public final g4d d;
    public final vv0 e;
    public final lb5 f;
    public final sc4 g;
    public final iph h;
    public final boolean i;

    public it6(k90 k90Var, u54 u54Var, y9e y9eVar, fsc fscVar, pla plaVar, g4d g4dVar, vv0 vv0Var, lb5 lb5Var, sc4 sc4Var, p26 p26Var, iph iphVar, dvg dvgVar, boolean z) {
        this.a = u54Var;
        this.b = y9eVar;
        this.c = plaVar;
        this.d = g4dVar;
        this.e = vv0Var;
        this.f = lb5Var;
        this.g = sc4Var;
        this.h = iphVar;
        this.i = z;
    }

    public static String e() {
        String strL;
        String str;
        String string = UUID.randomUUID().toString();
        string.getClass();
        String lowerCase = string.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strB0 = edg.B0(lowerCase, "-", "", false);
        qe8 qe8Var = qe8.USER;
        ec ecVar = new ec(qe8Var, (byte) 21);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return "$RCAnonymousID:".concat(strB0);
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return "$RCAnonymousID:".concat(strB0);
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return "$RCAnonymousID:".concat(strB0);
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return "$RCAnonymousID:".concat(strB0);
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return "$RCAnonymousID:".concat(strB0);
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return "$RCAnonymousID:".concat(strB0);
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return "$RCAnonymousID:".concat(strB0);
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return "$RCAnonymousID:".concat(strB0);
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                return "$RCAnonymousID:".concat(strB0);
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return "$RCAnonymousID:".concat(strB0);
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return "$RCAnonymousID:".concat(strB0);
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return "$RCAnonymousID:".concat(strB0);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return "$RCAnonymousID:".concat(strB0);
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return "$RCAnonymousID:".concat(strB0);
            default:
                qp3.c();
                return null;
        }
    }

    public final Object a(String str, l6 l6Var) throws Throwable {
        vv0 vv0Var;
        String strF = f();
        fy1 fy1Var = new fy1(1, ayc.J(l6Var));
        fy1Var.w();
        vv0 vv0Var2 = this.e;
        yf0 yf0Var = new yf0(this, fy1Var, strF, str, (byte) 1);
        ek1 ek1Var = new ek1(fy1Var, (byte) 3);
        List listM0 = ze0.M0(new String[]{str, strF});
        pv0 pv0Var = new pv0(str, strF, vv0Var2, listM0);
        synchronized (vv0Var2) {
            try {
                vv0Var = vv0Var2;
                try {
                    vv0Var.b(vv0Var2.j, pv0Var, vv0Var2.b, listM0, new k3b(yf0Var, ek1Var), lz3.NONE);
                    Object objT = fy1Var.t();
                    return objT == jc3.q ? objT : woi.a;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                vv0Var = vv0Var2;
            }
        }
    }

    public final void b(String str) {
        g4d g4dVar = this.d;
        ick.z(g4dVar.e.i());
        synchronized (g4dVar.o) {
            g4dVar.n.incrementAndGet();
            g4dVar.s = str;
            g4dVar.m.set(false);
            g4dVar.p = null;
            g4dVar.q = null;
            sv2 sv2Var = g4dVar.t;
            if (sv2Var != null) {
                sv2Var.g0(woi.a);
            }
            g4dVar.t = null;
            g4dVar.b.b();
            g4dVar.c.c();
            wx3 wx3Var = g4dVar.h;
            synchronized (wx3Var.c) {
                wx3Var.c(null);
            }
            int iIncrementAndGet = g4dVar.u.incrementAndGet();
            Iterator it = g4dVar.v.iterator();
            while (it.hasNext()) {
                ((l3d) it.next()).b(iIncrementAndGet);
            }
        }
        pla plaVar = this.c;
        synchronized (plaVar) {
            plaVar.h++;
            u93 u93Var = plaVar.e;
            u93Var.a = null;
            u93Var.b = null;
            plaVar.i = null;
            plaVar.a.e();
            b13 b13Var = plaVar.b;
            String strB = plaVar.b();
            strB.getClass();
            b13Var.c(strB).delete();
            plaVar.g = null;
        }
    }

    /* JADX WARN: Switch 'out' block B:134:0x060a for B:53:0x0267 already processed. Defaulting to fallback option. */
    public final synchronized void c(String str) {
        String str2;
        String str3;
        String strK = str;
        synchronized (this) {
            byte b = 1;
            if (this.i) {
                qe8 qe8Var = qe8.USER;
                ec ecVar = new ec(qe8Var, (byte) 18);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            str2 = "[Purchases] - " + se8Var.name();
                            str3 = (String) ecVar.b();
                            Log.d(str2, str3);
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) ecVar.b());
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) ecVar.b());
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            str2 = "[Purchases] - " + se8Var4.name();
                            str3 = (String) ecVar.b();
                            Log.d(str2, str3);
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) ecVar.b());
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            str2 = "[Purchases] - " + se8Var6.name();
                            str3 = (String) ecVar.b();
                            Log.d(str2, str3);
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            str2 = "[Purchases] - " + se8Var7.name();
                            str3 = (String) ecVar.b();
                            Log.d(str2, str3);
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) ecVar.b());
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) ecVar.b());
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) ecVar.b());
                        }
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        strK = "$RC_PREVIEW_MODE_USER";
                        break;
                    default:
                        throw new wv2();
                }
            } else if (strK == null) {
                strK = this.a.k();
                if (strK == null && (strK = this.a.n()) == null) {
                    strK = e();
                }
            } else if (xcg.X0(strK)) {
                if (xcg.X0(strK)) {
                    qe8 qe8Var2 = qe8.WARNING;
                    ec ecVar2 = new ec(qe8Var2, (byte) 19);
                    switch (ye8.a[qe8Var2.ordinal()]) {
                        case 1:
                            se8 se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d("[Purchases] - " + se8Var11.name(), (String) ecVar2.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                            break;
                        case 3:
                            se8 se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w("[Purchases] - " + se8Var12.name(), (String) ecVar2.b());
                            }
                            break;
                        case 4:
                            se8 se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i("[Purchases] - " + se8Var13.name(), (String) ecVar2.b());
                            }
                            break;
                        case 5:
                            se8 se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d("[Purchases] - " + se8Var14.name(), (String) ecVar2.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                            break;
                        case 7:
                            se8 se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i("[Purchases] - " + se8Var15.name(), (String) ecVar2.b());
                            }
                            break;
                        case 8:
                            se8 se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d("[Purchases] - " + se8Var16.name(), (String) ecVar2.b());
                            }
                            break;
                        case 9:
                            se8 se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d("[Purchases] - " + se8Var17.name(), (String) ecVar2.b());
                            }
                            break;
                        case 10:
                            se8 se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w("[Purchases] - " + se8Var18.name(), (String) ecVar2.b());
                            }
                            break;
                        case 11:
                            se8 se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w("[Purchases] - " + se8Var19.name(), (String) ecVar2.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w("[Purchases] - " + se8Var20.name(), (String) ecVar2.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                            break;
                        default:
                            throw new wv2();
                    }
                }
                strK = this.a.k();
                if (strK == null) {
                    strK = e();
                }
            } else {
                String strK2 = this.a.k();
                if (strK2 == null) {
                    strK2 = this.a.n();
                }
                if (strK2 != null && !e77.i(strK, strK2)) {
                    qe8 qe8Var3 = qe8.WARNING;
                    ec ecVar3 = new ec(qe8Var3, (byte) 20);
                    switch (ye8.a[qe8Var3.ordinal()]) {
                        case 1:
                            se8 se8Var21 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var21) <= 0) {
                                Log.d("[Purchases] - " + se8Var21.name(), (String) ecVar3.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                            break;
                        case 3:
                            se8 se8Var22 = se8.WARN;
                            if (m23.a.compareTo(se8Var22) <= 0) {
                                Log.w("[Purchases] - " + se8Var22.name(), (String) ecVar3.b());
                            }
                            break;
                        case 4:
                            se8 se8Var23 = se8.INFO;
                            if (m23.a.compareTo(se8Var23) <= 0) {
                                Log.i("[Purchases] - " + se8Var23.name(), (String) ecVar3.b());
                            }
                            break;
                        case 5:
                            se8 se8Var24 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var24) <= 0) {
                                Log.d("[Purchases] - " + se8Var24.name(), (String) ecVar3.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                            break;
                        case 7:
                            se8 se8Var25 = se8.INFO;
                            if (m23.a.compareTo(se8Var25) <= 0) {
                                Log.i("[Purchases] - " + se8Var25.name(), (String) ecVar3.b());
                            }
                            break;
                        case 8:
                            se8 se8Var26 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var26) <= 0) {
                                Log.d("[Purchases] - " + se8Var26.name(), (String) ecVar3.b());
                            }
                            break;
                        case 9:
                            se8 se8Var27 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var27) <= 0) {
                                Log.d("[Purchases] - " + se8Var27.name(), (String) ecVar3.b());
                            }
                            break;
                        case 10:
                            se8 se8Var28 = se8.WARN;
                            if (m23.a.compareTo(se8Var28) <= 0) {
                                Log.w("[Purchases] - " + se8Var28.name(), (String) ecVar3.b());
                            }
                            break;
                        case 11:
                            se8 se8Var29 = se8.WARN;
                            if (m23.a.compareTo(se8Var29) <= 0) {
                                Log.w("[Purchases] - " + se8Var29.name(), (String) ecVar3.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var30 = se8.WARN;
                            if (m23.a.compareTo(se8Var30) <= 0) {
                                Log.w("[Purchases] - " + se8Var30.name(), (String) ecVar3.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar3.b());
                            break;
                        default:
                            throw new wv2();
                    }
                }
            }
            qe8 qe8Var4 = qe8.USER;
            ii1 ii1Var = new ii1(qe8Var4, strK, b);
            switch (ye8.a[qe8Var4.ordinal()]) {
                case 1:
                    se8 se8Var31 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var31) <= 0) {
                        Log.d("[Purchases] - " + se8Var31.name(), (String) ii1Var.b());
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                    break;
                case 3:
                    se8 se8Var32 = se8.WARN;
                    if (m23.a.compareTo(se8Var32) <= 0) {
                        Log.w("[Purchases] - " + se8Var32.name(), (String) ii1Var.b());
                    }
                    break;
                case 4:
                    se8 se8Var33 = se8.INFO;
                    if (m23.a.compareTo(se8Var33) <= 0) {
                        Log.i("[Purchases] - " + se8Var33.name(), (String) ii1Var.b());
                    }
                    break;
                case 5:
                    se8 se8Var34 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var34) <= 0) {
                        Log.d("[Purchases] - " + se8Var34.name(), (String) ii1Var.b());
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                    break;
                case 7:
                    se8 se8Var35 = se8.INFO;
                    if (m23.a.compareTo(se8Var35) <= 0) {
                        Log.i("[Purchases] - " + se8Var35.name(), (String) ii1Var.b());
                    }
                    break;
                case 8:
                    se8 se8Var36 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var36) <= 0) {
                        Log.d("[Purchases] - " + se8Var36.name(), (String) ii1Var.b());
                    }
                    break;
                case 9:
                    se8 se8Var37 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var37) <= 0) {
                        Log.d("[Purchases] - " + se8Var37.name(), (String) ii1Var.b());
                    }
                    break;
                case 10:
                    se8 se8Var38 = se8.WARN;
                    if (m23.a.compareTo(se8Var38) <= 0) {
                        Log.w("[Purchases] - " + se8Var38.name(), (String) ii1Var.b());
                    }
                    break;
                case 11:
                    se8 se8Var39 = se8.WARN;
                    if (m23.a.compareTo(se8Var39) <= 0) {
                        Log.w("[Purchases] - " + se8Var39.name(), (String) ii1Var.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var40 = se8.WARN;
                    if (m23.a.compareTo(se8Var40) <= 0) {
                        Log.w("[Purchases] - " + se8Var40.name(), (String) ii1Var.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                    break;
                default:
                    throw new wv2();
            }
            SharedPreferences.Editor editorX = this.a.x();
            this.a.b(strK, editorX);
            this.b.b(strK, editorX);
            g(strK);
            editorX.apply();
            d(new bf0(this, (byte) 22));
        }
    }

    public final synchronized void d(bf0 bf0Var) {
        this.g.a(new n0(bf0Var, (byte) 8), lz3.NONE);
    }

    public final String f() {
        String strK = this.a.k();
        return strK == null ? "" : strK;
    }

    public final void g(String str) {
        pl3 pl3VarL;
        vv0 vv0Var = this.e;
        tq0 tq0Var = vv0Var.d;
        e77 e77Var = (e77) ((y9e) tq0Var.d).t;
        i2f i2fVar = i2f.h;
        if (e77Var.equals(i2fVar) || (pl3VarL = this.a.l(str)) == null || pl3VarL.q.t != yxi.NOT_REQUESTED || ((e77) ((y9e) tq0Var.d).t).equals(i2fVar)) {
            return;
        }
        se8 se8Var = se8.INFO;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.i("[Purchases] - " + se8Var.name(), "Detected unverified cached CustomerInfo but verification is enabled. Invalidating Etag cache.");
        }
        pe8 pe8Var = (pe8) vv0Var.d.b;
        synchronized (pe8Var) {
            ((SharedPreferences) ((zj7) pe8Var.q).getValue()).edit().clear().apply();
            ((b13) pe8Var.t).a();
        }
    }

    public final boolean h(String str) {
        hr6 hr6VarW;
        hr6 hr6VarW2;
        if (j.e(str)) {
            return true;
        }
        String strConcat = "RC-id-".concat(str);
        iph iphVar = this.h;
        String strA = iphVar.a(strConcat);
        ArrayList arrayListA = null;
        if (((strA == null || (hr6VarW2 = dr4.w(strA)) == null) ? null : hr6VarW2.a()) != null) {
            String strA2 = iphVar.a("RC-id-".concat(str));
            if (strA2 != null && (hr6VarW = dr4.w(strA2)) != null) {
                arrayListA = hr6VarW.a();
            }
            if (arrayListA != null && !arrayListA.isEmpty()) {
                if (arrayListA.isEmpty()) {
                    return true;
                }
                int size = arrayListA.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListA.get(i);
                    i++;
                    if (!e77.i((String) obj, lt6.ANONYMOUS.a())) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
