package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class k6b implements sfi, sxc {
    public final hi1 a;
    public final bjd b;
    public final AtomicInteger c;
    public qfi d;

    public k6b(hi1 hi1Var, bjd bjdVar) {
        bjdVar.getClass();
        this.a = hi1Var;
        this.b = bjdVar;
        this.c = new AtomicInteger(0);
    }

    @Override // defpackage.sfi
    public final Object a(qfi qfiVar, ut5 ut5Var, ojg ojgVar) {
        return this.a.p(new wd1((Object) this, (Object) qfiVar, (Object) ut5Var, (ja3) null, (byte) 2), ojgVar);
    }

    @Override // defpackage.sxc
    public final Object b(om3 om3Var, ja3 ja3Var) {
        return om3Var.p(this.b, ja3Var);
    }

    @Override // defpackage.sfi
    public final Boolean c(ja3 ja3Var) {
        return Boolean.valueOf(this.d != null || this.b.P());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
    
        if (r10 == r6) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [k6b] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r9v2, types: [ut5] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // defpackage.zmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r8, defpackage.ut5 r9, defpackage.la3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.j6b
            if (r0 == 0) goto L13
            r0 = r10
            j6b r0 = (defpackage.j6b) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            j6b r0 = new j6b
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.x
            int r1 = r0.z
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L49
            if (r1 == r4) goto L3c
            if (r1 == r3) goto L38
            if (r1 != r2) goto L32
            java.lang.Object r7 = r0.v
            java.lang.AutoCloseable r7 = (java.lang.AutoCloseable) r7
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L8e
            goto L8a
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L38:
            defpackage.d26.N(r10)
            return r10
        L3c:
            ojg r8 = r0.w
            r9 = r8
            ut5 r9 = (defpackage.ut5) r9
            java.lang.Object r8 = r0.v
            java.lang.String r8 = (java.lang.String) r8
            defpackage.d26.N(r10)
            goto L5b
        L49:
            defpackage.d26.N(r10)
            r0.v = r8
            r10 = r9
            ojg r10 = (defpackage.ojg) r10
            r0.w = r10
            r0.z = r4
            java.lang.Boolean r10 = r7.c(r0)
            if (r10 == r6) goto L89
        L5b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L77
            wb5 r10 = new wb5
            r10.<init>(r7, r8, r9, r5)
            r0.v = r5
            r0.w = r5
            r0.z = r3
            hi1 r7 = r7.a
            java.lang.Object r7 = r7.p(r10, r0)
            if (r7 == r6) goto L89
            return r7
        L77:
            bjd r7 = r7.b
            jjd r7 = r7.f0(r8)
            r0.v = r7     // Catch: java.lang.Throwable -> L8e
            r0.w = r5     // Catch: java.lang.Throwable -> L8e
            r0.z = r2     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r10 = r9.p(r7, r0)     // Catch: java.lang.Throwable -> L8e
            if (r10 != r6) goto L8a
        L89:
            return r6
        L8a:
            defpackage.bv3.l(r7, r5)
            return r10
        L8e:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L90
        L90:
            r9 = move-exception
            defpackage.bv3.l(r7, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k6b.d(java.lang.String, ut5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(qfi qfiVar, ut5 ut5Var, la3 la3Var) {
        i6b i6bVar;
        qfi qfiVar2;
        ut5 ut5Var2;
        j1d j1dVar;
        o1d o1dVar;
        j1d j1dVar2;
        Object obj;
        oca ocaVar;
        ij0 ij0Var;
        if (la3Var instanceof i6b) {
            i6bVar = (i6b) la3Var;
            int i = i6bVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                i6bVar.z = i - Integer.MIN_VALUE;
            } else {
                i6bVar = new i6b(this, la3Var);
            }
        } else {
            i6bVar = new i6b(this, la3Var);
        }
        i6b i6bVar2 = i6bVar;
        Object objP = i6bVar2.x;
        int i2 = i6bVar2.z;
        byte b = 4;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objP);
                oca ocaVar2 = oca.t;
                sb2 sb2Var = new sb2(b, ja3Var, qfiVar, this);
                i6bVar2.v = qfiVar;
                i6bVar2.w = (Serializable) ut5Var;
                i6bVar2.z = 1;
                if (i53.T(ocaVar2, sb2Var, i6bVar2) != jc3Var) {
                    qfiVar2 = qfiVar;
                    ut5Var2 = ut5Var;
                }
                return jc3Var;
            }
            if (i2 == 1) {
                ut5 ut5Var3 = (ut5) i6bVar2.w;
                qfi qfiVar3 = (qfi) i6bVar2.v;
                d26.N(objP);
                ut5Var2 = ut5Var3;
                qfiVar2 = qfiVar3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        Object obj2 = i6bVar2.v;
                        d26.N(objP);
                        return obj2;
                    }
                    if (i2 != 5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) i6bVar2.v;
                    d26.N(objP);
                    throw th;
                }
                o1dVar = (o1d) i6bVar2.w;
                j1dVar = (j1d) i6bVar2.v;
                try {
                    d26.N(objP);
                    obj = objP;
                    ocaVar = oca.t;
                    ij0Var = new ij0(this, j1dVar, o1dVar, ja3Var, (byte) 6);
                    i6bVar2.v = obj;
                    i6bVar2.w = null;
                    i6bVar2.z = 3;
                    if (i53.T(ocaVar, ij0Var, i6bVar2) != jc3Var) {
                        return obj;
                    }
                    return jc3Var;
                } catch (Throwable th2) {
                    th = th2;
                    j1dVar2 = j1dVar;
                    try {
                        j1dVar2.q = false;
                        o1dVar.q = th;
                        throw th;
                    } catch (Throwable th3) {
                        oca ocaVar3 = oca.t;
                        ij0 ij0Var2 = new ij0(this, j1dVar2, o1dVar, ja3Var, (byte) 6);
                        i6bVar2.v = th3;
                        i6bVar2.w = null;
                        i6bVar2.z = 5;
                        if (i53.T(ocaVar3, ij0Var2, i6bVar2) != jc3Var) {
                            throw th3;
                        }
                    }
                }
            }
            h6b h6bVar = new h6b(this);
            i6bVar2.v = j1dVar;
            i6bVar2.w = o1dVar;
            i6bVar2.z = 2;
            objP = ut5Var2.p(h6bVar, i6bVar2);
            if (objP != jc3Var) {
                obj = objP;
                ocaVar = oca.t;
                ij0Var = new ij0(this, j1dVar, o1dVar, ja3Var, (byte) 6);
                i6bVar2.v = obj;
                i6bVar2.w = null;
                i6bVar2.z = 3;
                if (i53.T(ocaVar, ij0Var, i6bVar2) != jc3Var) {
                    return obj;
                }
            }
            return jc3Var;
        } catch (Throwable th4) {
            th = th4;
            j1dVar2 = j1dVar;
            j1dVar2.q = false;
            o1dVar.q = th;
            throw th;
        }
        if (this.c.incrementAndGet() > 0) {
            this.d = qfiVar2;
        }
        j1dVar = new j1d();
        j1dVar.q = true;
        o1dVar = new o1d();
    }
}
