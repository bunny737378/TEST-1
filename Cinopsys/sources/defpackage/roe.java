package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class roe extends r3 implements c4a, rg5, gu5 {
    public long A;
    public long B;
    public int C;
    public int D;
    public final int w;
    public final int x;
    public final hp1 y;
    public Object[] z;

    public roe(int i, int i2, hp1 hp1Var) {
        this.w = i;
        this.x = i2;
        this.y = hp1Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: all -> 0x00af, TRY_ENTER, TryCatch #2 {all -> 0x00af, blocks: (B:15:0x002f, B:30:0x0072, B:33:0x007c, B:37:0x008f, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:20:0x0042), top: B:55:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:15:0x002f, B:30:0x0072, B:33:0x007c, B:37:0x008f, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:20:0x0042), top: B:55:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [sg5] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [r3] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [roe] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [sg5] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [s3] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [toe] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [toe] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a8 -> B:44:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:61:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void n(defpackage.roe r8, defpackage.sg5 r9, defpackage.ja3 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.qoe
            if (r0 == 0) goto L13
            r0 = r10
            qoe r0 = (defpackage.qoe) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            qoe r0 = new qoe
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.z
            int r1 = r0.B
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L56
            r8 = 1
            if (r1 == r8) goto L46
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            u97 r8 = r0.y
            toe r9 = r0.x
            sg5 r1 = r0.w
            roe r4 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> Laf
            goto Lab
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return
        L3a:
            u97 r8 = r0.y
            toe r9 = r0.x
            sg5 r1 = r0.w
            roe r4 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> Laf
            goto L72
        L46:
            toe r9 = r0.x
            sg5 r8 = r0.w
            roe r1 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L52
            r10 = r8
            r8 = r1
            goto L62
        L52:
            r8 = move-exception
            r4 = r1
            goto Lb4
        L56:
            defpackage.d26.N(r10)
            s3 r10 = r8.d()
            toe r10 = (defpackage.toe) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L62:
            yb3 r1 = r0.t     // Catch: java.lang.Throwable -> Lb1
            r1.getClass()     // Catch: java.lang.Throwable -> Lb1
            akd r4 = defpackage.akd.H     // Catch: java.lang.Throwable -> Lb1
            wb3 r1 = r1.R(r4)     // Catch: java.lang.Throwable -> Lb1
            u97 r1 = (defpackage.u97) r1     // Catch: java.lang.Throwable -> Lb1
        L6f:
            r4 = r8
            r8 = r1
            r1 = r10
        L72:
            java.lang.Object r10 = r4.v(r9)     // Catch: java.lang.Throwable -> Laf
            mu5 r5 = defpackage.soe.a     // Catch: java.lang.Throwable -> Laf
            jc3 r6 = defpackage.jc3.q
            if (r10 != r5) goto L8d
            r0.v = r4     // Catch: java.lang.Throwable -> Laf
            r0.w = r1     // Catch: java.lang.Throwable -> Laf
            r0.x = r9     // Catch: java.lang.Throwable -> Laf
            r0.y = r8     // Catch: java.lang.Throwable -> Laf
            r0.B = r3     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r10 = r4.i(r9, r0)     // Catch: java.lang.Throwable -> Laf
            if (r10 != r6) goto L72
            goto Laa
        L8d:
            if (r8 == 0) goto L9a
            boolean r5 = r8.c()     // Catch: java.lang.Throwable -> Laf
            if (r5 != 0) goto L9a
            java.util.concurrent.CancellationException r8 = r8.z()     // Catch: java.lang.Throwable -> Laf
            throw r8     // Catch: java.lang.Throwable -> Laf
        L9a:
            r0.v = r4     // Catch: java.lang.Throwable -> Laf
            r0.w = r1     // Catch: java.lang.Throwable -> Laf
            r0.x = r9     // Catch: java.lang.Throwable -> Laf
            r0.y = r8     // Catch: java.lang.Throwable -> Laf
            r0.B = r2     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r10 = r1.m(r10, r0)     // Catch: java.lang.Throwable -> Laf
            if (r10 != r6) goto Lab
        Laa:
            return
        Lab:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L6f
        Laf:
            r8 = move-exception
            goto Lb4
        Lb1:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb4:
            r4.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roe.n(roe, sg5, ja3):void");
    }

    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) throws Throwable {
        n(this, sg5Var, ja3Var);
        return jc3.q;
    }

    @Override // defpackage.gu5
    public final rg5 b(yb3 yb3Var, int i, hp1 hp1Var) {
        return soe.b(this, yb3Var, i, hp1Var);
    }

    public final Object i(toe toeVar, ja3 ja3Var) {
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        synchronized (this) {
            if (u(toeVar) < 0) {
                toeVar.b = fy1Var;
            } else {
                fy1Var.f(woi.a);
            }
        }
        Object objT = fy1Var.t();
        return objT == jc3.q ? objT : woi.a;
    }

    public final void j() {
        if (this.x != 0 || this.D > 1) {
            Object[] objArr = this.z;
            objArr.getClass();
            while (this.D > 0) {
                long jR = r();
                int i = this.C;
                int i2 = this.D;
                if (objArr[((int) ((jR + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != soe.a) {
                    return;
                }
                this.D = i2 - 1;
                soe.c(objArr, r() + ((long) (this.C + this.D)), null);
            }
        }
    }

    @Override // defpackage.c4a
    public final void k() throws Throwable {
        roe roeVar;
        synchronized (this) {
            try {
                roeVar = this;
                try {
                    roeVar.w(r() + ((long) this.C), this.B, r() + ((long) this.C), r() + ((long) this.C) + ((long) this.D));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                roeVar = this;
            }
        }
    }

    @Override // defpackage.c4a
    public final boolean l(Object obj) {
        int i;
        boolean z;
        ja3[] ja3VarArrQ = s06.b;
        synchronized (this) {
            if (t(obj)) {
                ja3VarArrQ = q(ja3VarArrQ);
                z = true;
            } else {
                z = false;
            }
        }
        for (ja3 ja3Var : ja3VarArrQ) {
            if (ja3Var != null) {
                ja3Var.f(woi.a);
            }
        }
        return z;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) throws Throwable {
        roe roeVar;
        Throwable th;
        ja3[] ja3VarArrQ;
        poe poeVar;
        if (l(obj)) {
            return woi.a;
        }
        byte b = 1;
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        ja3[] ja3VarArrQ2 = s06.b;
        synchronized (this) {
            try {
                if (t(obj)) {
                    try {
                        fy1Var.f(woi.a);
                        ja3VarArrQ = q(ja3VarArrQ2);
                        poeVar = null;
                        roeVar = this;
                    } catch (Throwable th2) {
                        th = th2;
                        roeVar = this;
                        throw th;
                    }
                } else {
                    try {
                        roeVar = this;
                        try {
                            poe poeVar2 = new poe(roeVar, r() + ((long) (this.C + this.D)), obj, fy1Var);
                            roeVar.p(poeVar2);
                            roeVar.D++;
                            if (roeVar.x == 0) {
                                ja3VarArrQ2 = roeVar.q(ja3VarArrQ2);
                            }
                            ja3VarArrQ = ja3VarArrQ2;
                            poeVar = poeVar2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        roeVar = this;
                        th = th4;
                        throw th;
                    }
                }
                if (poeVar != null) {
                    fy1Var.z(new zx1(poeVar, b));
                }
                for (ja3 ja3Var2 : ja3VarArrQ) {
                    if (ja3Var2 != null) {
                        ja3Var2.f(woi.a);
                    }
                }
                Object objT = fy1Var.t();
                jc3 jc3Var = jc3.q;
                if (objT != jc3Var) {
                    objT = woi.a;
                }
                return objT == jc3Var ? objT : woi.a;
            } catch (Throwable th5) {
                th = th5;
                roeVar = this;
            }
        }
    }

    public final void o() {
        s3[] s3VarArr;
        Object[] objArr = this.z;
        objArr.getClass();
        soe.c(objArr, r(), null);
        this.C--;
        long jR = r() + 1;
        if (this.A < jR) {
            this.A = jR;
        }
        if (this.B < jR) {
            if (this.t != 0 && (s3VarArr = this.q) != null) {
                for (s3 s3Var : s3VarArr) {
                    if (s3Var != null) {
                        toe toeVar = (toe) s3Var;
                        long j = toeVar.a;
                        if (0 <= j && j < jR) {
                            toeVar.a = jR;
                        }
                    }
                }
            }
            this.B = jR;
        }
    }

    public final void p(Object obj) {
        int i = this.C + this.D;
        Object[] objArrS = this.z;
        if (objArrS == null) {
            objArrS = s(null, 0, 2);
        } else if (i >= objArrS.length) {
            objArrS = s(objArrS, i, objArrS.length << 1);
        }
        soe.c(objArrS, r() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ja3[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final ja3[] q(ja3[] ja3VarArr) {
        s3[] s3VarArr;
        toe toeVar;
        fy1 fy1Var;
        int length = ja3VarArr.length;
        if (this.t != 0 && (s3VarArr = this.q) != null) {
            int length2 = s3VarArr.length;
            int i = 0;
            ja3VarArr = ja3VarArr;
            while (i < length2) {
                s3 s3Var = s3VarArr[i];
                if (s3Var != null && (fy1Var = (toeVar = (toe) s3Var).b) != null && u(toeVar) >= 0) {
                    int length3 = ja3VarArr.length;
                    ja3VarArr = ja3VarArr;
                    if (length >= length3) {
                        ja3VarArr = Arrays.copyOf((Object[]) ja3VarArr, Math.max(2, ja3VarArr.length << 1));
                    }
                    ((ja3[]) ja3VarArr)[length] = fy1Var;
                    toeVar.b = null;
                    length++;
                }
                i++;
                ja3VarArr = ja3VarArr;
            }
        }
        return (ja3[]) ja3VarArr;
    }

    public final long r() {
        return Math.min(this.B, this.A);
    }

    public final Object[] s(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            ds.r("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.z = objArr2;
        if (objArr != null) {
            long jR = r();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jR;
                soe.c(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    public final boolean t(Object obj) {
        int i;
        long jR;
        long j;
        int i2 = this.t;
        int i3 = this.w;
        if (i2 != 0) {
            int i4 = this.C;
            int i5 = this.x;
            if (i4 >= i5 && this.B <= this.A) {
                int iOrdinal = this.y.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        p(obj);
                        i = this.C + 1;
                        this.C = i;
                        if (i > i5) {
                            o();
                        }
                        jR = r() + ((long) this.C);
                        j = this.A;
                        if (((int) (jR - j)) > i3) {
                            w(1 + j, this.B, r() + ((long) this.C), r() + ((long) this.C) + ((long) this.D));
                        }
                    } else if (iOrdinal != 2) {
                        qp3.c();
                    }
                }
                return false;
            }
            p(obj);
            i = this.C + 1;
            this.C = i;
            if (i > i5) {
                o();
            }
            jR = r() + ((long) this.C);
            j = this.A;
            if (((int) (jR - j)) > i3) {
                w(1 + j, this.B, r() + ((long) this.C), r() + ((long) this.C) + ((long) this.D));
            }
        } else if (i3 != 0) {
            p(obj);
            int i6 = this.C + 1;
            this.C = i6;
            if (i6 > i3) {
                o();
            }
            this.B = r() + ((long) this.C);
            return true;
        }
        return true;
    }

    public final long u(toe toeVar) {
        long j = toeVar.a;
        if (j < r() + ((long) this.C) || (this.x <= 0 && j <= r() && this.D != 0)) {
            return j;
        }
        return -1L;
    }

    public final Object v(toe toeVar) {
        Object obj;
        ja3[] ja3VarArrX = s06.b;
        synchronized (this) {
            long jU = u(toeVar);
            if (jU < 0) {
                obj = soe.a;
            } else {
                long j = toeVar.a;
                Object[] objArr = this.z;
                objArr.getClass();
                Object obj2 = objArr[((int) jU) & (objArr.length - 1)];
                if (obj2 instanceof poe) {
                    obj2 = ((poe) obj2).u;
                }
                toeVar.a = jU + 1;
                Object obj3 = obj2;
                ja3VarArrX = x(j);
                obj = obj3;
            }
        }
        for (ja3 ja3Var : ja3VarArrX) {
            if (ja3Var != null) {
                ja3Var.f(woi.a);
            }
        }
        return obj;
    }

    public final void w(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jR = r(); jR < jMin; jR++) {
            Object[] objArr = this.z;
            objArr.getClass();
            soe.c(objArr, jR, null);
        }
        this.A = j;
        this.B = j2;
        this.C = (int) (j3 - jMin);
        this.D = (int) (j4 - j3);
    }

    public final ja3[] x(long j) {
        int i;
        long j2;
        ja3[] ja3VarArr;
        ja3[] ja3VarArr2;
        s3[] s3VarArr;
        ja3[] ja3VarArr3 = s06.b;
        if (j <= this.B) {
            long jR = r();
            long j3 = ((long) this.C) + jR;
            int i2 = this.x;
            if (i2 == 0 && this.D > 0) {
                j3++;
            }
            int i3 = 0;
            if (this.t != 0 && (s3VarArr = this.q) != null) {
                for (s3 s3Var : s3VarArr) {
                    if (s3Var != null) {
                        long j4 = ((toe) s3Var).a;
                        if (0 <= j4 && j4 < j3) {
                            j3 = j4;
                        }
                    }
                }
            }
            if (j3 > this.B) {
                long jR2 = r() + ((long) this.C);
                int i4 = this.t;
                int iMin = this.D;
                if (i4 > 0) {
                    iMin = Math.min(iMin, i2 - ((int) (jR2 - j3)));
                }
                long j5 = ((long) this.D) + jR2;
                mu5 mu5Var = soe.a;
                if (iMin > 0) {
                    ja3[] ja3VarArr4 = new ja3[iMin];
                    j2 = 1;
                    Object[] objArr = this.z;
                    objArr.getClass();
                    long j6 = jR2;
                    while (true) {
                        if (jR2 >= j5) {
                            ja3VarArr2 = ja3VarArr4;
                            i = i2;
                            break;
                        }
                        ja3VarArr2 = ja3VarArr4;
                        Object obj = objArr[((int) jR2) & (objArr.length - 1)];
                        if (obj != mu5Var) {
                            obj.getClass();
                            poe poeVar = (poe) obj;
                            int i5 = i3 + 1;
                            i = i2;
                            ja3VarArr2[i3] = poeVar.v;
                            soe.c(objArr, jR2, mu5Var);
                            soe.c(objArr, j6, poeVar.u);
                            j6++;
                            if (i5 >= iMin) {
                                break;
                            }
                            i3 = i5;
                        } else {
                            i = i2;
                        }
                        jR2++;
                        ja3VarArr4 = ja3VarArr2;
                        i2 = i;
                    }
                    jR2 = j6;
                    ja3VarArr = ja3VarArr2;
                } else {
                    i = i2;
                    j2 = 1;
                    ja3VarArr = ja3VarArr3;
                }
                long jMax = Math.max(this.A, Math.max(jR, jR2 - ((long) this.w)));
                if (i == 0 && jMax < j5) {
                    Object[] objArr2 = this.z;
                    objArr2.getClass();
                    if (e77.i(objArr2[((int) jMax) & (objArr2.length - 1)], mu5Var)) {
                        jR2 += j2;
                        jMax += j2;
                    }
                }
                long j7 = jR2;
                w(jMax, this.t == 0 ? j7 : j3, j7, j5);
                j();
                return ja3VarArr.length == 0 ? ja3VarArr : q(ja3VarArr);
            }
        }
        return ja3VarArr3;
    }
}
