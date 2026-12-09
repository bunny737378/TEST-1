package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class am3 {
    public final u54 a;
    public final vv0 b;
    public final lb5 c;
    public final gy0 d;
    public final ty2 e;
    public final m64 f;
    public final boolean g;
    public final Handler h;

    public am3(u54 u54Var, vv0 vv0Var, lb5 lb5Var, gy0 gy0Var, ty2 ty2Var, m64 m64Var, boolean z) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.a = u54Var;
        this.b = vv0Var;
        this.c = lb5Var;
        this.d = gy0Var;
        this.e = ty2Var;
        this.f = m64Var;
        this.g = z;
        this.h = handler;
    }

    public final void a(et5 et5Var) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = this.h;
        if (e77.i(threadCurrentThread, handler.getLooper().getThread())) {
            et5Var.b();
        } else {
            handler.post(new qs(et5Var, (byte) 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0187  */
    /* JADX WARN: Code duplicated, block: B:50:0x0195  */
    /* JADX WARN: Code duplicated, block: B:52:0x0199  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0209  */
    /* JADX WARN: Code duplicated, block: B:65:0x0213  */
    /* JADX WARN: Code duplicated, block: B:67:0x0227  */
    /* JADX WARN: Code duplicated, block: B:69:0x0231  */
    /* JADX WARN: Code duplicated, block: B:70:0x0241  */
    /* JADX WARN: Code duplicated, block: B:72:0x024b  */
    /* JADX WARN: Code duplicated, block: B:73:0x025f  */
    /* JADX WARN: Code duplicated, block: B:74:0x026a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0274  */
    /* JADX WARN: Code duplicated, block: B:77:0x0284  */
    /* JADX WARN: Code duplicated, block: B:79:0x028e  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:83:0x02be  */
    /* JADX WARN: Code duplicated, block: B:84:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d2  */
    public final void b(String str, boolean z, boolean z2, vl3 vl3Var) {
        String strL;
        String str2;
        zl3 zl3Var;
        se8 se8Var;
        String strL2;
        String str3;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        pl3 pl3VarL = (pl3) this.c.y;
        u54 u54Var = this.a;
        if (pl3VarL == null) {
            pl3VarL = u54Var.l(str);
        }
        ty2 ty2Var = this.e;
        if (pl3VarL == null) {
            qe8 qe8Var = qe8.DEBUG;
            ec ecVar = new ec(qe8Var, (byte) 13);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var11 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var11) <= 0) {
                        Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    break;
                case 3:
                    se8 se8Var12 = se8.WARN;
                    if (m23.a.compareTo(se8Var12) <= 0) {
                        Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 4:
                    se8 se8Var13 = se8.INFO;
                    if (m23.a.compareTo(se8Var13) <= 0) {
                        Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 5:
                    se8 se8Var14 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var14) <= 0) {
                        Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    break;
                case 7:
                    se8 se8Var15 = se8.INFO;
                    if (m23.a.compareTo(se8Var15) <= 0) {
                        Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 8:
                    se8 se8Var16 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var16) <= 0) {
                        Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 9:
                    se8 se8Var17 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var17) <= 0) {
                        Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 10:
                    se8 se8Var18 = se8.WARN;
                    if (m23.a.compareTo(se8Var18) <= 0) {
                        Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 11:
                    se8 se8Var19 = se8.WARN;
                    if (m23.a.compareTo(se8Var19) <= 0) {
                        Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var20 = se8.WARN;
                    if (m23.a.compareTo(se8Var20) <= 0) {
                        Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    break;
                default:
                    qp3.c();
                    return;
            }
            ty2Var.n(z2, new wl3(this, str, z, vl3Var));
            return;
        }
        qe8 qe8Var2 = qe8.DEBUG;
        ec ecVar2 = new ec(qe8Var2, (byte) 12);
        int[] iArr = ye8.a;
        switch (iArr[qe8Var2.ordinal()]) {
            case 1:
                se8 se8Var21 = se8.DEBUG;
                if (m23.a.compareTo(se8Var21) <= 0) {
                    strL = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar2.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 3:
                se8 se8Var22 = se8.WARN;
                if (m23.a.compareTo(se8Var22) <= 0) {
                    Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) ecVar2.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 4:
                se8 se8Var23 = se8.INFO;
                if (m23.a.compareTo(se8Var23) <= 0) {
                    Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) ecVar2.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 5:
                se8 se8Var24 = se8.DEBUG;
                if (m23.a.compareTo(se8Var24) <= 0) {
                    strL = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar2.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 7:
                se8 se8Var25 = se8.INFO;
                if (m23.a.compareTo(se8Var25) <= 0) {
                    Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) ecVar2.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 8:
                se8 se8Var26 = se8.DEBUG;
                if (m23.a.compareTo(se8Var26) <= 0) {
                    strL = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar2.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 9:
                se8 se8Var27 = se8.DEBUG;
                if (m23.a.compareTo(se8Var27) <= 0) {
                    strL = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar2.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 10:
                se8 se8Var28 = se8.WARN;
                if (m23.a.compareTo(se8Var28) <= 0) {
                    Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) ecVar2.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 11:
                se8 se8Var29 = se8.WARN;
                if (m23.a.compareTo(se8Var29) <= 0) {
                    Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) ecVar2.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var30 = se8.WARN;
                if (m23.a.compareTo(se8Var30) <= 0) {
                    Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) ecVar2.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar2.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 0));
                if (u54Var.s(str, z)) {
                    zl3Var = new zl3(qe8Var2, z, (byte) 0);
                    switch (iArr[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str3 = (String) zl3Var.b();
                                Log.d(strL2, str3);
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                            }
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                            ty2Var.n(z2, new wl3(this, str, z, null));
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                break;
            default:
                qp3.c();
                break;
        }
    }

    public final void c(gt5 gt5Var, String str, boolean z) throws Throwable {
        Throwable th;
        v11 v11Var;
        this.a.w(str);
        vv0 vv0Var = this.b;
        yh1 yh1Var = new yh1((byte) 1, gt5Var, (Object) this, (Object) str);
        sl3 sl3Var = new sl3(this, str, gt5Var, (byte) 0);
        str.getClass();
        jq4 jq4Var = new jq4(str);
        String strF = jq4Var.f((3 & 1) == 0);
        synchronized (vv0Var) {
            try {
                if (vv0Var.h.isEmpty()) {
                    try {
                        v11Var = new v11(bn1.N(strF), z);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    v11Var = new v11(ql2.g1(bn1.N(strF), String.valueOf(vv0Var.g.size())), z);
                }
                v11 v11Var2 = v11Var;
                vv0 vv0Var2 = vv0Var;
                qv0 qv0Var = new qv0(vv0Var2, jq4Var, str, v11Var2, (byte) 0);
                synchronized (vv0Var2) {
                    try {
                        lz3.Companion.getClass();
                        try {
                            vv0Var2.a(vv0Var2.g, qv0Var, vv0Var2.b, v11Var2, new k3b(yh1Var, sl3Var), z ? lz3.DEFAULT : lz3.NONE);
                        } catch (Throwable th3) {
                            th = th3;
                            vv0Var2 = vv0Var2;
                            Throwable th4 = th;
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    public final void d(String str, ou1 ou1Var, boolean z, boolean z2, boolean z3, xzc xzcVar) {
        String strL;
        String str2;
        m64 m64Var;
        str.getClass();
        ou1Var.getClass();
        if (this.g) {
            a(new bf0(xzcVar, (byte) 9));
        }
        se8 se8Var = se8.DEBUG;
        se8 se8Var2 = m23.a;
        if (se8Var2.compareTo(se8Var) <= 0) {
            Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), String.format("Retrieving customer info with policy: %s", Arrays.copyOf(new Object[]{ou1Var}, 1)));
        }
        if (z3 && (m64Var = this.f) != null) {
            m64Var.c(e64.GET_CUSTOMER_INFO_STARTED, np4.q);
        }
        vl3 vl3Var = new vl3(this, z3, new Date(), ou1Var, xzcVar);
        int i = yl3.a[ou1Var.ordinal()];
        u54 u54Var = this.a;
        if (i != 1) {
            ty2 ty2Var = this.e;
            if (i == 2) {
                ty2Var.n(z2, new wl3(this, str, z, vl3Var));
                return;
            }
            if (i == 3) {
                b(str, z, z2, vl3Var);
                return;
            }
            if (i != 4) {
                qp3.c();
                return;
            } else if (u54Var.s(str, z)) {
                ty2Var.n(z2, new wl3(this, str, z, vl3Var));
                return;
            } else {
                b(str, z, z2, vl3Var);
                return;
            }
        }
        pl3 pl3VarL = (pl3) this.c.y;
        if (pl3VarL == null) {
            pl3VarL = u54Var.l(str);
        }
        byte b = 11;
        if (pl3VarL == null) {
            ujc ujcVar = new ujc(wjc.CustomerInfoError, "Requested a cached CustomerInfo but it's not available.");
            ayc.w(ujcVar);
            a(new m12(vl3Var, ujcVar, b));
            return;
        }
        qe8 qe8Var = qe8.DEBUG;
        ec ecVar = new ec(qe8Var, b);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                if (se8Var2.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 3:
                se8 se8Var3 = se8.WARN;
                if (se8Var2.compareTo(se8Var3) <= 0) {
                    Log.w(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 4:
                se8 se8Var4 = se8.INFO;
                if (se8Var2.compareTo(se8Var4) <= 0) {
                    Log.i(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 5:
                if (se8Var2.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (se8Var2.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 8:
                if (se8Var2.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 9:
                if (se8Var2.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ecVar.b();
                    Log.d(strL, str2);
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 10:
                se8 se8Var6 = se8.WARN;
                if (se8Var2.compareTo(se8Var6) <= 0) {
                    Log.w(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 11:
                se8 se8Var7 = se8.WARN;
                if (se8Var2.compareTo(se8Var7) <= 0) {
                    Log.w(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var8 = se8.WARN;
                if (se8Var2.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                a(new xl3(vl3Var, pl3VarL, (byte) 1));
                break;
            default:
                qp3.c();
                break;
        }
    }
}
