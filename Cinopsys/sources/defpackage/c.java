package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final xt1 a;
    public static final xt1 b;
    public static final xt1 c;
    public static final xt1 d;
    public static final xt1 e;

    static {
        xt1 xt1Var = xt1.v;
        a = pp6.m("/");
        b = pp6.m("\\");
        c = pp6.m("/\\");
        d = pp6.m(".");
        e = pp6.m("..");
    }

    public static final p6b a(p6b p6bVar, p6b p6bVar2, boolean z) {
        p6bVar2.getClass();
        if (c(p6bVar2) != -1 || p6bVar2.f() != null) {
            return p6bVar2;
        }
        xt1 xt1VarB = b(p6bVar);
        if (xt1VarB == null && (xt1VarB = b(p6bVar2)) == null) {
            xt1VarB = f(p6b.t);
        }
        dp1 dp1Var = new dp1();
        dp1Var.h0(p6bVar.q);
        if (dp1Var.t > 0) {
            dp1Var.h0(xt1VarB);
        }
        dp1Var.h0(p6bVar2.q);
        return d(dp1Var, z);
    }

    public static final xt1 b(p6b p6bVar) {
        xt1 xt1Var = p6bVar.q;
        xt1 xt1Var2 = a;
        if (xt1.g(xt1Var, xt1Var2) != -1) {
            return xt1Var2;
        }
        xt1 xt1Var3 = p6bVar.q;
        xt1 xt1Var4 = b;
        if (xt1.g(xt1Var3, xt1Var4) != -1) {
            return xt1Var4;
        }
        return null;
    }

    public static final int c(p6b p6bVar) {
        xt1 xt1Var = p6bVar.q;
        if (xt1Var.d() != 0) {
            if (xt1Var.i(0) != 47) {
                if (xt1Var.i(0) == 92) {
                    if (xt1Var.d() > 2 && xt1Var.i(1) == 92) {
                        xt1 xt1Var2 = b;
                        xt1Var2.getClass();
                        int iF = xt1Var.f(2, xt1Var2.q);
                        return iF == -1 ? xt1Var.d() : iF;
                    }
                } else if (xt1Var.d() > 2 && xt1Var.i(1) == 58 && xt1Var.i(2) == 92) {
                    char cI = (char) xt1Var.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0113  */
    /* JADX WARN: Code duplicated, block: B:82:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a A[EDGE_INSN: B:92:0x010a->B:75:0x010a BREAK  A[LOOP:1: B:48:0x00a6->B:106:0x00a6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8 A[SYNTHETIC] */
    public static final p6b d(dp1 dp1Var, boolean z) throws EOFException {
        xt1 xt1Var;
        long j;
        char cM;
        boolean z2;
        ArrayList arrayList;
        boolean zT;
        xt1 xt1Var2;
        int size;
        int i;
        long jR;
        xt1 xt1VarY;
        xt1 xt1Var3;
        dp1 dp1Var2 = new dp1();
        xt1 xt1VarE = null;
        int i2 = 0;
        while (true) {
            if (!dp1Var.n(0L, a)) {
                xt1Var = b;
                if (!dp1Var.n(0L, xt1Var)) {
                    break;
                }
            }
            byte b2 = dp1Var.readByte();
            if (xt1VarE == null) {
                xt1VarE = e(b2);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && e77.i(xt1VarE, xt1Var);
        xt1 xt1Var4 = c;
        if (z3) {
            xt1VarE.getClass();
            dp1Var2.h0(xt1VarE);
            dp1Var2.h0(xt1VarE);
        } else {
            if (i2 <= 0) {
                long jR2 = dp1Var.r(xt1Var4);
                if (xt1VarE == null) {
                    xt1VarE = jR2 == -1 ? f(p6b.t) : e(dp1Var.m(jR2));
                }
                if (e77.i(xt1VarE, xt1Var) && dp1Var.t >= 2) {
                    j = -1;
                    if (dp1Var.m(1L) == 58 && (('a' <= (cM = (char) dp1Var.m(0L)) && cM < '{') || ('A' <= cM && cM < '['))) {
                        if (jR2 == 2) {
                            dp1Var2.V(dp1Var, 3L);
                        } else {
                            dp1Var2.V(dp1Var, 2L);
                        }
                    }
                }
                if (dp1Var2.t > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zT = dp1Var.t();
                    xt1Var2 = d;
                    if (!zT) {
                        break;
                    }
                    jR = dp1Var.r(xt1Var4);
                    if (jR == j) {
                        xt1VarY = dp1Var.y(dp1Var.t);
                    } else {
                        xt1VarY = dp1Var.y(jR);
                        dp1Var.readByte();
                    }
                    xt1Var3 = e;
                    if (e77.i(xt1VarY, xt1Var3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || e77.i(ql2.S0(arrayList), xt1Var3)))) {
                                arrayList.add(xt1VarY);
                            } else if (!z3 || arrayList.size() != 1) {
                                vl2.B0(arrayList);
                            }
                        }
                    } else if (e77.i(xt1VarY, xt1Var2) && !e77.i(xt1VarY, xt1.v)) {
                        arrayList.add(xt1VarY);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        dp1Var2.h0(xt1VarE);
                    }
                    dp1Var2.h0((xt1) arrayList.get(i));
                }
                if (dp1Var2.t == 0) {
                    dp1Var2.h0(xt1Var2);
                }
                return new p6b(dp1Var2.y(dp1Var2.t));
            }
            xt1VarE.getClass();
            dp1Var2.h0(xt1VarE);
        }
        j = -1;
        if (dp1Var2.t > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zT = dp1Var.t();
            xt1Var2 = d;
            if (!zT) {
                break;
                break;
            }
            jR = dp1Var.r(xt1Var4);
            if (jR == j) {
                xt1VarY = dp1Var.y(dp1Var.t);
            } else {
                xt1VarY = dp1Var.y(jR);
                dp1Var.readByte();
            }
            xt1Var3 = e;
            if (e77.i(xt1VarY, xt1Var3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(xt1VarY);
            } else if (e77.i(xt1VarY, xt1Var2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                dp1Var2.h0(xt1VarE);
            }
            dp1Var2.h0((xt1) arrayList.get(i));
        }
        if (dp1Var2.t == 0) {
            dp1Var2.h0(xt1Var2);
        }
        return new p6b(dp1Var2.y(dp1Var2.t));
    }

    public static final xt1 e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        ds.i(bjb.C(b2, "not a directory separator: "));
        return null;
    }

    public static final xt1 f(String str) {
        if (e77.i(str, "/")) {
            return a;
        }
        if (e77.i(str, "\\")) {
            return b;
        }
        ds.i(bjb.p("not a directory separator: ", str));
        return null;
    }
}
