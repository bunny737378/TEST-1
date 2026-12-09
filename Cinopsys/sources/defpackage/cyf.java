package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cyf {
    public final v4a a = new v4a();
    public final f4b b = tl8.B(null);

    public static Object b(cyf cyfVar, String str, String str2, xxf xxfVar, ja3 ja3Var, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            xxfVar = str2 == null ? xxf.q : xxf.u;
        }
        cyfVar.getClass();
        return cyfVar.a(new ayf(str, str2, xxfVar), ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (r9 == r6) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [cyf] */
    /* JADX WARN: Type inference failed for: r7v1, types: [t4a] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v5, types: [t4a] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ayf r8, defpackage.ja3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.byf
            if (r0 == 0) goto L13
            r0 = r9
            byf r0 = (defpackage.byf) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            byf r0 = new byf
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            f4b r2 = r7.b
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            v4a r7 = r0.w
            defpackage.d26.N(r9)     // Catch: java.lang.Throwable -> L76
            goto L6f
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L35:
            v4a r7 = r0.w
            ayf r8 = r0.v
            defpackage.d26.N(r9)
            goto L4e
        L3d:
            defpackage.d26.N(r9)
            r0.v = r8
            v4a r7 = r7.a
            r0.w = r7
            r0.z = r4
            java.lang.Object r9 = r7.c(r0)
            if (r9 == r6) goto L6e
        L4e:
            r0.v = r8     // Catch: java.lang.Throwable -> L76
            r0.w = r7     // Catch: java.lang.Throwable -> L76
            r0.z = r3     // Catch: java.lang.Throwable -> L76
            fy1 r9 = new fy1     // Catch: java.lang.Throwable -> L76
            ja3 r0 = defpackage.ayc.J(r0)     // Catch: java.lang.Throwable -> L76
            r9.<init>(r4, r0)     // Catch: java.lang.Throwable -> L76
            r9.w()     // Catch: java.lang.Throwable -> L76
            zxf r0 = new zxf     // Catch: java.lang.Throwable -> L76
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L76
            r2.setValue(r0)     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r9.t()     // Catch: java.lang.Throwable -> L76
            if (r9 != r6) goto L6f
        L6e:
            return r6
        L6f:
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L7b
            r7.g(r5)
            return r9
        L76:
            r8 = move-exception
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L7b
            throw r8     // Catch: java.lang.Throwable -> L7b
        L7b:
            r8 = move-exception
            r7.g(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cyf.a(ayf, ja3):java.lang.Object");
    }
}
