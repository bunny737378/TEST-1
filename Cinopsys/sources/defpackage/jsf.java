package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jsf implements r57 {
    public final v4a a = new v4a();
    public final uk0 b = new uk0((byte) 0);
    public final ba0 c = new ba0(new gg1(2, null, (byte) 1), 11);

    public jsf(String str) {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r7 == r5) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [jsf] */
    /* JADX WARN: Type inference failed for: r6v1, types: [t4a] */
    /* JADX WARN: Type inference failed for: r6v4, types: [t4a] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [gt5] */
    /* JADX WARN: Type inference failed for: r8v1, types: [gt5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // defpackage.r57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ja3 r7, defpackage.gt5 r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.hsf
            if (r0 == 0) goto L13
            r0 = r7
            hsf r0 = (defpackage.hsf) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            hsf r0 = new hsf
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.x
            int r1 = r0.z
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2d
            v4a r6 = r0.w
            defpackage.d26.N(r7)     // Catch: java.lang.Throwable -> L62
            goto L5e
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r4
        L33:
            v4a r6 = r0.w
            ojg r8 = r0.v
            gt5 r8 = (defpackage.gt5) r8
            defpackage.d26.N(r7)
            goto L51
        L3d:
            defpackage.d26.N(r7)
            r7 = r8
            ojg r7 = (defpackage.ojg) r7
            r0.v = r7
            v4a r6 = r6.a
            r0.w = r6
            r0.z = r3
            java.lang.Object r7 = r6.c(r0)
            if (r7 == r5) goto L5d
        L51:
            r0.v = r4     // Catch: java.lang.Throwable -> L62
            r0.w = r6     // Catch: java.lang.Throwable -> L62
            r0.z = r2     // Catch: java.lang.Throwable -> L62
            java.lang.Object r7 = r8.j(r0)     // Catch: java.lang.Throwable -> L62
            if (r7 != r5) goto L5e
        L5d:
            return r5
        L5e:
            r6.g(r4)
            return r7
        L62:
            r7 = move-exception
            r6.g(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jsf.a(ja3, gt5):java.lang.Object");
    }

    @Override // defpackage.r57
    public final Object b(ja3 ja3Var) {
        return new Integer(this.b.a.get());
    }

    @Override // defpackage.r57
    public final Object c(kp3 kp3Var) {
        return new Integer(this.b.a.incrementAndGet());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.r57
    public final Object d(ja3 ja3Var, ut5 ut5Var) throws Throwable {
        isf isfVar;
        v4a v4aVar;
        boolean z;
        Throwable th;
        if (ja3Var instanceof isf) {
            isfVar = (isf) ja3Var;
            int i = isfVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                isfVar.z = i - Integer.MIN_VALUE;
            } else {
                isfVar = new isf(this, ja3Var);
            }
        } else {
            isfVar = new isf(this, ja3Var);
        }
        Object obj = isfVar.x;
        int i2 = isfVar.z;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = isfVar.w;
            v4aVar = isfVar.v;
            try {
                d26.N(obj);
                if (z) {
                    v4aVar.g(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    v4aVar.g(null);
                }
                throw th;
            }
        }
        d26.N(obj);
        v4a v4aVar2 = this.a;
        boolean zF = v4aVar2.f();
        try {
            Object objValueOf = Boolean.valueOf(zF);
            isfVar.v = v4aVar2;
            isfVar.w = zF;
            isfVar.z = 1;
            Object objP = ut5Var.p(objValueOf, isfVar);
            Object obj2 = jc3.q;
            if (objP == obj2) {
                return obj2;
            }
            v4aVar = v4aVar2;
            z = zF;
            obj = objP;
            if (z) {
                v4aVar.g(null);
            }
            return obj;
        } catch (Throwable th3) {
            v4aVar = v4aVar2;
            z = zF;
            th = th3;
            if (z) {
                v4aVar.g(null);
            }
            throw th;
        }
    }

    @Override // defpackage.r57
    public final rg5 e() {
        return this.c;
    }
}
