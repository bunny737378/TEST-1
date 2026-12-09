package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lb1 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lb1(yz yzVar, int i, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 14;
        this.z = yzVar;
        this.y = i;
        this.A = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                break;
            case 14:
                break;
            case 15:
                break;
        }
        return ((lb1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                lb1 lb1Var = new lb1((nb1) obj2, ja3Var, this.x);
                lb1Var.z = obj;
                return lb1Var;
            case 1:
                return new lb1((byte) 1, ja3Var, this.z, obj2);
            case 2:
                return new lb1((c46) this.z, this.x, (String) obj2, ja3Var);
            case 3:
                return new lb1(this.z, obj2, this.x, ja3Var, (byte) 3);
            case 4:
                return new lb1(this.z, obj2, this.x, ja3Var, (byte) 4);
            case 5:
                return new lb1(this.x, this.z, obj2, ja3Var, (byte) 5);
            case 6:
                return new lb1(this.x, this.z, obj2, ja3Var, (byte) 6);
            case 7:
                return new lb1(this.x, this.z, obj2, ja3Var, (byte) 7);
            case 8:
                return new lb1(this.z, obj2, this.x, ja3Var, (byte) 8);
            case 9:
                return new lb1((byte) 9, ja3Var, this.z, obj2);
            case 10:
                return new lb1(this.z, obj2, this.x, ja3Var, (byte) 10);
            case 11:
                return new lb1(this.x, this.z, obj2, ja3Var, (byte) 11);
            case 12:
                return new lb1(this.z, obj2, this.x, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new lb1(this.x, this.z, obj2, ja3Var, (byte) 13);
            case 14:
                return new lb1((yz) this.z, this.y, (e4a) obj2, ja3Var);
            case 15:
                return new lb1(this.z, obj2, this.x, ja3Var, (byte) 15);
            default:
                return new lb1(this.x, this.z, obj2, ja3Var, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0398 A[PHI: r2
      0x0398: PHI (r2v60 boolean) = (r2v59 boolean), (r2v59 boolean), (r2v62 boolean) binds: [B:183:0x038c, B:185:0x0396, B:176:0x035b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:249:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:252:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:352:0x0699  */
    /* JADX WARN: Code duplicated, block: B:353:0x06a8 A[Catch: Exception -> 0x0701, CancellationException -> 0x071f, TRY_ENTER, TryCatch #3 {CancellationException -> 0x071f, Exception -> 0x0701, blocks: (B:339:0x0665, B:361:0x06f3, B:342:0x0670, B:355:0x06c8, B:357:0x06cc, B:358:0x06da, B:353:0x06a8), top: B:425:0x065b }] */
    /* JADX WARN: Code duplicated, block: B:355:0x06c8 A[Catch: Exception -> 0x0701, CancellationException -> 0x071f, PHI: r2
      0x06c8: PHI (r2v25 java.lang.Object) = (r2v23 java.lang.Object), (r2v29 java.lang.Object) binds: [B:354:0x06c6, B:343:0x0673] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {CancellationException -> 0x071f, Exception -> 0x0701, blocks: (B:339:0x0665, B:361:0x06f3, B:342:0x0670, B:355:0x06c8, B:357:0x06cc, B:358:0x06da, B:353:0x06a8), top: B:425:0x065b }] */
    /* JADX WARN: Code duplicated, block: B:357:0x06cc A[Catch: Exception -> 0x0701, CancellationException -> 0x071f, TryCatch #3 {CancellationException -> 0x071f, Exception -> 0x0701, blocks: (B:339:0x0665, B:361:0x06f3, B:342:0x0670, B:355:0x06c8, B:357:0x06cc, B:358:0x06da, B:353:0x06a8), top: B:425:0x065b }] */
    /* JADX WARN: Code duplicated, block: B:358:0x06da A[Catch: Exception -> 0x0701, CancellationException -> 0x071f, TryCatch #3 {CancellationException -> 0x071f, Exception -> 0x0701, blocks: (B:339:0x0665, B:361:0x06f3, B:342:0x0670, B:355:0x06c8, B:357:0x06cc, B:358:0x06da, B:353:0x06a8), top: B:425:0x065b }] */
    /* JADX WARN: Code duplicated, block: B:392:0x0795  */
    /* JADX WARN: Code duplicated, block: B:395:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:396:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:399:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:443:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d4, code lost:
    
        if (r0 != r11) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01e8, code lost:
    
        if (r0 != r11) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01fc, code lost:
    
        if (r0 != r11) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0210, code lost:
    
        if (r0 == r11) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0249, code lost:
    
        if (r1.W((defpackage.wv0) r12, r2, r17) == r11) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02e3, code lost:
    
        if (r0 != r11) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02fb, code lost:
    
        if (r0 != r11) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x030f, code lost:
    
        if (r0 != r11) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0323, code lost:
    
        if (r0 != r11) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0337, code lost:
    
        if (r0 == r11) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x05a6, code lost:
    
        if (r0 != r11) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x05bc, code lost:
    
        if (r0 != r11) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x05ce, code lost:
    
        if (r0 != r11) goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x05e0, code lost:
    
        if (r0 != r11) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x05f2, code lost:
    
        if (r0 == r11) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x06ef, code lost:
    
        if (r0.v(r2, r3, r17) == r11) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x075e, code lost:
    
        if (r1 != r11) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bc, code lost:
    
        if (r0 != r11) goto L97;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 2180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb1(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb1(nb1 nb1Var, ja3 ja3Var, boolean z) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.x = z;
        this.A = nb1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb1(c46 c46Var, boolean z, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = c46Var;
        this.x = z;
        this.A = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb1(Object obj, Object obj2, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.x = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb1(boolean z, Object obj, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = z;
        this.z = obj;
        this.A = obj2;
    }
}
