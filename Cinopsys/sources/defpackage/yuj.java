package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yuj extends ojg implements vt5 {
    public int A;
    public int B;
    public int C;
    public long D;
    public long E;
    public byte F;
    public /* synthetic */ t8e G;
    public /* synthetic */ ip6 H;
    public final /* synthetic */ pxj I;
    public final /* synthetic */ ef8 J;
    public ln6 w;
    public boolean x;
    public boolean y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yuj(pxj pxjVar, ef8 ef8Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.I = pxjVar;
        this.J = ef8Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        yuj yujVar = new yuj(this.I, this.J, (ja3) obj3);
        yujVar.G = (t8e) obj;
        yujVar.H = (ip6) obj2;
        return yujVar.x(woi.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:16|(1:21)(1:20)|(1:27)(1:26)|28|108|29|(3:31|32|(1:34)(2:37|(1:39)(3:45|(1:49)(1:48)|(1:84)(7:53|(1:59)(1:57)|58|(1:69)(3:64|(1:66)(1:67)|68)|(1:71)(1:72)|73|(3:75|76|(7:78|79|(1:81)(1:82)|83|108|29|(3:31|32|(1:34)(2:37|(1:39)(4:45|(1:49)(1:49)|(1:51)|84))))(1:112))(1:111)))))|41|97) */
    /* JADX WARN: Code duplicated, block: B:101:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:102:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0120  */
    /* JADX WARN: Code duplicated, block: B:34:0x013d A[Catch: Exception -> 0x0281, CancellationException -> 0x02de, TryCatch #0 {CancellationException -> 0x02de, blocks: (B:29:0x0105, B:32:0x012d, B:34:0x013d, B:36:0x0156, B:11:0x00a0, B:14:0x00b5), top: B:106:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0158 A[PHI: r0 r2 r3 r4 r5 r7 r8 r9 r13 r16 r18
      0x0158: PHI (r0v16 ln6) = (r0v22 ln6), (r0v24 ln6) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r2v13 t8e) = (r2v14 t8e), (r2v15 t8e) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r3v10 ip6) = (r3v11 ip6), (r3v12 ip6) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r4v13 int) = (r4v14 int), (r4v15 int) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r5v9 long) = (r5v10 long), (r5v11 long) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r7v12 int) = (r7v14 int), (r7v15 int) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r8v10 boolean) = (r8v12 boolean), (r8v13 boolean) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r9v13 boolean) = (r9v15 boolean), (r9v16 boolean) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r13v13 jc3) = (r13v14 jc3), (r13v15 jc3) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r16v7 long) = (r16v8 long), (r16v9 long) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r18v7 long) = (r18v8 long), (r18v9 long) binds: [B:36:0x0156, B:33:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0167  */
    /* JADX WARN: Code duplicated, block: B:45:0x0194  */
    /* JADX WARN: Code duplicated, block: B:47:0x019c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x01a5 A[PHI: r0 r2 r3 r4 r5 r7 r8 r9 r10 r13 r16 r18
      0x01a5: PHI (r0v9 int) = (r0v14 int), (r0v19 int), (r0v19 int) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r2v5 t8e) = (r2v12 t8e), (r2v13 t8e), (r2v13 t8e) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r3v5 ip6) = (r3v9 ip6), (r3v10 ip6), (r3v10 ip6) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r4v8 int) = (r4v12 int), (r4v13 int), (r4v13 int) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r5v4 long) = (r5v8 long), (r5v9 long), (r5v9 long) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r7v6 int) = (r7v10 int), (r7v12 int), (r7v12 int) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r8v4 boolean) = (r8v8 boolean), (r8v10 boolean), (r8v10 boolean) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r9v6 boolean) = (r9v11 boolean), (r9v13 boolean), (r9v13 boolean) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r10v2 ln6) = (r10v5 ln6), (r10v7 ln6), (r10v7 ln6) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r13v5 jc3) = (r13v12 jc3), (r13v13 jc3), (r13v13 jc3) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r16v3 long) = (r16v6 long), (r16v7 long), (r16v7 long) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r18v3 long) = (r18v6 long), (r18v7 long), (r18v7 long) binds: [B:43:0x018b, B:46:0x019a, B:47:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:78:0x026a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0276  */
    /* JADX WARN: Code duplicated, block: B:82:0x0279  */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0105, code lost:
    
        r9 = r0 + 1;
        r12 = r14;
        r13 = r15;
        r4 = r6;
        r5 = r7;
        r6 = r8;
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:?, code lost:
    
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0154, code lost:
    
        if (r0 != r13) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0180, code lost:
    
        if (r14 == r13) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0284, code lost:
    
        r28 = r9;
        r9 = r2;
        r2 = r3;
        r3 = r4;
        r4 = r28;
        r28 = r7;
        r8 = r5;
        r7 = r6;
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0292, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0293, code lost:
    
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02a2, code lost:
    
        r32.G = r2;
        r32.H = r3;
        r14 = null;
        r32.w = null;
        r32.x = r9;
        r32.y = r8;
        r32.z = r7;
        r32.D = r5;
        r32.A = r4;
        r32.F = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02b9, code lost:
    
        if (defpackage.bf3.p(r5, r32) == r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02bc, code lost:
    
        r0 = r8;
        r8 = r7;
        r7 = r0;
        r0 = r4;
        r4 = r5;
        r6 = r3;
        r3 = r2;
        r2 = r9;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x026a -> B:79:0x026c). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yuj.x(java.lang.Object):java.lang.Object");
    }
}
