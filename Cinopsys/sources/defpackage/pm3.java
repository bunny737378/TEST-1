package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pm3 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm3(dji djiVar, int[] iArr, boolean z, boolean z2, String[] strArr, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.A = djiVar;
        this.C = iArr;
        this.y = z;
        this.z = z2;
        this.D = strArr;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((pm3) v((ja3) obj2, (sfi) obj)).x(woiVar);
            case 1:
                return ((pm3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((pm3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                ((pm3) v((ja3) obj2, (sg5) obj)).x(woiVar);
                return jc3.q;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        switch (b) {
            case 0:
                pm3 pm3Var = new pm3(ja3Var, (ut5) obj2, (tgd) obj3, this.y, this.z);
                pm3Var.B = obj;
                return pm3Var;
            case 1:
                return new pm3((gng) obj3, (fz6) obj2, this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new pm3((gng) obj3, (fz6) obj2, this.y, this.z, ja3Var, (byte) 2);
            default:
                pm3 pm3Var2 = new pm3((dji) this.A, (int[]) obj3, this.y, this.z, (String[]) obj2, ja3Var);
                pm3Var2.B = obj;
                return pm3Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021a  */
    /* JADX WARN: Code duplicated, block: B:104:0x021f  */
    /* JADX WARN: Code duplicated, block: B:106:0x022e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0234  */
    /* JADX WARN: Code duplicated, block: B:111:0x0239  */
    /* JADX WARN: Code duplicated, block: B:114:0x024a  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:140:0x02dd A[PHI: r5
      0x02dd: PHI (r5v14 java.util.ArrayList) = (r5v11 java.util.ArrayList), (r5v16 java.util.ArrayList) binds: [B:135:0x02c8, B:139:0x02d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:151:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:154:0x030e  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a4 A[PHI: r2 r5
      0x03a4: PHI (r2v5 qfi) = (r2v2 qfi), (r2v4 qfi), (r2v6 qfi) binds: [B:175:0x037c, B:179:0x0390, B:183:0x03a3] A[DONT_GENERATE, DONT_INLINE]
      0x03a4: PHI (r5v5 sfi) = (r5v2 sfi), (r5v4 sfi), (r5v6 sfi) binds: [B:175:0x037c, B:179:0x0390, B:183:0x03a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x03b5 A[DONT_INVERT, PHI: r0 r5
      0x03b5: PHI (r0v6 java.lang.Object) = (r0v4 java.lang.Object), (r0v10 java.lang.Object) binds: [B:185:0x03b3, B:167:0x0344] A[DONT_GENERATE, DONT_INLINE]
      0x03b5: PHI (r5v7 sfi) = (r5v5 sfi), (r5v9 sfi) binds: [B:185:0x03b3, B:167:0x0344] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:187:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[PHI: r2 r17
      0x00bc: PHI (r2v30 sg5) = (r2v28 sg5), (r2v28 sg5), (r2v29 sg5), (r2v40 sg5) binds: [B:32:0x0090, B:33:0x0092, B:37:0x00b9, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00bc: PHI (r17v3 long) = (r17v0 long), (r17v0 long), (r17v2 long), (r17v6 long) binds: [B:32:0x0090, B:33:0x0092, B:37:0x00b9, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d0 A[PHI: r5
      0x01d0: PHI (r5v32 java.util.List) = (r5v27 java.util.List), (r5v34 java.util.List) binds: [B:76:0x01bb, B:80:0x01cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01eb A[PHI: r5
      0x01eb: PHI (r5v37 java.util.List) = (r5v32 java.util.List), (r5v32 java.util.List), (r5v39 java.util.List) binds: [B:82:0x01d2, B:84:0x01d6, B:88:0x01e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0202 A[PHI: r5
      0x0202: PHI (r5v42 java.util.List) = (r5v37 java.util.List), (r5v44 java.util.List) binds: [B:90:0x01ed, B:94:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0206  */
    /* JADX WARN: Code duplicated, block: B:99:0x0214  */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03bf, code lost:
    
        if (r1 != r12) goto L189;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm3.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm3(gng gngVar, fz6 fz6Var, boolean z, boolean z2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.C = gngVar;
        this.D = fz6Var;
        this.y = z;
        this.z = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm3(ja3 ja3Var, ut5 ut5Var, tgd tgdVar, boolean z, boolean z2) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.y = z;
        this.z = z2;
        this.C = tgdVar;
        this.D = ut5Var;
    }
}
