package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class zg1 {
    public final ati a;
    public final gt5 b;
    public final ut5 c;
    public int d;
    public long e = ah1.a;

    public zg1(ati atiVar, gt5 gt5Var, ut5 ut5Var) {
        this.a = atiVar;
        this.b = gt5Var;
        this.c = ut5Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x031f  */
    /* JADX WARN: Code duplicated, block: B:95:0x030e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0311  */
    /* JADX WARN: Code duplicated, block: B:99:0x031b  */
    public static void e(zg1 zg1Var, ih1 ih1Var, Object obj, gt5 gt5Var, int i) {
        int i2;
        String strL;
        String str;
        long j;
        String strL2;
        String str2;
        un unVar = new un(zg1Var, (byte) 6);
        if ((i & 8) != 0) {
            gt5Var = new un(zg1Var, (byte) 7);
        }
        zg1Var.getClass();
        ih1Var.getClass();
        u6e u6eVarQ = dbg.Q(ih1Var.a);
        if (u6eVarQ.equals(gh1.o)) {
            zg1Var.e = ah1.a;
            unVar.j(obj);
        }
        if (u6eVarQ.equals(gh1.p)) {
            qe8 qe8Var = qe8.GOOGLE_ERROR;
            ec ecVar = new ec(qe8Var, (byte) 4);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                        str2 = (String) ecVar.b();
                        Log.d(strL2, str2);
                    }
                    g(zg1Var);
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    g(zg1Var);
                    break;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    g(zg1Var);
                    break;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    g(zg1Var);
                    break;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                        str2 = (String) ecVar.b();
                        Log.d(strL2, str2);
                    }
                    g(zg1Var);
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    g(zg1Var);
                    break;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    g(zg1Var);
                    break;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                        str2 = (String) ecVar.b();
                        Log.d(strL2, str2);
                    }
                    g(zg1Var);
                    break;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                        str2 = (String) ecVar.b();
                        Log.d(strL2, str2);
                    }
                    g(zg1Var);
                    break;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    g(zg1Var);
                    break;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    g(zg1Var);
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    g(zg1Var);
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
                    if (m23.a.compareTo(se8Var10) <= 0) {
                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                    }
                    g(zg1Var);
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                    g(zg1Var);
                    break;
                default:
                    qp3.c();
                    break;
            }
        }
        byte b = 3;
        if (!u6eVarQ.equals(gh1.q)) {
            if (!u6eVarQ.equals(gh1.n) && !u6eVarQ.equals(gh1.i)) {
                gt5Var.j(ih1Var);
                return;
            }
            if (zg1Var.b() && uk4.c(zg1Var.e, ah1.b) < 0) {
                zg1Var.f();
                return;
            } else if (zg1Var.b() || (i2 = zg1Var.d) >= 3) {
                gt5Var.j(ih1Var);
                return;
            } else {
                zg1Var.d = i2 + 1;
                zg1Var.a();
                return;
            }
        }
        qe8 qe8Var2 = qe8.GOOGLE_WARNING;
        zh zhVar = new zh(qe8Var2, zg1Var, b);
        switch (ye8.a[qe8Var2.ordinal()]) {
            case 1:
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 3:
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 4:
                se8 se8Var13 = se8.INFO;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 5:
                se8 se8Var14 = se8.DEBUG;
                if (m23.a.compareTo(se8Var14) <= 0) {
                    strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 7:
                se8 se8Var15 = se8.INFO;
                if (m23.a.compareTo(se8Var15) <= 0) {
                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 8:
                se8 se8Var16 = se8.DEBUG;
                if (m23.a.compareTo(se8Var16) <= 0) {
                    strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 9:
                se8 se8Var17 = se8.DEBUG;
                if (m23.a.compareTo(se8Var17) <= 0) {
                    strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 10:
                se8 se8Var18 = se8.WARN;
                if (m23.a.compareTo(se8Var18) <= 0) {
                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 11:
                se8 se8Var19 = se8.WARN;
                if (m23.a.compareTo(se8Var19) <= 0) {
                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var20 = se8.WARN;
                if (m23.a.compareTo(se8Var20) <= 0) {
                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                if (zg1Var.a.a()) {
                    j = ah1.b;
                } else {
                    j = ah1.c;
                }
                if (uk4.c(zg1Var.e, j) < 0) {
                    gt5Var.j(ih1Var);
                } else {
                    zg1Var.f();
                }
                break;
            default:
                qp3.c();
                break;
        }
    }

    public static void g(zg1 zg1Var) {
        zg1Var.c.p(0L, new d2(zg1Var, (byte) 3));
    }

    public abstract void a();

    public boolean b() {
        return false;
    }

    public String c() {
        return "Error receiving purchase history";
    }

    public abstract void d(Object obj);

    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    public final void f() {
        long j = this.e;
        long jS = uk4.v;
        long j2 = uk4.u;
        if (uk4.g(j)) {
            jS = j;
        } else {
            long j3 = j >> 1;
            long j4 = j3 << 1;
            if ((((int) j) & 1) == 0) {
                if (-2147483647L <= j3 && j3 < 2147483648L) {
                    jS = bki.t(j4);
                } else if (j4 / 2 == j3) {
                    jS = (-4611686018426999999L > j4 || j4 >= 4611686018427000000L) ? bki.s(j4 / 1000000) : bki.t(j4);
                } else {
                    long j5 = j3 / 1000000;
                    long j6 = j5 << 1;
                    long j7 = (((j3 - (j5 * 1000000)) << 1) / 1000000) + j6;
                    if (j6 / 2 == j5 && (j7 ^ j6) >= 0) {
                        jS = bki.s(zsk.w(j7, new gg8(-4611686018427387903L, 4611686018427387903L)));
                    } else if (Long.signum(j3) > 0) {
                        jS = j2;
                    }
                }
            } else if (j4 / 2 == j3) {
                jS = bki.s(zsk.w(j4, new gg8(-4611686018427387903L, 4611686018427387903L)));
            } else if (Long.signum(j3) > 0) {
                jS = j2;
            }
        }
        long j8 = ah1.b;
        if (uk4.c(jS, j8) >= 0) {
            jS = j8;
        }
        this.e = jS;
        this.c.p(Long.valueOf(uk4.d(j)), new d2(this, (byte) 3));
    }
}
