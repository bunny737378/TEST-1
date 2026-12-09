package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class f1i {
    public static final long q;
    public static final Set r;
    public final ahd a;
    public final ydi b;
    public final mv9 c;
    public final ate d;
    public final rud e;
    public final ya8 f;
    public final ob8 g;
    public final mmg h;
    public final w1j i;
    public final jhh j;
    public final h4d k;
    public final yia l;
    public final h1f m;
    public final ql9 n;
    public final ac3 o;
    public final ef8 p;

    static {
        xw2 xw2Var = uk4.t;
        q = uk4.d(bki.d0(1, yk4.HOURS));
        r = ze0.f1(new String[]{"ended", "canceled", "cancelled"});
    }

    public f1i(ahd ahdVar, ydi ydiVar, mv9 mv9Var, ate ateVar, rud rudVar, ya8 ya8Var, ob8 ob8Var, mmg mmgVar, w1j w1jVar, jhh jhhVar, h4d h4dVar, yia yiaVar, h1f h1fVar, ql9 ql9Var, ac3 ac3Var) {
        ahdVar.getClass();
        ydiVar.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        mmgVar.getClass();
        w1jVar.getClass();
        jhhVar.getClass();
        h4dVar.getClass();
        yiaVar.getClass();
        h1fVar.getClass();
        ql9Var.getClass();
        ac3Var.getClass();
        this.a = ahdVar;
        this.b = ydiVar;
        this.c = mv9Var;
        this.d = ateVar;
        this.e = rudVar;
        this.f = ya8Var;
        this.g = ob8Var;
        this.h = mmgVar;
        this.i = w1jVar;
        this.j = jhhVar;
        this.k = h4dVar;
        this.l = yiaVar;
        this.m = h1fVar;
        this.n = ql9Var;
        this.o = ac3Var;
        this.p = new ef8("TraktMetadataRefresh");
    }

    public static ArrayList b(gt5 gt5Var, List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int iIntValue = ((Number) gt5Var.j(obj)).intValue();
            if (!arrayList2.isEmpty() && (i + iIntValue > 78 || arrayList2.size() >= 200)) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
                i = 0;
            }
            arrayList2.add(obj);
            i += iIntValue;
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public final Object a(String str, hai haiVar, ojg ojgVar) {
        yyh yyhVar = haiVar.c;
        Integer num = yyhVar.d;
        String str2 = yyhVar.c;
        Integer num2 = yyhVar.e;
        Integer num3 = haiVar.f;
        Double d = haiVar.k;
        String str3 = haiVar.j;
        String str4 = haiVar.w;
        String str5 = haiVar.a;
        cth cthVar = haiVar.z;
        Object objM0 = leg.M0(ojgVar, new nse(num, str2, num2, num3, d, str3, str4, cthVar != null ? cthVar.c : null, str5, str, null), this.d.a, false, true);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var ? objM0 : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cd, code lost:
    
        if (r1 != r8) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0152, code lost:
    
        if (r1 == r8) goto L55;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00da, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x015f, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.u38 r21, java.util.concurrent.atomic.AtomicInteger r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1i.c(u38, java.util.concurrent.atomic.AtomicInteger, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:126:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0112 A[Catch: Exception -> 0x01ca, CancellationException -> 0x028b, TRY_LEAVE, TryCatch #2 {Exception -> 0x01ca, blocks: (B:53:0x010c, B:55:0x0112), top: B:126:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:69:0x0172 A[Catch: Exception -> 0x01a2, CancellationException -> 0x028b, TryCatch #10 {CancellationException -> 0x028b, blocks: (B:19:0x0051, B:24:0x006d, B:72:0x0193, B:73:0x019d, B:30:0x0098, B:67:0x016e, B:69:0x0172, B:35:0x00bd, B:51:0x0104, B:53:0x010c, B:55:0x0112, B:57:0x0122, B:59:0x0126, B:61:0x0147, B:63:0x015d, B:91:0x01da, B:93:0x0208, B:95:0x0210, B:40:0x00d8, B:42:0x00e2, B:44:0x00e6, B:46:0x00ec), top: B:142:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x018e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2  */
    public final Object d(String str, long j, long j2, long j3, AtomicInteger atomicInteger, la3 la3Var) {
        y0i y0iVar;
        long j4;
        long j5;
        jc3 jc3Var;
        long j6;
        long j7;
        AtomicInteger atomicInteger2;
        jc3 jc3Var2;
        String str2;
        long j8;
        Object obj;
        long j9;
        pbd pbdVar;
        long j10;
        l1i l1iVar;
        jc3 jc3Var3;
        y0i y0iVar2;
        long j11;
        AtomicInteger atomicInteger3;
        Object objE;
        l1i l1iVar2;
        long j12;
        AtomicInteger atomicInteger4;
        List listN;
        long jA;
        Integer num;
        Object objD;
        Object obj2;
        AtomicInteger atomicInteger5;
        List listN2;
        long jA2;
        String str3 = str;
        String str4 = this.p.a;
        if (la3Var instanceof y0i) {
            y0iVar = (y0i) la3Var;
            int i = y0iVar.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                y0iVar.D = i - Integer.MIN_VALUE;
            } else {
                y0iVar = new y0i(this, la3Var);
            }
        } else {
            y0iVar = new y0i(this, la3Var);
        }
        Object obj3 = y0iVar.B;
        int i2 = y0iVar.D;
        mv9 mv9Var = this.c;
        jc3 jc3Var4 = jc3.q;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    long j13 = y0iVar.A;
                    long j14 = y0iVar.z;
                    long j15 = y0iVar.y;
                    AtomicInteger atomicInteger6 = y0iVar.w;
                    String str5 = y0iVar.v;
                    try {
                        d26.N(obj3);
                        jc3Var2 = jc3Var4;
                        j6 = j13;
                        str2 = str5;
                        atomicInteger2 = atomicInteger6;
                        obj = obj3;
                        j9 = j15;
                        j8 = j14;
                        try {
                            pbdVar = (pbd) obj;
                            if (pbdVar.a()) {
                                try {
                                    l1iVar = (l1i) pbdVar.d;
                                    if (l1iVar != null) {
                                        yyh yyhVar = l1iVar.c;
                                        Integer num2 = yyhVar.d;
                                        String str6 = yyhVar.c;
                                        Integer num3 = l1iVar.f;
                                        Double d = l1iVar.k;
                                        jc3Var3 = jc3Var2;
                                        try {
                                            String str7 = l1iVar.w;
                                            try {
                                                String str8 = l1iVar.a;
                                                Set set = rl9.c;
                                                gu3 gu3Var = gu3.a;
                                                long jB = rl9.b(gu3.A(), j8, str2);
                                                y0iVar.v = str2;
                                                y0iVar.w = atomicInteger2;
                                                y0iVar.x = l1iVar;
                                                y0iVar.y = j9;
                                                y0iVar.z = j8;
                                                y0iVar.A = j6;
                                                j10 = j9;
                                                try {
                                                    y0iVar.D = 2;
                                                    y0iVar2 = y0iVar;
                                                    j8 = j8;
                                                    j11 = j6;
                                                    jc3Var = jc3Var3;
                                                    atomicInteger3 = atomicInteger2;
                                                    try {
                                                        objE = mv9Var.E(str2, num2, str6, num3, d, str7, str8, jB, y0iVar2);
                                                        mv9Var = mv9Var;
                                                        y0iVar = y0iVar2;
                                                        if (objE != jc3Var) {
                                                            return jc3Var;
                                                        }
                                                        j8 = j8;
                                                        l1iVar2 = l1iVar;
                                                        j12 = j11;
                                                        atomicInteger4 = atomicInteger3;
                                                        j9 = j10;
                                                        num = l1iVar2.f;
                                                        if (num != null) {
                                                            int iIntValue = num.intValue();
                                                            w1j w1jVar = this.i;
                                                            y0iVar.v = str2;
                                                            y0iVar.w = atomicInteger4;
                                                            y0iVar.x = null;
                                                            y0iVar.y = j9;
                                                            y0iVar.z = j8;
                                                            y0iVar.A = j12;
                                                            y0iVar.D = 3;
                                                            objD = w1jVar.D(iIntValue, y0iVar, str2);
                                                            if (objD == jc3Var) {
                                                                return jc3Var;
                                                            }
                                                            AtomicInteger atomicInteger7 = atomicInteger4;
                                                            obj2 = objD;
                                                            atomicInteger5 = atomicInteger7;
                                                            s06.k(((Number) obj2).intValue());
                                                            atomicInteger4 = atomicInteger5;
                                                        }
                                                        i53.y(atomicInteger4);
                                                    } catch (Exception e) {
                                                        e = e;
                                                        mv9Var = mv9Var;
                                                        y0iVar = y0iVar2;
                                                        j7 = j10;
                                                        j6 = j11;
                                                        leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                                                        listN2 = bn1.N(str2);
                                                        Set set2 = rl9.c;
                                                        jA2 = rl9.a(j7, j6, q);
                                                        y0iVar.v = null;
                                                        y0iVar.w = null;
                                                        y0iVar.x = null;
                                                        y0iVar.y = j7;
                                                        y0iVar.z = j8;
                                                        y0iVar.A = j6;
                                                        y0iVar.D = 5;
                                                        if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                                                            return jc3Var;
                                                        }
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    jc3Var = jc3Var3;
                                                    mv9Var = mv9Var;
                                                    j7 = j10;
                                                    leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                                                    listN2 = bn1.N(str2);
                                                    Set set3 = rl9.c;
                                                    jA2 = rl9.a(j7, j6, q);
                                                    y0iVar.v = null;
                                                    y0iVar.w = null;
                                                    y0iVar.x = null;
                                                    y0iVar.y = j7;
                                                    y0iVar.z = j8;
                                                    y0iVar.A = j6;
                                                    y0iVar.D = 5;
                                                    if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                                                        return jc3Var;
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                j10 = j9;
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            j10 = j9;
                                            mv9Var = mv9Var;
                                            jc3Var = jc3Var3;
                                        }
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    j10 = j9;
                                    jc3Var = jc3Var2;
                                    mv9Var = mv9Var;
                                }
                            } else {
                                j10 = j9;
                                y0iVar = y0iVar;
                                j8 = j8;
                                jc3Var = jc3Var2;
                                mv9Var = mv9Var;
                                j11 = j6;
                                try {
                                    leg.X0(str4, null, "Movie " + str2 + " failed: HTTP " + pbdVar.a + ", deferring", false);
                                    listN = bn1.N(str2);
                                    Set set4 = rl9.c;
                                    try {
                                        jA = rl9.a(j10, j11, q);
                                        j7 = j10;
                                        j6 = j11;
                                        try {
                                            y0iVar.v = str2;
                                            y0iVar.w = null;
                                            y0iVar.y = j7;
                                            y0iVar.z = j8;
                                            y0iVar.A = j6;
                                            y0iVar.D = 4;
                                            if (mv9Var.b(listN, jA, y0iVar) == jc3Var) {
                                                return jc3Var;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                                            listN2 = bn1.N(str2);
                                            Set set5 = rl9.c;
                                            jA2 = rl9.a(j7, j6, q);
                                            y0iVar.v = null;
                                            y0iVar.w = null;
                                            y0iVar.x = null;
                                            y0iVar.y = j7;
                                            y0iVar.z = j8;
                                            y0iVar.A = j6;
                                            y0iVar.D = 5;
                                            if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        j7 = j10;
                                        j6 = j11;
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    j7 = j10;
                                    j6 = j11;
                                }
                            }
                        } catch (Exception e9) {
                            e = e9;
                            y0iVar = y0iVar;
                            jc3Var = jc3Var2;
                            mv9Var = mv9Var;
                            j7 = j9;
                            j8 = j8;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        y0iVar = y0iVar;
                        jc3Var = jc3Var4;
                        j6 = j13;
                        j8 = j14;
                        str2 = str5;
                        mv9Var = mv9Var;
                        j7 = j15;
                    }
                } else if (i2 == 2) {
                    long j16 = y0iVar.A;
                    long j17 = y0iVar.z;
                    long j18 = y0iVar.y;
                    l1i l1iVar3 = y0iVar.x;
                    atomicInteger4 = y0iVar.w;
                    String str9 = y0iVar.v;
                    try {
                        d26.N(obj3);
                        l1iVar2 = l1iVar3;
                        j9 = j18;
                        str2 = str9;
                        j8 = j17;
                        mv9Var = mv9Var;
                        j12 = j16;
                        y0iVar = y0iVar;
                        jc3Var = jc3Var4;
                        try {
                            num = l1iVar2.f;
                            if (num != null) {
                                int iIntValue2 = num.intValue();
                                w1j w1jVar2 = this.i;
                                y0iVar.v = str2;
                                y0iVar.w = atomicInteger4;
                                y0iVar.x = null;
                                y0iVar.y = j9;
                                y0iVar.z = j8;
                                y0iVar.A = j12;
                                y0iVar.D = 3;
                                objD = w1jVar2.D(iIntValue2, y0iVar, str2);
                                if (objD == jc3Var) {
                                    return jc3Var;
                                }
                                AtomicInteger atomicInteger8 = atomicInteger4;
                                obj2 = objD;
                                atomicInteger5 = atomicInteger8;
                                s06.k(((Number) obj2).intValue());
                                atomicInteger4 = atomicInteger5;
                            }
                            i53.y(atomicInteger4);
                        } catch (Exception e11) {
                            e = e11;
                            j6 = j12;
                            j7 = j9;
                            j8 = j8;
                            leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                            listN2 = bn1.N(str2);
                            Set set6 = rl9.c;
                            jA2 = rl9.a(j7, j6, q);
                            y0iVar.v = null;
                            y0iVar.w = null;
                            y0iVar.x = null;
                            y0iVar.y = j7;
                            y0iVar.z = j8;
                            y0iVar.A = j6;
                            y0iVar.D = 5;
                            if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    } catch (Exception e12) {
                        e = e12;
                        j8 = j17;
                        mv9Var = mv9Var;
                        j7 = j18;
                        str2 = str9;
                        y0iVar = y0iVar;
                        jc3Var = jc3Var4;
                        j6 = j16;
                        leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                        listN2 = bn1.N(str2);
                        Set set7 = rl9.c;
                        jA2 = rl9.a(j7, j6, q);
                        y0iVar.v = null;
                        y0iVar.w = null;
                        y0iVar.x = null;
                        y0iVar.y = j7;
                        y0iVar.z = j8;
                        y0iVar.A = j6;
                        y0iVar.D = 5;
                        if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else if (i2 == 3) {
                    long j19 = y0iVar.A;
                    j5 = y0iVar.z;
                    long j20 = y0iVar.y;
                    atomicInteger5 = y0iVar.w;
                    str3 = y0iVar.v;
                    try {
                        d26.N(obj3);
                        obj2 = obj3;
                        y0iVar = y0iVar;
                        jc3Var = jc3Var4;
                        str2 = str3;
                        j8 = j5;
                        j9 = j20;
                        mv9Var = mv9Var;
                        j12 = j19;
                        s06.k(((Number) obj2).intValue());
                        atomicInteger4 = atomicInteger5;
                        i53.y(atomicInteger4);
                    } catch (Exception e13) {
                        e = e13;
                        mv9Var = mv9Var;
                        j7 = j20;
                        y0iVar = y0iVar;
                        jc3Var = jc3Var4;
                        j6 = j19;
                        str2 = str3;
                        j8 = j5;
                        leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                        listN2 = bn1.N(str2);
                        Set set8 = rl9.c;
                        jA2 = rl9.a(j7, j6, q);
                        y0iVar.v = null;
                        y0iVar.w = null;
                        y0iVar.x = null;
                        y0iVar.y = j7;
                        y0iVar.z = j8;
                        y0iVar.A = j6;
                        y0iVar.D = 5;
                        if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else if (i2 == 4) {
                    long j21 = y0iVar.A;
                    long j22 = y0iVar.z;
                    long j23 = y0iVar.y;
                    String str10 = y0iVar.v;
                    try {
                        d26.N(obj3);
                    } catch (Exception e14) {
                        e = e14;
                        y0iVar = y0iVar;
                        jc3Var = jc3Var4;
                        j6 = j21;
                        str2 = str10;
                        j8 = j22;
                        mv9Var = mv9Var;
                        j7 = j23;
                        leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                        listN2 = bn1.N(str2);
                        Set set9 = rl9.c;
                        jA2 = rl9.a(j7, j6, q);
                        y0iVar.v = null;
                        y0iVar.w = null;
                        y0iVar.x = null;
                        y0iVar.y = j7;
                        y0iVar.z = j8;
                        y0iVar.A = j6;
                        y0iVar.D = 5;
                        if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (i2 != 5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj3);
                }
                leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                listN2 = bn1.N(str2);
                Set set10 = rl9.c;
                jA2 = rl9.a(j7, j6, q);
                y0iVar.v = null;
                y0iVar.w = null;
                y0iVar.x = null;
                y0iVar.y = j7;
                y0iVar.z = j8;
                y0iVar.A = j6;
                y0iVar.D = 5;
                if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                    return jc3Var;
                }
            } else {
                d26.N(obj3);
                try {
                    ydi ydiVar = this.b;
                    y0iVar.v = str3;
                    atomicInteger2 = atomicInteger;
                    y0iVar.w = atomicInteger2;
                    j4 = j;
                    try {
                        y0iVar.y = j4;
                        j5 = j2;
                        try {
                            y0iVar.z = j5;
                            j6 = j3;
                            try {
                                y0iVar.A = j6;
                                y0iVar.D = 1;
                                Object objE2 = ydiVar.e(str3, "full", y0iVar);
                                jc3Var2 = jc3Var4;
                                if (objE2 == jc3Var2) {
                                    return jc3Var2;
                                }
                                str2 = str3;
                                j8 = j5;
                                obj = objE2;
                                j9 = j4;
                                pbdVar = (pbd) obj;
                                if (pbdVar.a()) {
                                    l1iVar = (l1i) pbdVar.d;
                                    if (l1iVar != null) {
                                        yyh yyhVar2 = l1iVar.c;
                                        Integer num4 = yyhVar2.d;
                                        String str11 = yyhVar2.c;
                                        Integer num5 = l1iVar.f;
                                        Double d2 = l1iVar.k;
                                        jc3Var3 = jc3Var2;
                                        String str12 = l1iVar.w;
                                        String str13 = l1iVar.a;
                                        Set set11 = rl9.c;
                                        gu3 gu3Var2 = gu3.a;
                                        long jB2 = rl9.b(gu3.A(), j8, str2);
                                        y0iVar.v = str2;
                                        y0iVar.w = atomicInteger2;
                                        y0iVar.x = l1iVar;
                                        y0iVar.y = j9;
                                        y0iVar.z = j8;
                                        y0iVar.A = j6;
                                        j10 = j9;
                                        y0iVar.D = 2;
                                        y0iVar2 = y0iVar;
                                        j8 = j8;
                                        j11 = j6;
                                        jc3Var = jc3Var3;
                                        atomicInteger3 = atomicInteger2;
                                        objE = mv9Var.E(str2, num4, str11, num5, d2, str12, str13, jB2, y0iVar2);
                                        mv9Var = mv9Var;
                                        y0iVar = y0iVar2;
                                        if (objE != jc3Var) {
                                            return jc3Var;
                                        }
                                        j8 = j8;
                                        l1iVar2 = l1iVar;
                                        j12 = j11;
                                        atomicInteger4 = atomicInteger3;
                                        j9 = j10;
                                        num = l1iVar2.f;
                                        if (num != null) {
                                            int iIntValue3 = num.intValue();
                                            w1j w1jVar3 = this.i;
                                            y0iVar.v = str2;
                                            y0iVar.w = atomicInteger4;
                                            y0iVar.x = null;
                                            y0iVar.y = j9;
                                            y0iVar.z = j8;
                                            y0iVar.A = j12;
                                            y0iVar.D = 3;
                                            objD = w1jVar3.D(iIntValue3, y0iVar, str2);
                                            if (objD == jc3Var) {
                                                return jc3Var;
                                            }
                                            AtomicInteger atomicInteger9 = atomicInteger4;
                                            obj2 = objD;
                                            atomicInteger5 = atomicInteger9;
                                            s06.k(((Number) obj2).intValue());
                                            atomicInteger4 = atomicInteger5;
                                        }
                                        i53.y(atomicInteger4);
                                    }
                                } else {
                                    j10 = j9;
                                    y0iVar = y0iVar;
                                    j8 = j8;
                                    jc3Var = jc3Var2;
                                    mv9Var = mv9Var;
                                    j11 = j6;
                                    leg.X0(str4, null, "Movie " + str2 + " failed: HTTP " + pbdVar.a + ", deferring", false);
                                    listN = bn1.N(str2);
                                    Set set12 = rl9.c;
                                    jA = rl9.a(j10, j11, q);
                                    j7 = j10;
                                    j6 = j11;
                                    y0iVar.v = str2;
                                    y0iVar.w = null;
                                    y0iVar.y = j7;
                                    y0iVar.z = j8;
                                    y0iVar.A = j6;
                                    y0iVar.D = 4;
                                    if (mv9Var.b(listN, jA, y0iVar) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                            } catch (Exception e15) {
                                e = e15;
                                jc3Var = jc3Var4;
                                j7 = j4;
                                str2 = str3;
                                j8 = j5;
                            }
                        } catch (Exception e16) {
                            e = e16;
                            jc3Var = jc3Var4;
                            j6 = j3;
                            j7 = j4;
                            str2 = str3;
                            j8 = j5;
                            leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                            listN2 = bn1.N(str2);
                            Set set13 = rl9.c;
                            jA2 = rl9.a(j7, j6, q);
                            y0iVar.v = null;
                            y0iVar.w = null;
                            y0iVar.x = null;
                            y0iVar.y = j7;
                            y0iVar.z = j8;
                            y0iVar.A = j6;
                            y0iVar.D = 5;
                            if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                                return jc3Var;
                            }
                            return woi.a;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        j5 = j2;
                        jc3Var = jc3Var4;
                        j6 = j3;
                        j7 = j4;
                        str2 = str3;
                        j8 = j5;
                        leg.X0(str4, null, cg5.n("Failed to refresh metadata for movie ", str2, ": ", e.getMessage()), false);
                        listN2 = bn1.N(str2);
                        Set set14 = rl9.c;
                        jA2 = rl9.a(j7, j6, q);
                        y0iVar.v = null;
                        y0iVar.w = null;
                        y0iVar.x = null;
                        y0iVar.y = j7;
                        y0iVar.z = j8;
                        y0iVar.A = j6;
                        y0iVar.D = 5;
                        if (mv9Var.b(listN2, jA2, y0iVar) == jc3Var) {
                            return jc3Var;
                        }
                        return woi.a;
                    }
                } catch (Exception e18) {
                    e = e18;
                    j4 = j;
                }
            }
            return woi.a;
        } catch (CancellationException e19) {
            throw e19;
        }
    }

    public final Object e(int i, ojg ojgVar) {
        if (i > 0) {
            long j = ((long) i) * 10000;
            if (j > 60000) {
                j = 60000;
            }
            Object objP = bf3.p(j, ojgVar);
            if (objP == jc3.q) {
                return objP;
            }
        }
        return woi.a;
    }
}
