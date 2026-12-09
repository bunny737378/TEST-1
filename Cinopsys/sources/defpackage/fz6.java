package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class fz6 {
    public final odi a;
    public final f7i b;
    public final f1i c;
    public final u68 d;
    public final kfa e;
    public final sci f;
    public final zsg g;
    public final oqc h;
    public final jhh i;
    public final v2j j;
    public final utg k;
    public final wv0 l;
    public final ac3 m;
    public final ef8 n;
    public final n5g o;
    public final v4a p;
    public final n5g q;

    public fz6(odi odiVar, f7i f7iVar, f1i f1iVar, u68 u68Var, kfa kfaVar, sci sciVar, zsg zsgVar, oqc oqcVar, jhh jhhVar, v2j v2jVar, utg utgVar, wv0 wv0Var, ac3 ac3Var) {
        odiVar.getClass();
        f7iVar.getClass();
        f1iVar.getClass();
        u68Var.getClass();
        kfaVar.getClass();
        sciVar.getClass();
        zsgVar.getClass();
        oqcVar.getClass();
        jhhVar.getClass();
        v2jVar.getClass();
        utgVar.getClass();
        wv0Var.getClass();
        ac3Var.getClass();
        this.a = odiVar;
        this.b = f7iVar;
        this.c = f1iVar;
        this.d = u68Var;
        this.e = kfaVar;
        this.f = sciVar;
        this.g = zsgVar;
        this.h = oqcVar;
        this.i = jhhVar;
        this.j = v2jVar;
        this.k = utgVar;
        this.l = wv0Var;
        this.m = ac3Var;
        this.n = new ef8("IncrementalSyncManager");
        n5g n5gVarA = o5g.a(atg.a);
        this.o = n5gVarA;
        this.p = new v4a();
        this.q = n5gVarA;
    }

    public static void a(fz6 fz6Var, String str) {
        fz6Var.o.n(null, new ctg(cng.x, (nlg) null, str, 0, 0, (String) null, 66));
    }

    public static String b(skg skgVar, gng gngVar) {
        return v76.V(skgVar, gngVar.z);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x023a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0245 A[Catch: Exception -> 0x0273, CancellationException -> 0x02db, TryCatch #3 {CancellationException -> 0x02db, blocks: (B:17:0x0055, B:106:0x0241, B:108:0x0245, B:112:0x024c, B:116:0x0254, B:117:0x025a, B:119:0x026d, B:97:0x01e2, B:99:0x01fc, B:101:0x021f, B:103:0x0231), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x024b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0254 A[Catch: Exception -> 0x0273, CancellationException -> 0x02db, TRY_ENTER, TryCatch #3 {CancellationException -> 0x02db, blocks: (B:17:0x0055, B:106:0x0241, B:108:0x0245, B:112:0x024c, B:116:0x0254, B:117:0x025a, B:119:0x026d, B:97:0x01e2, B:99:0x01fc, B:101:0x021f, B:103:0x0231), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x025a A[Catch: Exception -> 0x0273, CancellationException -> 0x02db, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x02db, blocks: (B:17:0x0055, B:106:0x0241, B:108:0x0245, B:112:0x024c, B:116:0x0254, B:117:0x025a, B:119:0x026d, B:97:0x01e2, B:99:0x01fc, B:101:0x021f, B:103:0x0231), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f A[Catch: Exception -> 0x019b, CancellationException -> 0x02dd, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x02dd, blocks: (B:22:0x0084, B:48:0x0107, B:50:0x010b, B:52:0x010f, B:56:0x0126, B:58:0x0131, B:59:0x013a, B:68:0x016a, B:70:0x016e, B:72:0x0195, B:73:0x019a, B:27:0x00ad, B:29:0x00c9, B:31:0x00ce, B:33:0x00d6, B:35:0x00da, B:37:0x00de, B:39:0x00e2, B:41:0x00e5, B:43:0x00ec, B:45:0x00f2), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:68:0x016a A[Catch: Exception -> 0x019b, CancellationException -> 0x02dd, TRY_ENTER, TryCatch #4 {CancellationException -> 0x02dd, blocks: (B:22:0x0084, B:48:0x0107, B:50:0x010b, B:52:0x010f, B:56:0x0126, B:58:0x0131, B:59:0x013a, B:68:0x016a, B:70:0x016e, B:72:0x0195, B:73:0x019a, B:27:0x00ad, B:29:0x00c9, B:31:0x00ce, B:33:0x00d6, B:35:0x00da, B:37:0x00de, B:39:0x00e2, B:41:0x00e5, B:43:0x00ec, B:45:0x00f2), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x016e A[Catch: Exception -> 0x019b, CancellationException -> 0x02dd, TryCatch #4 {CancellationException -> 0x02dd, blocks: (B:22:0x0084, B:48:0x0107, B:50:0x010b, B:52:0x010f, B:56:0x0126, B:58:0x0131, B:59:0x013a, B:68:0x016a, B:70:0x016e, B:72:0x0195, B:73:0x019a, B:27:0x00ad, B:29:0x00c9, B:31:0x00ce, B:33:0x00d6, B:35:0x00da, B:37:0x00de, B:39:0x00e2, B:41:0x00e5, B:43:0x00ec, B:45:0x00f2), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0195 A[Catch: Exception -> 0x019b, CancellationException -> 0x02dd, TryCatch #4 {CancellationException -> 0x02dd, blocks: (B:22:0x0084, B:48:0x0107, B:50:0x010b, B:52:0x010f, B:56:0x0126, B:58:0x0131, B:59:0x013a, B:68:0x016a, B:70:0x016e, B:72:0x0195, B:73:0x019a, B:27:0x00ad, B:29:0x00c9, B:31:0x00ce, B:33:0x00d6, B:35:0x00da, B:37:0x00de, B:39:0x00e2, B:41:0x00e5, B:43:0x00ec, B:45:0x00f2), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x025a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x016e, please report this as an issue */
    /* JADX WARN: Type inference failed for: r10v19, types: [ja3, java.util.List, tp4] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    public final Object c(boolean z, boolean z2, List list, boolean z3, boolean z4, la3 la3Var) {
        bz6 bz6Var;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Set set;
        List list2;
        boolean z9;
        boolean z10;
        boolean z11;
        Set set2;
        boolean z12;
        boolean z13;
        Set set3;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        Throwable th;
        List list3;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        String str;
        Throwable th2;
        boolean z24;
        boolean z25;
        boolean z26;
        n60 n60Var;
        boolean z27;
        boolean z28;
        Set set4;
        boolean z29;
        ?? r10;
        boolean z30;
        Object objT;
        boolean z31;
        int i;
        String str2 = this.n.a;
        if (la3Var instanceof bz6) {
            bz6Var = (bz6) la3Var;
            int i2 = bz6Var.H;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bz6Var.H = i2 - Integer.MIN_VALUE;
            } else {
                bz6Var = new bz6(this, la3Var);
            }
        } else {
            bz6Var = new bz6(this, la3Var);
        }
        Object objT2 = bz6Var.F;
        int i3 = bz6Var.H;
        jc3 jc3Var = jc3.q;
        n5g n5gVar = this.o;
        v2j v2jVar = this.j;
        try {
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        boolean z32 = bz6Var.E;
                        boolean z33 = bz6Var.D;
                        boolean z34 = bz6Var.C;
                        boolean z35 = bz6Var.y;
                        z7 = bz6Var.x;
                        z6 = bz6Var.w;
                        boolean z36 = bz6Var.v;
                        tp4 tp4Var = bz6Var.B;
                        tp4 tp4Var2 = bz6Var.A;
                        list2 = bz6Var.z;
                        try {
                            d26.N(objT2);
                            z8 = z35;
                            z5 = z36;
                            set = tp4Var2;
                            z10 = z33;
                            z11 = z34;
                            z12 = z32;
                            set2 = tp4Var;
                            try {
                                n60Var = (n60) objT2;
                                z26 = z12;
                                try {
                                    if (n60Var instanceof m60) {
                                        int i4 = ((te6) ((m60) n60Var).a).a;
                                        if (((te6) ((m60) n60Var).a).a > 0) {
                                            z27 = true;
                                        } else {
                                            z27 = false;
                                        }
                                        try {
                                            z15 = ((te6) ((m60) n60Var).a).b;
                                            z28 = z27;
                                            try {
                                                set4 = ((te6) ((m60) n60Var).a).c;
                                                try {
                                                    z13 = z7;
                                                    set3 = ((te6) ((m60) n60Var).a).d;
                                                    z14 = z26;
                                                    set = set4;
                                                    z16 = z28;
                                                } catch (Exception e) {
                                                    e = e;
                                                    z11 = z28;
                                                    set = set4;
                                                    z10 = z15;
                                                    z9 = z26;
                                                    leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                                                    list2.add(cng.y);
                                                    Set set5 = set2;
                                                    z13 = z7;
                                                    set3 = set5;
                                                    z14 = z9;
                                                    z15 = z10;
                                                    z16 = z11;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                z9 = z26;
                                                z11 = z28;
                                                z10 = z15;
                                                leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                                                list2.add(cng.y);
                                                Set set6 = set2;
                                                z13 = z7;
                                                set3 = set6;
                                                z14 = z9;
                                                z15 = z10;
                                                z16 = z11;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            boolean z37 = z27;
                                            z9 = z26;
                                            z11 = z37;
                                        }
                                    } else {
                                        if (n60Var instanceof l60) {
                                            throw new wv2();
                                        }
                                        leg.X0(str2, null, "Watch history pull failed (non-fatal): " + ((l60) n60Var).a(), false);
                                        list2.add(cng.y);
                                        Set set7 = set2;
                                        z13 = z7;
                                        set3 = set7;
                                        z14 = z26;
                                        z15 = z10;
                                        z16 = z11;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                z26 = z12;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z8 = z35;
                            z5 = z36;
                            z9 = z32;
                            set = tp4Var2;
                            z10 = z33;
                            z11 = z34;
                            set2 = tp4Var;
                            leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                            list2.add(cng.y);
                            Set set8 = set2;
                            z13 = z7;
                            set3 = set8;
                            z14 = z9;
                            z15 = z10;
                            z16 = z11;
                            Set set9 = set3;
                            str = str2;
                            n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                            xy6 xy6Var = new xy6(this, (byte) 1);
                            bz6Var.z = list2;
                            bz6Var.A = null;
                            bz6Var.B = null;
                            bz6Var.v = z5;
                            bz6Var.w = z6;
                            bz6Var.x = z13;
                            bz6Var.y = z8;
                            bz6Var.C = z16;
                            bz6Var.D = z15;
                            bz6Var.E = z14;
                            bz6Var.H = 2;
                            z24 = z6;
                            try {
                                z5 = z5;
                                z18 = z8;
                                z17 = z24;
                                th2 = null;
                                z25 = true;
                                z19 = false;
                                try {
                                    objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set9, z13, z5, z18, xy6Var, null), bz6Var);
                                    if (objT2 != jc3Var) {
                                        list3 = list2;
                                        z20 = z17;
                                        z21 = z13;
                                        z22 = z5;
                                        z23 = z18;
                                        th = th2;
                                        z1j z1jVar = (z1j) objT2;
                                        if (z16) {
                                            z16 = z25;
                                        } else {
                                            z16 = z25;
                                        }
                                        z29 = z1jVar.b;
                                        i = z1jVar.c;
                                        r10 = th;
                                        if (z29) {
                                            if (i == 0) {
                                                list3.add(cng.z);
                                                r10 = th;
                                            } else {
                                                str2 = str;
                                                leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                                r10 = th;
                                            }
                                        }
                                        if (z16) {
                                            z30 = true;
                                        } else {
                                            z30 = true;
                                        }
                                        bz6Var.z = r10;
                                        bz6Var.A = r10;
                                        bz6Var.B = r10;
                                        bz6Var.v = z22;
                                        bz6Var.w = z20;
                                        bz6Var.x = z21;
                                        bz6Var.y = z23;
                                        bz6Var.C = z16;
                                        bz6Var.D = z15;
                                        bz6Var.E = z29;
                                        bz6Var.H = 3;
                                        objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                        if (objT != jc3Var) {
                                            objT = woi.a;
                                        }
                                        if (objT != jc3Var) {
                                            z31 = z29;
                                            return Boolean.valueOf(z31);
                                        }
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    str2 = str;
                                    th = th2;
                                    list3 = list2;
                                    z20 = z17;
                                    z21 = z13;
                                    z22 = z5;
                                    z23 = z18;
                                    leg.g0(str2, "History reconciliation failed (non-fatal)", e);
                                    list3.add(cng.z);
                                    z29 = true;
                                    r10 = th;
                                    if (z16) {
                                        z30 = true;
                                    } else {
                                        z30 = true;
                                    }
                                    bz6Var.z = r10;
                                    bz6Var.A = r10;
                                    bz6Var.B = r10;
                                    bz6Var.v = z22;
                                    bz6Var.w = z20;
                                    bz6Var.x = z21;
                                    bz6Var.y = z23;
                                    bz6Var.C = z16;
                                    bz6Var.D = z15;
                                    bz6Var.E = z29;
                                    bz6Var.H = 3;
                                    objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                    if (objT != jc3Var) {
                                        objT = woi.a;
                                    }
                                    if (objT != jc3Var) {
                                        z31 = z29;
                                        return Boolean.valueOf(z31);
                                    }
                                    return jc3Var;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                z17 = z24;
                                z18 = z8;
                                z19 = false;
                                th2 = null;
                                str2 = str;
                                th = th2;
                                list3 = list2;
                                z20 = z17;
                                z21 = z13;
                                z22 = z5;
                                z23 = z18;
                                leg.g0(str2, "History reconciliation failed (non-fatal)", e);
                                list3.add(cng.z);
                                z29 = true;
                                r10 = th;
                                if (z16) {
                                    z30 = true;
                                } else {
                                    z30 = true;
                                }
                                bz6Var.z = r10;
                                bz6Var.A = r10;
                                bz6Var.B = r10;
                                bz6Var.v = z22;
                                bz6Var.w = z20;
                                bz6Var.x = z21;
                                bz6Var.y = z23;
                                bz6Var.C = z16;
                                bz6Var.D = z15;
                                bz6Var.E = z29;
                                bz6Var.H = 3;
                                objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                if (objT != jc3Var) {
                                    objT = woi.a;
                                }
                                if (objT != jc3Var) {
                                    z31 = z29;
                                    return Boolean.valueOf(z31);
                                }
                                return jc3Var;
                            }
                            return jc3Var;
                        }
                        try {
                            Set set10 = set3;
                            str = str2;
                            try {
                                n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                                xy6 xy6Var2 = new xy6(this, (byte) 1);
                                bz6Var.z = list2;
                                bz6Var.A = null;
                                bz6Var.B = null;
                                bz6Var.v = z5;
                                bz6Var.w = z6;
                                bz6Var.x = z13;
                                bz6Var.y = z8;
                                bz6Var.C = z16;
                                bz6Var.D = z15;
                                bz6Var.E = z14;
                                bz6Var.H = 2;
                                z24 = z6;
                                z5 = z5;
                                z18 = z8;
                                z17 = z24;
                                th2 = null;
                                z25 = true;
                                z19 = false;
                                objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set10, z13, z5, z18, xy6Var2, null), bz6Var);
                                if (objT2 != jc3Var) {
                                    list3 = list2;
                                    z20 = z17;
                                    z21 = z13;
                                    z22 = z5;
                                    z23 = z18;
                                    th = th2;
                                    z1j z1jVar2 = (z1j) objT2;
                                    if (z16) {
                                        z16 = z25;
                                    } else {
                                        z16 = z25;
                                    }
                                    z29 = z1jVar2.b;
                                    i = z1jVar2.c;
                                    r10 = th;
                                    if (z29) {
                                        if (i == 0) {
                                            list3.add(cng.z);
                                            r10 = th;
                                        } else {
                                            str2 = str;
                                            leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                            r10 = th;
                                        }
                                    }
                                    if (z16) {
                                        z30 = true;
                                    } else {
                                        z30 = true;
                                    }
                                    bz6Var.z = r10;
                                    bz6Var.A = r10;
                                    bz6Var.B = r10;
                                    bz6Var.v = z22;
                                    bz6Var.w = z20;
                                    bz6Var.x = z21;
                                    bz6Var.y = z23;
                                    bz6Var.C = z16;
                                    bz6Var.D = z15;
                                    bz6Var.E = z29;
                                    bz6Var.H = 3;
                                    objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                    if (objT != jc3Var) {
                                        objT = woi.a;
                                    }
                                    if (objT != jc3Var) {
                                        z31 = z29;
                                    }
                                }
                            } catch (Exception e9) {
                                e = e9;
                                z17 = z6;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            z5 = z5;
                            z17 = z6;
                            z18 = z8;
                            z19 = false;
                            th = null;
                        }
                        return jc3Var;
                    }
                    if (i3 == 2) {
                        boolean z38 = bz6Var.D;
                        z16 = bz6Var.C;
                        z23 = bz6Var.y;
                        z21 = bz6Var.x;
                        boolean z39 = bz6Var.w;
                        z22 = bz6Var.v;
                        List list4 = bz6Var.z;
                        try {
                            d26.N(objT2);
                            str = str2;
                            list3 = list4;
                            z25 = true;
                            z15 = z38;
                            z20 = z39;
                            th = null;
                            z19 = false;
                            try {
                                z1j z1jVar3 = (z1j) objT2;
                                if (z16 || z1jVar3.a) {
                                    z16 = z25;
                                } else {
                                    z16 = z19;
                                }
                                z29 = z1jVar3.b;
                                i = z1jVar3.c;
                                r10 = th;
                                if (z29) {
                                    if (i == 0) {
                                        list3.add(cng.z);
                                        r10 = th;
                                    } else {
                                        str2 = str;
                                        try {
                                            leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                            r10 = th;
                                        } catch (Exception e11) {
                                            e = e11;
                                            leg.g0(str2, "History reconciliation failed (non-fatal)", e);
                                            list3.add(cng.z);
                                            z29 = true;
                                            r10 = th;
                                        }
                                    }
                                }
                            } catch (Exception e12) {
                                e = e12;
                                str2 = str;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            list3 = list4;
                            z20 = z39;
                            th = null;
                            z15 = z38;
                            z19 = false;
                            leg.g0(str2, "History reconciliation failed (non-fatal)", e);
                            list3.add(cng.z);
                            z29 = true;
                            r10 = th;
                            if (z16) {
                                z30 = true;
                            } else {
                                z30 = true;
                            }
                            bz6Var.z = r10;
                            bz6Var.A = r10;
                            bz6Var.B = r10;
                            bz6Var.v = z22;
                            bz6Var.w = z20;
                            bz6Var.x = z21;
                            bz6Var.y = z23;
                            bz6Var.C = z16;
                            bz6Var.D = z15;
                            bz6Var.E = z29;
                            bz6Var.H = 3;
                            objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                            if (objT != jc3Var) {
                                objT = woi.a;
                            }
                            if (objT != jc3Var) {
                                z31 = z29;
                                return Boolean.valueOf(z31);
                            }
                            return jc3Var;
                        }
                        if (z16 || z20) {
                            z30 = true;
                        } else {
                            z30 = z19;
                        }
                        bz6Var.z = r10;
                        bz6Var.A = r10;
                        bz6Var.B = r10;
                        bz6Var.v = z22;
                        bz6Var.w = z20;
                        bz6Var.x = z21;
                        bz6Var.y = z23;
                        bz6Var.C = z16;
                        bz6Var.D = z15;
                        bz6Var.E = z29;
                        bz6Var.H = 3;
                        objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                        if (objT != jc3Var) {
                            objT = woi.a;
                        }
                        if (objT != jc3Var) {
                            z31 = z29;
                        }
                        return jc3Var;
                    }
                    if (i3 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z31 = bz6Var.E;
                    d26.N(objT2);
                    return Boolean.valueOf(z31);
                }
                d26.N(objT2);
                tp4 tp4Var3 = tp4.q;
                try {
                    n5gVar.n(null, new ctg(cng.y, (nlg) null, (String) null, 0, 0, (String) null, 126));
                    boolean z40 = false;
                    try {
                        xy6 xy6Var3 = new xy6(this, (byte) 0);
                        bz6Var.z = list;
                        bz6Var.A = tp4Var3;
                        bz6Var.B = tp4Var3;
                        z5 = z;
                        try {
                            bz6Var.v = z5;
                            z6 = z2;
                            try {
                                bz6Var.w = z6;
                                z7 = z3;
                                try {
                                    bz6Var.x = z7;
                                    z8 = z4;
                                    try {
                                        bz6Var.y = z8;
                                        try {
                                            bz6Var.C = false;
                                            bz6Var.D = false;
                                            bz6Var.E = false;
                                            bz6Var.H = 1;
                                            set = tp4Var3;
                                            try {
                                                objT2 = i53.T(v2jVar.n, new o2j(v2jVar, xy6Var3, null), bz6Var);
                                                if (objT2 != jc3Var) {
                                                    list2 = list;
                                                    set2 = set;
                                                    z12 = false;
                                                    z10 = false;
                                                    z11 = false;
                                                    n60Var = (n60) objT2;
                                                    z26 = z12;
                                                    if (n60Var instanceof m60) {
                                                        int i5 = ((te6) ((m60) n60Var).a).a;
                                                        if (((te6) ((m60) n60Var).a).a > 0) {
                                                            z27 = true;
                                                        } else {
                                                            z27 = false;
                                                        }
                                                        z15 = ((te6) ((m60) n60Var).a).b;
                                                        z28 = z27;
                                                        set4 = ((te6) ((m60) n60Var).a).c;
                                                        z13 = z7;
                                                        set3 = ((te6) ((m60) n60Var).a).d;
                                                        z14 = z26;
                                                        set = set4;
                                                        z16 = z28;
                                                    } else {
                                                        if (n60Var instanceof l60) {
                                                            throw new wv2();
                                                        }
                                                        leg.X0(str2, null, "Watch history pull failed (non-fatal): " + ((l60) n60Var).a(), false);
                                                        list2.add(cng.y);
                                                        Set set11 = set2;
                                                        z13 = z7;
                                                        set3 = set11;
                                                        z14 = z26;
                                                        z15 = z10;
                                                        z16 = z11;
                                                    }
                                                    Set set12 = set3;
                                                    str = str2;
                                                    n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                                                    xy6 xy6Var4 = new xy6(this, (byte) 1);
                                                    bz6Var.z = list2;
                                                    bz6Var.A = null;
                                                    bz6Var.B = null;
                                                    bz6Var.v = z5;
                                                    bz6Var.w = z6;
                                                    bz6Var.x = z13;
                                                    bz6Var.y = z8;
                                                    bz6Var.C = z16;
                                                    bz6Var.D = z15;
                                                    bz6Var.E = z14;
                                                    bz6Var.H = 2;
                                                    z24 = z6;
                                                    z5 = z5;
                                                    z18 = z8;
                                                    z17 = z24;
                                                    th2 = null;
                                                    z25 = true;
                                                    z19 = false;
                                                    objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set12, z13, z5, z18, xy6Var4, null), bz6Var);
                                                    if (objT2 != jc3Var) {
                                                        list3 = list2;
                                                        z20 = z17;
                                                        z21 = z13;
                                                        z22 = z5;
                                                        z23 = z18;
                                                        th = th2;
                                                        z1j z1jVar4 = (z1j) objT2;
                                                        if (z16) {
                                                            z16 = z25;
                                                        } else {
                                                            z16 = z25;
                                                        }
                                                        z29 = z1jVar4.b;
                                                        i = z1jVar4.c;
                                                        r10 = th;
                                                        if (z29) {
                                                            if (i == 0) {
                                                                list3.add(cng.z);
                                                                r10 = th;
                                                            } else {
                                                                str2 = str;
                                                                leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                                                r10 = th;
                                                            }
                                                        }
                                                        if (z16) {
                                                            z30 = true;
                                                        } else {
                                                            z30 = true;
                                                        }
                                                        bz6Var.z = r10;
                                                        bz6Var.A = r10;
                                                        bz6Var.B = r10;
                                                        bz6Var.v = z22;
                                                        bz6Var.w = z20;
                                                        bz6Var.x = z21;
                                                        bz6Var.y = z23;
                                                        bz6Var.C = z16;
                                                        bz6Var.D = z15;
                                                        bz6Var.E = z29;
                                                        bz6Var.H = 3;
                                                        objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                                        if (objT != jc3Var) {
                                                            objT = woi.a;
                                                        }
                                                        if (objT != jc3Var) {
                                                            z31 = z29;
                                                            return Boolean.valueOf(z31);
                                                        }
                                                    }
                                                }
                                            } catch (Exception e14) {
                                                e = e14;
                                                z40 = false;
                                                list2 = list;
                                                z9 = z40;
                                                z10 = z9;
                                                z11 = z10;
                                                set2 = set;
                                                leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                                                list2.add(cng.y);
                                                Set set13 = set2;
                                                z13 = z7;
                                                set3 = set13;
                                                z14 = z9;
                                                z15 = z10;
                                                z16 = z11;
                                                Set set14 = set3;
                                                str = str2;
                                                n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                                                xy6 xy6Var5 = new xy6(this, (byte) 1);
                                                bz6Var.z = list2;
                                                bz6Var.A = null;
                                                bz6Var.B = null;
                                                bz6Var.v = z5;
                                                bz6Var.w = z6;
                                                bz6Var.x = z13;
                                                bz6Var.y = z8;
                                                bz6Var.C = z16;
                                                bz6Var.D = z15;
                                                bz6Var.E = z14;
                                                bz6Var.H = 2;
                                                z24 = z6;
                                                z5 = z5;
                                                z18 = z8;
                                                z17 = z24;
                                                th2 = null;
                                                z25 = true;
                                                z19 = false;
                                                objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set14, z13, z5, z18, xy6Var5, null), bz6Var);
                                                if (objT2 != jc3Var) {
                                                    list3 = list2;
                                                    z20 = z17;
                                                    z21 = z13;
                                                    z22 = z5;
                                                    z23 = z18;
                                                    th = th2;
                                                    z1j z1jVar5 = (z1j) objT2;
                                                    if (z16) {
                                                        z16 = z25;
                                                    } else {
                                                        z16 = z25;
                                                    }
                                                    z29 = z1jVar5.b;
                                                    i = z1jVar5.c;
                                                    r10 = th;
                                                    if (z29) {
                                                        if (i == 0) {
                                                            list3.add(cng.z);
                                                            r10 = th;
                                                        } else {
                                                            str2 = str;
                                                            leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                                            r10 = th;
                                                        }
                                                    }
                                                    if (z16) {
                                                        z30 = true;
                                                    } else {
                                                        z30 = true;
                                                    }
                                                    bz6Var.z = r10;
                                                    bz6Var.A = r10;
                                                    bz6Var.B = r10;
                                                    bz6Var.v = z22;
                                                    bz6Var.w = z20;
                                                    bz6Var.x = z21;
                                                    bz6Var.y = z23;
                                                    bz6Var.C = z16;
                                                    bz6Var.D = z15;
                                                    bz6Var.E = z29;
                                                    bz6Var.H = 3;
                                                    objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                                    if (objT != jc3Var) {
                                                        objT = woi.a;
                                                    }
                                                    if (objT != jc3Var) {
                                                        z31 = z29;
                                                        return Boolean.valueOf(z31);
                                                    }
                                                }
                                                return jc3Var;
                                            }
                                        } catch (Exception e15) {
                                            e = e15;
                                            set = tp4Var3;
                                            z40 = false;
                                            list2 = list;
                                            z9 = z40;
                                            z10 = z9;
                                            z11 = z10;
                                            set2 = set;
                                            leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                                            list2.add(cng.y);
                                            Set set15 = set2;
                                            z13 = z7;
                                            set3 = set15;
                                            z14 = z9;
                                            z15 = z10;
                                            z16 = z11;
                                            Set set16 = set3;
                                            str = str2;
                                            n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                                            xy6 xy6Var6 = new xy6(this, (byte) 1);
                                            bz6Var.z = list2;
                                            bz6Var.A = null;
                                            bz6Var.B = null;
                                            bz6Var.v = z5;
                                            bz6Var.w = z6;
                                            bz6Var.x = z13;
                                            bz6Var.y = z8;
                                            bz6Var.C = z16;
                                            bz6Var.D = z15;
                                            bz6Var.E = z14;
                                            bz6Var.H = 2;
                                            z24 = z6;
                                            z5 = z5;
                                            z18 = z8;
                                            z17 = z24;
                                            th2 = null;
                                            z25 = true;
                                            z19 = false;
                                            objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set16, z13, z5, z18, xy6Var6, null), bz6Var);
                                            if (objT2 != jc3Var) {
                                                list3 = list2;
                                                z20 = z17;
                                                z21 = z13;
                                                z22 = z5;
                                                z23 = z18;
                                                th = th2;
                                                z1j z1jVar6 = (z1j) objT2;
                                                if (z16) {
                                                    z16 = z25;
                                                } else {
                                                    z16 = z25;
                                                }
                                                z29 = z1jVar6.b;
                                                i = z1jVar6.c;
                                                r10 = th;
                                                if (z29) {
                                                    if (i == 0) {
                                                        list3.add(cng.z);
                                                        r10 = th;
                                                    } else {
                                                        str2 = str;
                                                        leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                                        r10 = th;
                                                    }
                                                }
                                                if (z16) {
                                                    z30 = true;
                                                } else {
                                                    z30 = true;
                                                }
                                                bz6Var.z = r10;
                                                bz6Var.A = r10;
                                                bz6Var.B = r10;
                                                bz6Var.v = z22;
                                                bz6Var.w = z20;
                                                bz6Var.x = z21;
                                                bz6Var.y = z23;
                                                bz6Var.C = z16;
                                                bz6Var.D = z15;
                                                bz6Var.E = z29;
                                                bz6Var.H = 3;
                                                objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                                if (objT != jc3Var) {
                                                    objT = woi.a;
                                                }
                                                if (objT != jc3Var) {
                                                    z31 = z29;
                                                    return Boolean.valueOf(z31);
                                                }
                                            }
                                            return jc3Var;
                                        }
                                    } catch (Exception e16) {
                                        e = e16;
                                        set = tp4Var3;
                                        z40 = false;
                                        list2 = list;
                                        z9 = z40;
                                        z10 = z9;
                                        z11 = z10;
                                        set2 = set;
                                        leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                                        list2.add(cng.y);
                                        Set set17 = set2;
                                        z13 = z7;
                                        set3 = set17;
                                        z14 = z9;
                                        z15 = z10;
                                        z16 = z11;
                                        Set set18 = set3;
                                        str = str2;
                                        n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                                        xy6 xy6Var7 = new xy6(this, (byte) 1);
                                        bz6Var.z = list2;
                                        bz6Var.A = null;
                                        bz6Var.B = null;
                                        bz6Var.v = z5;
                                        bz6Var.w = z6;
                                        bz6Var.x = z13;
                                        bz6Var.y = z8;
                                        bz6Var.C = z16;
                                        bz6Var.D = z15;
                                        bz6Var.E = z14;
                                        bz6Var.H = 2;
                                        z24 = z6;
                                        z5 = z5;
                                        z18 = z8;
                                        z17 = z24;
                                        th2 = null;
                                        z25 = true;
                                        z19 = false;
                                        objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set18, z13, z5, z18, xy6Var7, null), bz6Var);
                                        if (objT2 != jc3Var) {
                                            list3 = list2;
                                            z20 = z17;
                                            z21 = z13;
                                            z22 = z5;
                                            z23 = z18;
                                            th = th2;
                                            z1j z1jVar7 = (z1j) objT2;
                                            if (z16) {
                                                z16 = z25;
                                            } else {
                                                z16 = z25;
                                            }
                                            z29 = z1jVar7.b;
                                            i = z1jVar7.c;
                                            r10 = th;
                                            if (z29) {
                                                if (i == 0) {
                                                    list3.add(cng.z);
                                                    r10 = th;
                                                } else {
                                                    str2 = str;
                                                    leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                                    r10 = th;
                                                }
                                            }
                                            if (z16) {
                                                z30 = true;
                                            } else {
                                                z30 = true;
                                            }
                                            bz6Var.z = r10;
                                            bz6Var.A = r10;
                                            bz6Var.B = r10;
                                            bz6Var.v = z22;
                                            bz6Var.w = z20;
                                            bz6Var.x = z21;
                                            bz6Var.y = z23;
                                            bz6Var.C = z16;
                                            bz6Var.D = z15;
                                            bz6Var.E = z29;
                                            bz6Var.H = 3;
                                            objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                            if (objT != jc3Var) {
                                                objT = woi.a;
                                            }
                                            if (objT != jc3Var) {
                                                z31 = z29;
                                                return Boolean.valueOf(z31);
                                            }
                                        }
                                        return jc3Var;
                                    }
                                } catch (Exception e17) {
                                    e = e17;
                                    z8 = z4;
                                    set = tp4Var3;
                                    z40 = false;
                                    list2 = list;
                                    z9 = z40;
                                    z10 = z9;
                                    z11 = z10;
                                    set2 = set;
                                    leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                                    list2.add(cng.y);
                                    Set set19 = set2;
                                    z13 = z7;
                                    set3 = set19;
                                    z14 = z9;
                                    z15 = z10;
                                    z16 = z11;
                                    Set set110 = set3;
                                    str = str2;
                                    n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                                    xy6 xy6Var8 = new xy6(this, (byte) 1);
                                    bz6Var.z = list2;
                                    bz6Var.A = null;
                                    bz6Var.B = null;
                                    bz6Var.v = z5;
                                    bz6Var.w = z6;
                                    bz6Var.x = z13;
                                    bz6Var.y = z8;
                                    bz6Var.C = z16;
                                    bz6Var.D = z15;
                                    bz6Var.E = z14;
                                    bz6Var.H = 2;
                                    z24 = z6;
                                    z5 = z5;
                                    z18 = z8;
                                    z17 = z24;
                                    th2 = null;
                                    z25 = true;
                                    z19 = false;
                                    objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set110, z13, z5, z18, xy6Var8, null), bz6Var);
                                    if (objT2 != jc3Var) {
                                        list3 = list2;
                                        z20 = z17;
                                        z21 = z13;
                                        z22 = z5;
                                        z23 = z18;
                                        th = th2;
                                        z1j z1jVar8 = (z1j) objT2;
                                        if (z16) {
                                            z16 = z25;
                                        } else {
                                            z16 = z25;
                                        }
                                        z29 = z1jVar8.b;
                                        i = z1jVar8.c;
                                        r10 = th;
                                        if (z29) {
                                            if (i == 0) {
                                                list3.add(cng.z);
                                                r10 = th;
                                            } else {
                                                str2 = str;
                                                leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                                r10 = th;
                                            }
                                        }
                                        if (z16) {
                                            z30 = true;
                                        } else {
                                            z30 = true;
                                        }
                                        bz6Var.z = r10;
                                        bz6Var.A = r10;
                                        bz6Var.B = r10;
                                        bz6Var.v = z22;
                                        bz6Var.w = z20;
                                        bz6Var.x = z21;
                                        bz6Var.y = z23;
                                        bz6Var.C = z16;
                                        bz6Var.D = z15;
                                        bz6Var.E = z29;
                                        bz6Var.H = 3;
                                        objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                        if (objT != jc3Var) {
                                            objT = woi.a;
                                        }
                                        if (objT != jc3Var) {
                                            z31 = z29;
                                            return Boolean.valueOf(z31);
                                        }
                                    }
                                    return jc3Var;
                                }
                            } catch (Exception e18) {
                                e = e18;
                                z7 = z3;
                                z8 = z4;
                                set = tp4Var3;
                                z40 = false;
                                list2 = list;
                                z9 = z40;
                                z10 = z9;
                                z11 = z10;
                                set2 = set;
                                leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                                list2.add(cng.y);
                                Set set111 = set2;
                                z13 = z7;
                                set3 = set111;
                                z14 = z9;
                                z15 = z10;
                                z16 = z11;
                                Set set112 = set3;
                                str = str2;
                                n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                                xy6 xy6Var9 = new xy6(this, (byte) 1);
                                bz6Var.z = list2;
                                bz6Var.A = null;
                                bz6Var.B = null;
                                bz6Var.v = z5;
                                bz6Var.w = z6;
                                bz6Var.x = z13;
                                bz6Var.y = z8;
                                bz6Var.C = z16;
                                bz6Var.D = z15;
                                bz6Var.E = z14;
                                bz6Var.H = 2;
                                z24 = z6;
                                z5 = z5;
                                z18 = z8;
                                z17 = z24;
                                th2 = null;
                                z25 = true;
                                z19 = false;
                                objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set112, z13, z5, z18, xy6Var9, null), bz6Var);
                                if (objT2 != jc3Var) {
                                    list3 = list2;
                                    z20 = z17;
                                    z21 = z13;
                                    z22 = z5;
                                    z23 = z18;
                                    th = th2;
                                    z1j z1jVar9 = (z1j) objT2;
                                    if (z16) {
                                        z16 = z25;
                                    } else {
                                        z16 = z25;
                                    }
                                    z29 = z1jVar9.b;
                                    i = z1jVar9.c;
                                    r10 = th;
                                    if (z29) {
                                        if (i == 0) {
                                            list3.add(cng.z);
                                            r10 = th;
                                        } else {
                                            str2 = str;
                                            leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                            r10 = th;
                                        }
                                    }
                                    if (z16) {
                                        z30 = true;
                                    } else {
                                        z30 = true;
                                    }
                                    bz6Var.z = r10;
                                    bz6Var.A = r10;
                                    bz6Var.B = r10;
                                    bz6Var.v = z22;
                                    bz6Var.w = z20;
                                    bz6Var.x = z21;
                                    bz6Var.y = z23;
                                    bz6Var.C = z16;
                                    bz6Var.D = z15;
                                    bz6Var.E = z29;
                                    bz6Var.H = 3;
                                    objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                    if (objT != jc3Var) {
                                        objT = woi.a;
                                    }
                                    if (objT != jc3Var) {
                                        z31 = z29;
                                        return Boolean.valueOf(z31);
                                    }
                                }
                                return jc3Var;
                            }
                        } catch (Exception e19) {
                            e = e19;
                            z6 = z2;
                            z7 = z3;
                            z8 = z4;
                            set = tp4Var3;
                            z40 = false;
                            list2 = list;
                            z9 = z40;
                            z10 = z9;
                            z11 = z10;
                            set2 = set;
                            leg.g0(str2, "Watch history pull failed (non-fatal)", e);
                            list2.add(cng.y);
                            Set set113 = set2;
                            z13 = z7;
                            set3 = set113;
                            z14 = z9;
                            z15 = z10;
                            z16 = z11;
                            Set set114 = set3;
                            str = str2;
                            n5gVar.n(null, new ctg(cng.z, (nlg) null, (String) null, 0, 0, (String) null, 126));
                            xy6 xy6Var10 = new xy6(this, (byte) 1);
                            bz6Var.z = list2;
                            bz6Var.A = null;
                            bz6Var.B = null;
                            bz6Var.v = z5;
                            bz6Var.w = z6;
                            bz6Var.x = z13;
                            bz6Var.y = z8;
                            bz6Var.C = z16;
                            bz6Var.D = z15;
                            bz6Var.E = z14;
                            bz6Var.H = 2;
                            z24 = z6;
                            z5 = z5;
                            z18 = z8;
                            z17 = z24;
                            th2 = null;
                            z25 = true;
                            z19 = false;
                            objT2 = i53.T(v2jVar.n, new q2j(v2jVar, set, set114, z13, z5, z18, xy6Var10, null), bz6Var);
                            if (objT2 != jc3Var) {
                                list3 = list2;
                                z20 = z17;
                                z21 = z13;
                                z22 = z5;
                                z23 = z18;
                                th = th2;
                                z1j z1jVar10 = (z1j) objT2;
                                if (z16) {
                                    z16 = z25;
                                } else {
                                    z16 = z25;
                                }
                                z29 = z1jVar10.b;
                                i = z1jVar10.c;
                                r10 = th;
                                if (z29) {
                                    if (i == 0) {
                                        list3.add(cng.z);
                                        r10 = th;
                                    } else {
                                        str2 = str;
                                        leg.X0(str2, th, "History reconcile had item failures but settled " + i + "; leaving the rest to the next cycle", z19);
                                        r10 = th;
                                    }
                                }
                                if (z16) {
                                    z30 = true;
                                } else {
                                    z30 = true;
                                }
                                bz6Var.z = r10;
                                bz6Var.A = r10;
                                bz6Var.B = r10;
                                bz6Var.v = z22;
                                bz6Var.w = z20;
                                bz6Var.x = z21;
                                bz6Var.y = z23;
                                bz6Var.C = z16;
                                bz6Var.D = z15;
                                bz6Var.E = z29;
                                bz6Var.H = 3;
                                objT = i53.T(v2jVar.n, new az6(z15, v2jVar, z30, r10), bz6Var);
                                if (objT != jc3Var) {
                                    objT = woi.a;
                                }
                                if (objT != jc3Var) {
                                    z31 = z29;
                                    return Boolean.valueOf(z31);
                                }
                            }
                            return jc3Var;
                        }
                    } catch (Exception e20) {
                        e = e20;
                        z5 = z;
                        z6 = z2;
                        z7 = z3;
                        z8 = z4;
                        set = tp4Var3;
                    }
                } catch (Exception e21) {
                    e = e21;
                    z5 = z;
                }
                return jc3Var;
            } catch (CancellationException e22) {
                throw e22;
            }
        } catch (CancellationException e23) {
            throw e23;
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x045c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0463 A[Catch: Exception -> 0x0669, CancellationException -> 0x0688, TryCatch #8 {CancellationException -> 0x0688, Exception -> 0x0669, blocks: (B:13:0x003e, B:113:0x02a6, B:207:0x05ca, B:209:0x05ce, B:218:0x0611, B:221:0x0625, B:228:0x0643, B:116:0x02c3, B:123:0x0305, B:119:0x02e0, B:126:0x0324, B:129:0x032c, B:130:0x0336, B:134:0x035d, B:137:0x0376, B:140:0x038f, B:143:0x03a8, B:146:0x03c1, B:149:0x03da, B:152:0x03f3, B:155:0x0410, B:158:0x042d, B:167:0x0482, B:170:0x048b, B:172:0x04aa, B:175:0x04af, B:162:0x0456, B:165:0x0463, B:179:0x04db, B:182:0x04f4, B:185:0x050d, B:188:0x0529, B:191:0x054a, B:194:0x0561, B:197:0x0580, B:200:0x0597, B:203:0x05ae, B:206:0x05c8, B:102:0x022b, B:105:0x025b, B:106:0x0260, B:107:0x0261, B:108:0x026d, B:109:0x0279, B:110:0x0285, B:111:0x0291, B:114:0x02ae, B:117:0x02cb, B:120:0x02e4, B:121:0x02f0, B:124:0x030d, B:132:0x0346, B:135:0x0361, B:138:0x037a, B:141:0x0393, B:144:0x03ac, B:147:0x03c5, B:150:0x03de, B:153:0x03fb, B:156:0x0418, B:159:0x0435, B:176:0x04b9, B:177:0x04c6, B:180:0x04df, B:183:0x04f8, B:186:0x0515, B:189:0x052d, B:192:0x054e, B:195:0x0564, B:198:0x0583, B:201:0x059a, B:204:0x05b5), top: B:243:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x05ce A[Catch: Exception -> 0x0669, CancellationException -> 0x0688, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x0688, Exception -> 0x0669, blocks: (B:13:0x003e, B:113:0x02a6, B:207:0x05ca, B:209:0x05ce, B:218:0x0611, B:221:0x0625, B:228:0x0643, B:116:0x02c3, B:123:0x0305, B:119:0x02e0, B:126:0x0324, B:129:0x032c, B:130:0x0336, B:134:0x035d, B:137:0x0376, B:140:0x038f, B:143:0x03a8, B:146:0x03c1, B:149:0x03da, B:152:0x03f3, B:155:0x0410, B:158:0x042d, B:167:0x0482, B:170:0x048b, B:172:0x04aa, B:175:0x04af, B:162:0x0456, B:165:0x0463, B:179:0x04db, B:182:0x04f4, B:185:0x050d, B:188:0x0529, B:191:0x054a, B:194:0x0561, B:197:0x0580, B:200:0x0597, B:203:0x05ae, B:206:0x05c8, B:102:0x022b, B:105:0x025b, B:106:0x0260, B:107:0x0261, B:108:0x026d, B:109:0x0279, B:110:0x0285, B:111:0x0291, B:114:0x02ae, B:117:0x02cb, B:120:0x02e4, B:121:0x02f0, B:124:0x030d, B:132:0x0346, B:135:0x0361, B:138:0x037a, B:141:0x0393, B:144:0x03ac, B:147:0x03c5, B:150:0x03de, B:153:0x03fb, B:156:0x0418, B:159:0x0435, B:176:0x04b9, B:177:0x04c6, B:180:0x04df, B:183:0x04f8, B:186:0x0515, B:189:0x052d, B:192:0x054e, B:195:0x0564, B:198:0x0583, B:201:0x059a, B:204:0x05b5), top: B:243:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0611 A[Catch: Exception -> 0x0669, CancellationException -> 0x0688, TRY_ENTER, TryCatch #8 {CancellationException -> 0x0688, Exception -> 0x0669, blocks: (B:13:0x003e, B:113:0x02a6, B:207:0x05ca, B:209:0x05ce, B:218:0x0611, B:221:0x0625, B:228:0x0643, B:116:0x02c3, B:123:0x0305, B:119:0x02e0, B:126:0x0324, B:129:0x032c, B:130:0x0336, B:134:0x035d, B:137:0x0376, B:140:0x038f, B:143:0x03a8, B:146:0x03c1, B:149:0x03da, B:152:0x03f3, B:155:0x0410, B:158:0x042d, B:167:0x0482, B:170:0x048b, B:172:0x04aa, B:175:0x04af, B:162:0x0456, B:165:0x0463, B:179:0x04db, B:182:0x04f4, B:185:0x050d, B:188:0x0529, B:191:0x054a, B:194:0x0561, B:197:0x0580, B:200:0x0597, B:203:0x05ae, B:206:0x05c8, B:102:0x022b, B:105:0x025b, B:106:0x0260, B:107:0x0261, B:108:0x026d, B:109:0x0279, B:110:0x0285, B:111:0x0291, B:114:0x02ae, B:117:0x02cb, B:120:0x02e4, B:121:0x02f0, B:124:0x030d, B:132:0x0346, B:135:0x0361, B:138:0x037a, B:141:0x0393, B:144:0x03ac, B:147:0x03c5, B:150:0x03de, B:153:0x03fb, B:156:0x0418, B:159:0x0435, B:176:0x04b9, B:177:0x04c6, B:180:0x04df, B:183:0x04f8, B:186:0x0515, B:189:0x052d, B:192:0x054e, B:195:0x0564, B:198:0x0583, B:201:0x059a, B:204:0x05b5), top: B:243:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x0623 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x0643 A[Catch: Exception -> 0x0669, CancellationException -> 0x0688, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x0688, Exception -> 0x0669, blocks: (B:13:0x003e, B:113:0x02a6, B:207:0x05ca, B:209:0x05ce, B:218:0x0611, B:221:0x0625, B:228:0x0643, B:116:0x02c3, B:123:0x0305, B:119:0x02e0, B:126:0x0324, B:129:0x032c, B:130:0x0336, B:134:0x035d, B:137:0x0376, B:140:0x038f, B:143:0x03a8, B:146:0x03c1, B:149:0x03da, B:152:0x03f3, B:155:0x0410, B:158:0x042d, B:167:0x0482, B:170:0x048b, B:172:0x04aa, B:175:0x04af, B:162:0x0456, B:165:0x0463, B:179:0x04db, B:182:0x04f4, B:185:0x050d, B:188:0x0529, B:191:0x054a, B:194:0x0561, B:197:0x0580, B:200:0x0597, B:203:0x05ae, B:206:0x05c8, B:102:0x022b, B:105:0x025b, B:106:0x0260, B:107:0x0261, B:108:0x026d, B:109:0x0279, B:110:0x0285, B:111:0x0291, B:114:0x02ae, B:117:0x02cb, B:120:0x02e4, B:121:0x02f0, B:124:0x030d, B:132:0x0346, B:135:0x0361, B:138:0x037a, B:141:0x0393, B:144:0x03ac, B:147:0x03c5, B:150:0x03de, B:153:0x03fb, B:156:0x0418, B:159:0x0435, B:176:0x04b9, B:177:0x04c6, B:180:0x04df, B:183:0x04f8, B:186:0x0515, B:189:0x052d, B:192:0x054e, B:195:0x0564, B:198:0x0583, B:201:0x059a, B:204:0x05b5), top: B:243:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a4, code lost:
    
        if (r6 != r14) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02c1, code lost:
    
        if (r6 != r14) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02de, code lost:
    
        if (r6 != r14) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0303, code lost:
    
        if (r6 != r14) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0322, code lost:
    
        if (r6 != r14) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x035b, code lost:
    
        if (r6 != r14) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0374, code lost:
    
        if (r6 != r14) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x038d, code lost:
    
        if (r6 != r14) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03a6, code lost:
    
        if (r6 != r14) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03bf, code lost:
    
        if (r6 != r14) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03d8, code lost:
    
        if (r6 != r14) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03f1, code lost:
    
        if (r6 != r14) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x040e, code lost:
    
        if (r6 != r14) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x042b, code lost:
    
        if (r6 != r14) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0480, code lost:
    
        if (r7 != r14) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x04d9, code lost:
    
        if (r6 != r14) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x04f2, code lost:
    
        if (r6 != r14) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x050b, code lost:
    
        if (r6 != r14) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0527, code lost:
    
        if (r6 != r14) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0548, code lost:
    
        if (r6 != r14) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x055f, code lost:
    
        if (r6 != r14) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x057e, code lost:
    
        if (r6 != r14) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0595, code lost:
    
        if (r6 != r14) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x05ac, code lost:
    
        if (r6 != r14) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05c6, code lost:
    
        if (r6 != r14) goto L206;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:209:0x05ce, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:228:0x0643, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v13, types: [odi] */
    /* JADX WARN: Type inference failed for: r17v0, types: [skg] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, java.lang.Object, skg] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v100 */
    /* JADX WARN: Type inference failed for: r1v101 */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v103 */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v106 */
    /* JADX WARN: Type inference failed for: r1v107 */
    /* JADX WARN: Type inference failed for: r1v108 */
    /* JADX WARN: Type inference failed for: r1v109 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v118 */
    /* JADX WARN: Type inference failed for: r1v119 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v120 */
    /* JADX WARN: Type inference failed for: r1v121 */
    /* JADX WARN: Type inference failed for: r1v122 */
    /* JADX WARN: Type inference failed for: r1v123 */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v125 */
    /* JADX WARN: Type inference failed for: r1v126 */
    /* JADX WARN: Type inference failed for: r1v127 */
    /* JADX WARN: Type inference failed for: r1v128 */
    /* JADX WARN: Type inference failed for: r1v129 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v130 */
    /* JADX WARN: Type inference failed for: r1v131 */
    /* JADX WARN: Type inference failed for: r1v132 */
    /* JADX WARN: Type inference failed for: r1v133 */
    /* JADX WARN: Type inference failed for: r1v134 */
    /* JADX WARN: Type inference failed for: r1v135 */
    /* JADX WARN: Type inference failed for: r1v136 */
    /* JADX WARN: Type inference failed for: r1v137 */
    /* JADX WARN: Type inference failed for: r1v138 */
    /* JADX WARN: Type inference failed for: r1v139 */
    /* JADX WARN: Type inference failed for: r1v140 */
    /* JADX WARN: Type inference failed for: r1v141 */
    /* JADX WARN: Type inference failed for: r1v142 */
    /* JADX WARN: Type inference failed for: r1v143 */
    /* JADX WARN: Type inference failed for: r1v144 */
    /* JADX WARN: Type inference failed for: r1v145 */
    /* JADX WARN: Type inference failed for: r1v146 */
    /* JADX WARN: Type inference failed for: r1v147 */
    /* JADX WARN: Type inference failed for: r1v148 */
    /* JADX WARN: Type inference failed for: r1v149 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v150 */
    /* JADX WARN: Type inference failed for: r1v151 */
    /* JADX WARN: Type inference failed for: r1v152 */
    /* JADX WARN: Type inference failed for: r1v153 */
    /* JADX WARN: Type inference failed for: r1v154 */
    /* JADX WARN: Type inference failed for: r1v155 */
    /* JADX WARN: Type inference failed for: r1v156 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37, types: [skg] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r1v84, types: [java.lang.Object, skg] */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v89 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v91 */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r1v94 */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r1v99 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, skg] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r3v66, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v69, types: [skg] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.skg r24, defpackage.gng r25, boolean r26, defpackage.ja3 r27) {
        /*
            Method dump skipped, instruction units count: 1862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz6.d(skg, gng, boolean, ja3):java.lang.Object");
    }

    public final gz6 e(ArrayList arrayList, gng gngVar, boolean z, List list) {
        int i;
        int i2;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                if (((dhc) obj).b && (i3 = i3 + 1) < 0) {
                    bn1.a0();
                    throw null;
                }
            }
            i = i3;
        } else {
            i = 0;
        }
        if (arrayList == null || !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                if (!((dhc) obj2).b && (i5 = i5 + 1) < 0) {
                    bn1.a0();
                    throw null;
                }
            }
            i2 = i5;
        } else {
            i2 = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList.get(i7);
            i7++;
            if (!((dhc) obj3).b) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size4 = arrayList2.size();
        int i8 = 0;
        while (i8 < size4) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            String str = ((dhc) obj4).c;
            if (str == null) {
                str = "Unknown error";
            }
            arrayList3.add(str);
        }
        ArrayList arrayList4 = new ArrayList();
        int size5 = arrayList.size();
        int i9 = 0;
        while (i9 < size5) {
            Object obj5 = arrayList.get(i9);
            i9++;
            dhc dhcVar = (dhc) obj5;
            if (dhcVar.b && !dhcVar.d) {
                arrayList4.add(obj5);
            }
        }
        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
        int size6 = arrayList4.size();
        int i10 = 0;
        while (i10 < size6) {
            Object obj6 = arrayList4.get(i10);
            i10++;
            arrayList5.add(((dhc) obj6).a);
        }
        gngVar.b();
        if (!arrayList5.isEmpty()) {
            leg.X0(this.n.a, null, "Watermark held back for incomplete categories: ".concat(ql2.R0(arrayList5, null, null, null, null, 63)), false);
        }
        this.o.n(null, atg.a);
        return new gz6(i, 25 - gngVar.b(), i2, arrayList3, ql2.y1(list), z, arrayList5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(mug mugVar, la3 la3Var) {
        dz6 dz6Var;
        if (la3Var instanceof dz6) {
            dz6Var = (dz6) la3Var;
            int i = dz6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                dz6Var.x = i - Integer.MIN_VALUE;
            } else {
                dz6Var = new dz6(this, la3Var);
            }
        } else {
            dz6Var = new dz6(this, la3Var);
        }
        Object objJ = dz6Var.v;
        int i2 = dz6Var.x;
        v4a v4aVar = this.p;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                if (!v4aVar.f()) {
                    return null;
                }
                dz6Var.x = 1;
                objJ = mugVar.j(dz6Var);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objJ);
            }
            v4aVar.g(null);
            return objJ;
        } catch (Throwable th) {
            v4aVar.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object g(gng gngVar, dhc dhcVar, boolean z, boolean z2, List list, la3 la3Var) {
        ez6 ez6Var;
        fz6 fz6Var;
        List list2;
        if (la3Var instanceof ez6) {
            ez6Var = (ez6) la3Var;
            int i = ez6Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ez6Var.A = i - Integer.MIN_VALUE;
            } else {
                ez6Var = new ez6(this, la3Var);
            }
        } else {
            ez6Var = new ez6(this, la3Var);
        }
        ez6 ez6Var2 = ez6Var;
        Object objC = ez6Var2.y;
        int i2 = ez6Var2.A;
        if (i2 == 0) {
            d26.N(objC);
            ez6Var2.v = gngVar;
            ez6Var2.w = dhcVar;
            ez6Var2.x = list;
            ez6Var2.A = 1;
            fz6Var = this;
            objC = fz6Var.c(z, z2, list, true, true, ez6Var2);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
            list2 = list;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list3 = ez6Var2.x;
            dhcVar = ez6Var2.w;
            gng gngVar2 = ez6Var2.v;
            d26.N(objC);
            list2 = list3;
            gngVar = gngVar2;
            fz6Var = this;
        }
        boolean zBooleanValue = ((Boolean) objC).booleanValue();
        fz6Var.o.n(null, atg.a);
        return new gz6(25 - gngVar.b(), !dhcVar.b ? 1 : 0, bn1.P(dhcVar.c), ql2.y1(list2), zBooleanValue, 64);
    }
}
