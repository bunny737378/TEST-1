package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n5i extends ojg implements ut5 {
    public final /* synthetic */ byte A;
    public final /* synthetic */ String B;
    public byte w;
    public final /* synthetic */ String x;
    public final /* synthetic */ p5i y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n5i(String str, p5i p5iVar, int i, int i2, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = p5iVar;
        this.z = i;
        this.A = i2;
        this.B = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((n5i) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new n5i(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r0 != r11) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r0 != r11) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0097, code lost:
    
        if (r0 == r11) goto L24;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.w
            byte r9 = r12.A
            r1 = 3
            r2 = 2
            r10 = 1
            if (r0 == 0) goto L28
            if (r0 == r10) goto L23
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L16
            defpackage.d26.N(r13)
            r0 = r13
            r6 = r9
            goto L9a
        L16:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L1d:
            defpackage.d26.N(r13)
            r0 = r13
            r6 = r9
            goto L77
        L23:
            defpackage.d26.N(r13)
            r0 = r13
            goto L4a
        L28:
            defpackage.d26.N(r13)
            p5i r0 = r12.y
            jc3 r11 = defpackage.jc3.q
            java.lang.String r3 = r12.x
            if (r3 != 0) goto L4e
            ydi r0 = r0.c
            r12.w = r10
            int r1 = r12.z
            byte r2 = r12.A
            java.lang.String r3 = r12.B
            r4 = 0
            r5 = 0
            java.lang.String r6 = "full,images"
            r8 = 24
            r7 = r12
            java.lang.Object r0 = defpackage.ydi.h(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 == r11) goto L99
        L4a:
            pbd r0 = (defpackage.pbd) r0
            r6 = r9
            goto L9c
        L4e:
            x9i r0 = r0.b
            r5 = r3
            int r3 = r12.z
            java.lang.String r6 = r12.B
            if (r6 == 0) goto L7a
            r12.w = r2
            bm2 r0 = r0.a
            qo6 r8 = defpackage.qo6.b
            j9i r1 = new j9i
            r2 = 4
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r6 = r4
            v9i r4 = new v9i
            r2 = 9
            r4.<init>(r0, r2)
            java.lang.String r2 = "users/{id}/history/{type}"
            r5 = r12
            r3 = r1
            r1 = r8
            java.lang.Object r0 = r0.e(r1, r2, r3, r4, r5)
            if (r0 == r11) goto L99
        L77:
            pbd r0 = (defpackage.pbd) r0
            goto L9c
        L7a:
            r2 = r5
            r6 = r9
            r12.w = r1
            bm2 r0 = r0.a
            qo6 r1 = defpackage.qo6.b
            vmh r4 = new vmh
            r7 = 6
            r4.<init>(r2, r3, r6, r7)
            r3 = r4
            v9i r4 = new v9i
            r2 = 8
            r4.<init>(r0, r2)
            java.lang.String r2 = "users/{id}/history"
            r5 = r12
            java.lang.Object r0 = r0.e(r1, r2, r3, r4, r5)
            if (r0 != r11) goto L9a
        L99:
            return r11
        L9a:
            pbd r0 = (defpackage.pbd) r0
        L9c:
            java.lang.Object r0 = r0.d
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto La4
            mp4 r0 = defpackage.mp4.q
        La4:
            xe6 r1 = new xe6
            int r2 = r0.size()
            if (r2 >= r6) goto Lad
            r10 = 0
        Lad:
            r1.<init>(r0, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n5i.x(java.lang.Object):java.lang.Object");
    }
}
