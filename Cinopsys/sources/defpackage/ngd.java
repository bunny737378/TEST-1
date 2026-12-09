package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ngd {
    public boolean a;
    public boolean b;
    public final tp3 c;
    public final ygd d;
    public final List e;
    public final t43 f;

    public ngd(tp3 tp3Var, ygd ygdVar, hi1 hi1Var) {
        t43 t43VarK;
        String str = tp3Var.b;
        this.c = tp3Var;
        this.d = ygdVar;
        this.e = tp3Var.d;
        djd djdVar = tp3Var.l;
        if (djdVar.n()) {
            t43VarK = new o6b(f(djdVar, str == null ? ":memory:" : str), hi1Var);
        } else if (str == null) {
            t43VarK = ez1.L(f(djdVar, ":memory:"));
        } else {
            u43 u43Var = tp3Var.m;
            if (u43Var instanceof bsf) {
                t43VarK = ez1.L(f(djdVar, str));
            } else {
                if (!(u43Var instanceof s2a)) {
                    qp3.c();
                    throw null;
                }
                t43VarK = ez1.K(f(djdVar, str));
            }
        }
        this.f = t43VarK;
    }

    public static woi c(bjd bjdVar) {
        jjd jjdVarF0 = bjdVar.f0("PRAGMA busy_timeout");
        try {
            jjdVarF0.Z();
            long j = jjdVarF0.getLong(0);
            bv3.l(jjdVarF0, null);
            woi woiVar = woi.a;
            if (j < 3000) {
                ick.Q(bjdVar, "PRAGMA busy_timeout = 3000");
            }
            return woiVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:40:0x0106 A[PHI: r8 r9 r10 r11
      0x0106: PHI (r8v12 ??) = (r8v26 ??), (r8v27 ??) binds: [B:39:0x0104, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r9v9 int) = (r9v6 int), (r9v10 int) binds: [B:39:0x0104, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r10v11 bjd) = (r10v9 bjd), (r10v12 bjd) binds: [B:39:0x0104, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r11v9 ngd) = (r11v7 ngd), (r11v10 ngd) binds: [B:39:0x0104, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0118  */
    /* JADX WARN: Code duplicated, block: B:47:0x0123  */
    /* JADX WARN: Code duplicated, block: B:49:0x012b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148 A[PHI: r8 r9
      0x0148: PHI (r8v22 bjd) = (r8v20 bjd), (r8v23 bjd) binds: [B:53:0x0146, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0148: PHI (r9v21 ngd) = (r9v19 ngd), (r9v23 ngd) binds: [B:53:0x0146, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0158  */
    /* JADX WARN: Code duplicated, block: B:59:0x017d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[LOOP:0: B:28:0x00ba->B:63:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0115, code lost:
    
        if (r11.n(r10, r0) == r5) goto L56;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0158, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11, types: [int] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r8v12, types: [byte] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7, types: [byte] */
    /* JADX WARN: Type inference failed for: r8v9, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object l(defpackage.ngd r8, defpackage.bjd r9, int r10, int r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngd.l(ngd, bjd, int, int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[Catch: all -> 0x00f3, TRY_LEAVE, TryCatch #2 {all -> 0x00f3, blocks: (B:37:0x00b6, B:39:0x00bc), top: B:90:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107 A[Catch: all -> 0x014c, PHI: r1
      0x0107: PHI (r1v12 bjd) = (r1v4 bjd), (r1v14 bjd) binds: [B:55:0x0105, B:23:0x006f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #4 {all -> 0x014c, blocks: (B:15:0x0050, B:18:0x005d, B:62:0x0125, B:21:0x006a, B:58:0x0114, B:60:0x011a, B:65:0x0134, B:66:0x014b, B:56:0x0107), top: B:94:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0114 A[Catch: all -> 0x014c, PHI: r0 r1 r2
      0x0114: PHI (r0v17 ngd) = (r0v0 ngd), (r0v20 ngd) binds: [B:57:0x0112, B:21:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0114: PHI (r1v15 bjd) = (r1v12 bjd), (r1v17 bjd) binds: [B:57:0x0112, B:21:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0114: PHI (r2v23 java.lang.Object) = (r2v22 java.lang.Object), (r2v1 java.lang.Object) binds: [B:57:0x0112, B:21:0x006a] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x014c, blocks: (B:15:0x0050, B:18:0x005d, B:62:0x0125, B:21:0x006a, B:58:0x0114, B:60:0x011a, B:65:0x0134, B:66:0x014b, B:56:0x0107), top: B:94:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x011a A[Catch: all -> 0x014c, TryCatch #4 {all -> 0x014c, blocks: (B:15:0x0050, B:18:0x005d, B:62:0x0125, B:21:0x006a, B:58:0x0114, B:60:0x011a, B:65:0x0134, B:66:0x014b, B:56:0x0107), top: B:94:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0125 A[Catch: all -> 0x014c, PHI: r0 r1
      0x0125: PHI (r0v21 ngd) = (r0v17 ngd), (r0v24 ngd) binds: [B:61:0x0123, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r1v18 bjd) = (r1v15 bjd), (r1v20 bjd) binds: [B:61:0x0123, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x014c, blocks: (B:15:0x0050, B:18:0x005d, B:62:0x0125, B:21:0x006a, B:58:0x0114, B:60:0x011a, B:65:0x0134, B:66:0x014b, B:56:0x0107), top: B:94:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0134 A[Catch: all -> 0x014c, TryCatch #4 {all -> 0x014c, blocks: (B:15:0x0050, B:18:0x005d, B:62:0x0125, B:21:0x006a, B:58:0x0114, B:60:0x011a, B:65:0x0134, B:66:0x014b, B:56:0x0107), top: B:94:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0169 A[PHI: r0 r1
      0x0169: PHI (r0v4 java.lang.Object) = (r0v3 java.lang.Object), (r0v3 java.lang.Object), (r0v27 java.lang.Object) binds: [B:70:0x0156, B:72:0x0167, B:13:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0169: PHI (r1v2 bjd) = (r1v1 bjd), (r1v1 bjd), (r1v25 bjd) binds: [B:70:0x0156, B:72:0x0167, B:13:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x016f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0130, code lost:
    
        if (r0.n(r1, r6) != r11) goto L64;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0134, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.bjd r17, defpackage.la3 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngd.a(bjd, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(bjd bjdVar, la3 la3Var) {
        ud1 ud1Var;
        if (la3Var instanceof ud1) {
            ud1Var = (ud1) la3Var;
            int i = ud1Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ud1Var.y = i - Integer.MIN_VALUE;
            } else {
                ud1Var = new ud1(this, la3Var);
            }
        } else {
            ud1Var = new ud1(this, la3Var);
        }
        Object obj = ud1Var.w;
        int i2 = ud1Var.y;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            ud1Var.v = bjdVar;
            ud1Var.y = 1;
            c(bjdVar);
            if (woiVar != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            bjdVar = ud1Var.v;
            d26.N(obj);
        } else if (i2 == 2) {
            bjdVar = ud1Var.v;
            d26.N(obj);
            ud1Var.v = null;
            ud1Var.y = 3;
            if (this.d.c(bjdVar, ud1Var) != jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woiVar;
        ud1Var.v = bjdVar;
        ud1Var.y = 2;
        e(bjdVar);
        if (woiVar != jc3Var) {
            ud1Var.v = null;
            ud1Var.y = 3;
            if (this.d.c(bjdVar, ud1Var) != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac A[PHI: r11
      0x00ac: PHI (r11v12 ??) = (r11v9 ??), (r11v14 ??) binds: [B:34:0x00aa, B:26:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6 A[PHI: r11
      0x00b6: PHI (r11v15 ??) = (r11v44 ??), (r11v45 ??) binds: [B:36:0x00b4, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd A[Catch: all -> 0x011e, TRY_ENTER, TryCatch #3 {all -> 0x011e, blocks: (B:45:0x00dd, B:48:0x00ec), top: B:87:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec A[Catch: all -> 0x011e, TRY_LEAVE, TryCatch #3 {all -> 0x011e, blocks: (B:45:0x00dd, B:48:0x00ec), top: B:87:0x00db }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x013e A[PHI: r0 r11
      0x013e: PHI (r0v5 ??) = (r0v15 ??), (r0v16 ??), (r0v17 ??) binds: [B:61:0x012a, B:63:0x013c, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r11v6 ??) = (r11v37 ??), (r11v38 ??), (r11v39 ??) binds: [B:61:0x012a, B:63:0x013c, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:70:0x0155  */
    /* JADX WARN: Code duplicated, block: B:71:0x0156 A[PHI: r11
      0x0156: PHI (r11v5 ??) = (r11v8 ??), (r11v40 ??) binds: [B:70:0x0155, B:40:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f7, code lost:
    
        if (l(r10, r3, r11, r0, r2) != r6) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0117, code lost:
    
        if (r5 != r6) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [bjd] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [bjd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [bjd] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, ngd] */
    /* JADX WARN: Type inference failed for: r11v0, types: [bjd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12, types: [bjd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14, types: [bjd] */
    /* JADX WARN: Type inference failed for: r11v15, types: [bjd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [bjd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30, types: [ngd] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v5, types: [bjd] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [bjd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v23, types: [ngd] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [bjd, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.bjd r11, defpackage.la3 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngd.d(bjd, la3):java.lang.Object");
    }

    public final woi e(bjd bjdVar) {
        rgd rgdVar = this.c.e;
        rgd rgdVar2 = rgd.t;
        woi woiVar = woi.a;
        if (rgdVar == rgdVar2) {
            ick.Q(bjdVar, "PRAGMA synchronous = NORMAL");
            return woiVar;
        }
        ick.Q(bjdVar, "PRAGMA synchronous = FULL");
        return woiVar;
    }

    public final wd1 f(djd djdVar, String str) {
        djdVar.getClass();
        str.getClass();
        return new wd1((Object) this, (Object) djdVar, (Object) str, (ja3) null, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(bjd bjdVar, la3 la3Var) {
        xd1 xd1Var;
        Iterator itListIterator;
        if (la3Var instanceof xd1) {
            xd1Var = (xd1) la3Var;
            int i = xd1Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                xd1Var.z = i - Integer.MIN_VALUE;
            } else {
                xd1Var = new xd1(this, la3Var);
            }
        } else {
            xd1Var = new xd1(this, la3Var);
        }
        Object obj = xd1Var.x;
        int i2 = xd1Var.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            if (!this.c.k) {
                xd1Var.z = 3;
                this.d.b(bjdVar);
                return woiVar == jc3Var ? jc3Var : woiVar;
            }
            jjd jjdVarF0 = bjdVar.f0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                pw7 pw7VarW = bn1.w();
                while (jjdVarF0.Z()) {
                    String strL = jjdVarF0.L(0);
                    if (!edg.E0(strL, "sqlite_", false) && !strL.equals("android_metadata")) {
                        pw7VarW.add(new k3b(strL, Boolean.valueOf(e77.i(jjdVarF0.L(1), "view"))));
                    }
                }
                pw7 pw7VarN = bn1.n(pw7VarW);
                bv3.l(jjdVarF0, null);
                itListIterator = pw7VarN.listIterator(0);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    bv3.l(jjdVarF0, th);
                    throw th2;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            itListIterator = xd1Var.w;
            bjdVar = xd1Var.v;
            d26.N(obj);
        }
        while (itListIterator.hasNext()) {
            k3b k3bVar = (k3b) itListIterator.next();
            String str = (String) k3bVar.q;
            if (((Boolean) k3bVar.t).booleanValue()) {
                String strP = lra.p("DROP VIEW IF EXISTS `", str, "`");
                xd1Var.v = bjdVar;
                xd1Var.w = itListIterator;
                xd1Var.z = 1;
                ick.Q(bjdVar, strP);
                if (woiVar == jc3Var) {
                }
            } else {
                String strP2 = lra.p("DROP TABLE IF EXISTS `", str, "`");
                xd1Var.v = bjdVar;
                xd1Var.w = itListIterator;
                xd1Var.z = 2;
                ick.Q(bjdVar, strP2);
                if (woiVar == jc3Var) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(bjd bjdVar, la3 la3Var) {
        yd1 yd1Var;
        Iterator it;
        if (la3Var instanceof yd1) {
            yd1Var = (yd1) la3Var;
            int i = yd1Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yd1Var.z = i - Integer.MIN_VALUE;
            } else {
                yd1Var = new yd1(this, la3Var);
            }
        } else {
            yd1Var = new yd1(this, la3Var);
        }
        Object obj = yd1Var.x;
        int i2 = yd1Var.z;
        if (i2 == 0) {
            d26.N(obj);
            it = this.e.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = yd1Var.w;
            bjdVar = yd1Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            yp3 yp3Var = (yp3) it.next();
            yd1Var.v = bjdVar;
            yd1Var.w = it;
            yd1Var.z = 1;
            Object objA = yp3Var.a(yd1Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(bjd bjdVar, la3 la3Var) {
        zd1 zd1Var;
        Iterator it;
        if (la3Var instanceof zd1) {
            zd1Var = (zd1) la3Var;
            int i = zd1Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                zd1Var.z = i - Integer.MIN_VALUE;
            } else {
                zd1Var = new zd1(this, la3Var);
            }
        } else {
            zd1Var = new zd1(this, la3Var);
        }
        Object obj = zd1Var.x;
        int i2 = zd1Var.z;
        if (i2 == 0) {
            d26.N(obj);
            it = this.e.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = zd1Var.w;
            bjdVar = zd1Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            yp3 yp3Var = (yp3) it.next();
            zd1Var.v = bjdVar;
            zd1Var.w = it;
            zd1Var.z = 1;
            Object objB = yp3Var.b(zd1Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(bjd bjdVar, la3 la3Var) {
        ae1 ae1Var;
        Iterator it;
        woi woiVar;
        jc3 jc3Var;
        if (la3Var instanceof ae1) {
            ae1Var = (ae1) la3Var;
            int i = ae1Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ae1Var.z = i - Integer.MIN_VALUE;
            } else {
                ae1Var = new ae1(this, la3Var);
            }
        } else {
            ae1Var = new ae1(this, la3Var);
        }
        Object obj = ae1Var.x;
        int i2 = ae1Var.z;
        if (i2 == 0) {
            d26.N(obj);
            it = this.e.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = ae1Var.w;
            bjdVar = ae1Var.v;
            d26.N(obj);
        }
        do {
            boolean zHasNext = it.hasNext();
            woiVar = woi.a;
            if (!zHasNext) {
                return woiVar;
            }
            yp3 yp3Var = (yp3) it.next();
            ae1Var.v = bjdVar;
            ae1Var.w = it;
            ae1Var.z = 1;
            yp3Var.getClass();
            jc3Var = jc3.q;
        } while (woiVar != jc3Var);
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae A[PHI: r1
      0x00ae: PHI (r1v7 bjd) = (r1v5 bjd), (r1v9 bjd) binds: [B:30:0x0090, B:36:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1 A[PHI: r13
      0x00c1: PHI (r13v17 bjd) = (r13v15 bjd), (r13v18 bjd) binds: [B:43:0x00bf, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(bjd bjdVar, la3 la3Var) {
        be1 be1Var;
        boolean zBooleanValue;
        bjd bjdVar2;
        boolean z;
        bjd bjdVar3;
        bjd bjdVar4;
        xgd xgdVar;
        if (la3Var instanceof be1) {
            be1Var = (be1) la3Var;
            int i = be1Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                be1Var.z = i - Integer.MIN_VALUE;
            } else {
                be1Var = new be1(this, la3Var);
            }
        } else {
            be1Var = new be1(this, la3Var);
        }
        Object objValueOf = be1Var.x;
        int i2 = be1Var.z;
        Object obj = woi.a;
        ygd ygdVar = this.d;
        Object obj2 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objValueOf);
                be1Var.v = bjdVar;
                be1Var.z = 1;
                jjd jjdVarF0 = bjdVar.f0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
                try {
                    objValueOf = Boolean.valueOf(jjdVarF0.Z() && jjdVarF0.getLong(0) == 0);
                    bv3.l(jjdVarF0, null);
                    if (objValueOf != obj2) {
                        zBooleanValue = ((Boolean) objValueOf).booleanValue();
                        be1Var.v = bjdVar;
                        be1Var.w = zBooleanValue;
                        be1Var.z = 2;
                        ygdVar.a(bjdVar);
                        if (obj != obj2) {
                            bjdVar2 = bjdVar;
                            z = zBooleanValue;
                            if (z) {
                                be1Var.v = bjdVar2;
                                be1Var.z = 4;
                                if (n(bjdVar2, be1Var) != obj2) {
                                    bjdVar4 = bjdVar2;
                                    be1Var.v = bjdVar4;
                                    be1Var.z = 5;
                                    if (obj != obj2) {
                                        be1Var.v = null;
                                        be1Var.z = 6;
                                        if (h(bjdVar4, be1Var) == obj2) {
                                            return obj;
                                        }
                                    }
                                }
                            } else {
                                be1Var.v = bjdVar2;
                                be1Var.z = 3;
                                objValueOf = ygdVar.e(bjdVar2, be1Var);
                                if (objValueOf != obj2) {
                                    bjdVar3 = bjdVar2;
                                    xgdVar = (xgd) objValueOf;
                                    if (xgdVar.a) {
                                        vbd.n("Pre-packaged database has an invalid schema: ", xgdVar.b);
                                        return null;
                                    }
                                    bjdVar2 = bjdVar3;
                                    be1Var.v = bjdVar2;
                                    be1Var.z = 4;
                                    if (n(bjdVar2, be1Var) != obj2) {
                                        bjdVar4 = bjdVar2;
                                        be1Var.v = bjdVar4;
                                        be1Var.z = 5;
                                        if (obj != obj2) {
                                            be1Var.v = null;
                                            be1Var.z = 6;
                                            if (h(bjdVar4, be1Var) == obj2) {
                                                return obj;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return obj2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        bv3.l(jjdVarF0, th);
                        throw th2;
                    }
                }
            case 1:
                bjdVar = be1Var.v;
                d26.N(objValueOf);
                zBooleanValue = ((Boolean) objValueOf).booleanValue();
                be1Var.v = bjdVar;
                be1Var.w = zBooleanValue;
                be1Var.z = 2;
                ygdVar.a(bjdVar);
                if (obj != obj2) {
                    bjdVar2 = bjdVar;
                    z = zBooleanValue;
                    if (z) {
                        be1Var.v = bjdVar2;
                        be1Var.z = 3;
                        objValueOf = ygdVar.e(bjdVar2, be1Var);
                        if (objValueOf != obj2) {
                            bjdVar3 = bjdVar2;
                            xgdVar = (xgd) objValueOf;
                            if (xgdVar.a) {
                                vbd.n("Pre-packaged database has an invalid schema: ", xgdVar.b);
                                return null;
                            }
                            bjdVar2 = bjdVar3;
                            be1Var.v = bjdVar2;
                            be1Var.z = 4;
                            if (n(bjdVar2, be1Var) != obj2) {
                                bjdVar4 = bjdVar2;
                                be1Var.v = bjdVar4;
                                be1Var.z = 5;
                                if (obj != obj2) {
                                    be1Var.v = null;
                                    be1Var.z = 6;
                                    if (h(bjdVar4, be1Var) == obj2) {
                                        return obj;
                                    }
                                }
                            }
                        }
                    } else {
                        be1Var.v = bjdVar2;
                        be1Var.z = 4;
                        if (n(bjdVar2, be1Var) != obj2) {
                            bjdVar4 = bjdVar2;
                            be1Var.v = bjdVar4;
                            be1Var.z = 5;
                            if (obj != obj2) {
                                be1Var.v = null;
                                be1Var.z = 6;
                                if (h(bjdVar4, be1Var) == obj2) {
                                    return obj;
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 2:
                z = be1Var.w;
                bjdVar2 = be1Var.v;
                d26.N(objValueOf);
                if (z) {
                    be1Var.v = bjdVar2;
                    be1Var.z = 3;
                    objValueOf = ygdVar.e(bjdVar2, be1Var);
                    if (objValueOf != obj2) {
                        bjdVar3 = bjdVar2;
                        xgdVar = (xgd) objValueOf;
                        if (xgdVar.a) {
                            vbd.n("Pre-packaged database has an invalid schema: ", xgdVar.b);
                            return null;
                        }
                        bjdVar2 = bjdVar3;
                        be1Var.v = bjdVar2;
                        be1Var.z = 4;
                        if (n(bjdVar2, be1Var) != obj2) {
                            bjdVar4 = bjdVar2;
                            be1Var.v = bjdVar4;
                            be1Var.z = 5;
                            if (obj != obj2) {
                                be1Var.v = null;
                                be1Var.z = 6;
                                if (h(bjdVar4, be1Var) == obj2) {
                                    return obj;
                                }
                            }
                        }
                    }
                } else {
                    be1Var.v = bjdVar2;
                    be1Var.z = 4;
                    if (n(bjdVar2, be1Var) != obj2) {
                        bjdVar4 = bjdVar2;
                        be1Var.v = bjdVar4;
                        be1Var.z = 5;
                        if (obj != obj2) {
                            be1Var.v = null;
                            be1Var.z = 6;
                            if (h(bjdVar4, be1Var) == obj2) {
                                return obj;
                            }
                        }
                    }
                }
                return obj2;
            case 3:
                bjdVar3 = be1Var.v;
                d26.N(objValueOf);
                xgdVar = (xgd) objValueOf;
                if (xgdVar.a) {
                    vbd.n("Pre-packaged database has an invalid schema: ", xgdVar.b);
                    return null;
                }
                bjdVar2 = bjdVar3;
                be1Var.v = bjdVar2;
                be1Var.z = 4;
                if (n(bjdVar2, be1Var) != obj2) {
                    bjdVar4 = bjdVar2;
                    be1Var.v = bjdVar4;
                    be1Var.z = 5;
                    if (obj != obj2) {
                        be1Var.v = null;
                        be1Var.z = 6;
                        if (h(bjdVar4, be1Var) == obj2) {
                            return obj;
                        }
                    }
                }
                return obj2;
            case 4:
                bjdVar4 = be1Var.v;
                d26.N(objValueOf);
                be1Var.v = bjdVar4;
                be1Var.z = 5;
                if (obj != obj2) {
                    be1Var.v = null;
                    be1Var.z = 6;
                    if (h(bjdVar4, be1Var) == obj2) {
                        return obj;
                    }
                }
                return obj2;
            case 5:
                bjdVar4 = be1Var.v;
                d26.N(objValueOf);
                be1Var.v = null;
                be1Var.z = 6;
                if (h(bjdVar4, be1Var) == obj2) {
                    return obj2;
                }
                return obj;
            case 6:
                d26.N(objValueOf);
                return obj;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (j(r8, r0) == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.bjd r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.de1
            if (r0 == 0) goto L13
            r0 = r9
            de1 r0 = (defpackage.de1) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            de1 r0 = new de1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r5) goto L3a
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.d26.N(r9)
            goto L64
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L34:
            bjd r8 = r0.v
            defpackage.d26.N(r9)
            goto L59
        L3a:
            bjd r8 = r0.v
            defpackage.d26.N(r9)
            goto L4d
        L40:
            defpackage.d26.N(r9)
            r0.v = r8
            r0.y = r5
            java.lang.Object r9 = r7.a(r8, r0)
            if (r9 == r6) goto L63
        L4d:
            r0.v = r8
            r0.y = r4
            ygd r9 = r7.d
            java.lang.Object r9 = r9.c(r8, r0)
            if (r9 == r6) goto L63
        L59:
            r0.v = r2
            r0.y = r3
            java.lang.Object r8 = r7.j(r8, r0)
            if (r8 != r6) goto L64
        L63:
            return r6
        L64:
            r7.a = r5
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngd.m(bjd, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(bjd bjdVar, la3 la3Var) {
        fe1 fe1Var;
        if (la3Var instanceof fe1) {
            fe1Var = (fe1) la3Var;
            int i = fe1Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                fe1Var.y = i - Integer.MIN_VALUE;
            } else {
                fe1Var = new fe1(this, la3Var);
            }
        } else {
            fe1Var = new fe1(this, la3Var);
        }
        Object obj = fe1Var.w;
        int i2 = fe1Var.y;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            fe1Var.v = bjdVar;
            fe1Var.y = 1;
            ick.Q(bjdVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            if (woiVar != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bjdVar = fe1Var.v;
        d26.N(obj);
        String strK = p7b.K(this.d.b);
        fe1Var.v = null;
        fe1Var.y = 2;
        ick.Q(bjdVar, strK);
        return woiVar == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(boolean z, ut5 ut5Var, la3 la3Var) {
        mgd mgdVar;
        if (la3Var instanceof mgd) {
            mgdVar = (mgd) la3Var;
            int i = mgdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mgdVar.x = i - Integer.MIN_VALUE;
            } else {
                mgdVar = new mgd(this, la3Var);
            }
        } else {
            mgdVar = new mgd(this, la3Var);
        }
        Object objS = mgdVar.v;
        int i2 = mgdVar.x;
        try {
            if (i2 == 0) {
                d26.N(objS);
                t43 t43Var = this.f;
                mgdVar.x = 1;
                objS = t43Var.s(z, ut5Var, mgdVar);
                jc3 jc3Var = jc3.q;
                if (objS == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objS);
            }
            return objS;
        } catch (Throwable th) {
            throw th;
        }
    }
}
