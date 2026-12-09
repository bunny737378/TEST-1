package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f3b extends ojg implements ut5 {
    public boolean A;
    public Object B;
    public /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ byte w = 0;
    public byte x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3b(wzd wzdVar, int i, int i2, String str, nx4 nx4Var, tyd tydVar, qk8 qk8Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = wzdVar;
        this.y = i;
        this.z = i2;
        this.C = str;
        this.D = nx4Var;
        this.E = tydVar;
        this.F = qk8Var;
        this.A = z;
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
        }
        return ((f3b) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.F;
        Object obj3 = this.E;
        Object obj4 = this.D;
        switch (b) {
            case 0:
                f3b f3bVar = new f3b((List) obj4, (pbd) obj3, this.y, this.z, (vt5) obj2, ja3Var);
                f3bVar.C = obj;
                return f3bVar;
            default:
                boolean z = this.A;
                return new f3b((wzd) this.B, this.y, this.z, (String) this.C, (nx4) obj4, (tyd) obj3, (qk8) obj2, z, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ea A[PHI: r0
      0x00ea: PHI (r0v26 jc3) = (r0v25 jc3), (r0v27 jc3) binds: [B:32:0x00dd, B:35:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0129, code lost:
    
        if (r0.k(r1, r5.y, r5.z, r23, r10, r6, r7, (1024 & 128) != 0 ? null : r8, r3, (1024 & 512) != 0 ? null : r10, null, (1024 & 2048) != 0 ? null : r11, (1024 & 4096) != 0 ? null : r12, r5) == r15) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c7, code lost:
    
        if (r0 != r3) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0215, code lost:
    
        if (defpackage.ayc.y(r0, r1, r3, r5.z, r4, r5) == r3) goto L72;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3b.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3b(List list, pbd pbdVar, int i, int i2, vt5 vt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.D = list;
        this.E = pbdVar;
        this.y = i;
        this.z = i2;
        this.F = vt5Var;
    }
}
