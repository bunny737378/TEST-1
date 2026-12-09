package defpackage;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class bjf extends ojg implements gt5 {
    public byte A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Serializable C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bjf(boolean z, boolean z2, gjf gjfVar, ybe ybeVar, boolean z3, Set set, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = z;
        this.y = z2;
        this.B = gjfVar;
        this.C = ybeVar;
        this.z = z3;
        this.D = set;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((bjf) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.D;
        Serializable serializable = this.C;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new bjf(this.x, this.y, (gjf) obj2, (ybe) serializable, this.z, (Set) obj, ja3Var);
            default:
                return new bjf((w6j) obj2, (String) serializable, (n0a) obj, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ea A[PHI: r9 r11 r12 r18
      0x00ea: PHI (r9v7 rmg) = (r9v5 rmg), (r9v8 rmg) binds: [B:26:0x00e8, B:14:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r11v4 v2j) = (r11v2 v2j), (r11v5 v2j) binds: [B:26:0x00e8, B:14:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r12v3 utg) = (r12v1 utg), (r12v4 utg) binds: [B:26:0x00e8, B:14:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r18v4 woi) = (r9v0 woi), (r18v5 woi) binds: [B:26:0x00e8, B:14:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00fe A[PHI: r9 r11 r12 r18
      0x00fe: PHI (r9v9 rmg) = (r9v7 rmg), (r9v10 rmg) binds: [B:28:0x00f5, B:30:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r11v6 v2j) = (r11v4 v2j), (r11v7 v2j) binds: [B:28:0x00f5, B:30:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r12v5 utg) = (r12v3 utg), (r12v6 utg) binds: [B:28:0x00f5, B:30:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r18v6 woi) = (r18v4 woi), (r18v7 woi) binds: [B:28:0x00f5, B:30:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0115 A[PHI: r0 r2 r9 r11 r12 r18
      0x0115: PHI (r0v18 java.lang.Object) = (r0v17 java.lang.Object), (r0v23 java.lang.Object) binds: [B:32:0x0113, B:12:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r2v8 byte) = (r2v7 byte), (r2v9 byte) binds: [B:32:0x0113, B:12:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r9v11 rmg) = (r9v9 rmg), (r9v12 rmg) binds: [B:32:0x0113, B:12:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r11v8 v2j) = (r11v6 v2j), (r11v9 v2j) binds: [B:32:0x0113, B:12:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r12v7 utg) = (r12v5 utg), (r12v8 utg) binds: [B:32:0x0113, B:12:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r18v8 woi) = (r18v6 woi), (r18v9 woi) binds: [B:32:0x0113, B:12:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x011d  */
    /* JADX WARN: Code duplicated, block: B:36:0x011f  */
    /* JADX WARN: Code duplicated, block: B:39:0x012f  */
    /* JADX WARN: Code duplicated, block: B:42:0x013d A[PHI: r0 r1 r2 r9 r11 r18
      0x013d: PHI (r0v26 java.lang.Object) = (r0v25 java.lang.Object), (r0v30 java.lang.Object) binds: [B:41:0x013b, B:10:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r1v13 boolean) = (r1v22 boolean), (r1v23 boolean) binds: [B:41:0x013b, B:10:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r2v12 byte) = (r2v10 byte), (r2v13 byte) binds: [B:41:0x013b, B:10:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r9v15 rmg) = (r9v13 rmg), (r9v16 rmg) binds: [B:41:0x013b, B:10:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r11v12 v2j) = (r11v10 v2j), (r11v13 v2j) binds: [B:41:0x013b, B:10:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r18v12 woi) = (r18v10 woi), (r18v13 woi) binds: [B:41:0x013b, B:10:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0153  */
    /* JADX WARN: Code duplicated, block: B:47:0x0160  */
    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
    /* JADX WARN: Code duplicated, block: B:50:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0185  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01a3, code lost:
    
        if (defpackage.w6j.D(r15, r9, defpackage.wh9.t, (java.lang.String) r13, r4, null, false, r21, 240) == r10) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01e7, code lost:
    
        if (r4.s((java.util.Set) r2, r21) == r10) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjf.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bjf(w6j w6jVar, String str, n0a n0aVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.B = w6jVar;
        this.C = str;
        this.D = n0aVar;
    }
}
