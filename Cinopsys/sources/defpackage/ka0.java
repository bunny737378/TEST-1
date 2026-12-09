package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ka0 extends ojg implements ut5 {
    public Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka0(hri hriVar, la0 la0Var, pae paeVar, s77 s77Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = hriVar;
        this.A = la0Var;
        this.B = paeVar;
        this.C = s77Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ka0) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 1:
                return ((ka0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((ka0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                ((ka0) v((ja3) obj2, (sg5) obj)).x(woiVar);
                return jc3.q;
            default:
                return ((ka0) v((ja3) obj2, (sfi) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                ka0 ka0Var = new ka0((hri) this.z, (la0) this.A, (pae) this.B, (s77) obj2, ja3Var);
                ka0Var.y = obj;
                return ka0Var;
            case 1:
                ka0 ka0Var2 = new ka0((ut5) this.B, (ps1) obj2, ja3Var);
                ka0Var2.y = obj;
                return ka0Var2;
            case 2:
                ka0 ka0Var3 = new ka0((String) this.A, (Context) this.B, (e4a) obj2, ja3Var);
                ka0Var3.y = obj;
                return ka0Var3;
            case 3:
                ka0 ka0Var4 = new ka0(obj2, ja3Var, (byte) 3);
                ka0Var4.B = obj;
                return ka0Var4;
            default:
                ka0 ka0Var5 = new ka0(obj2, ja3Var, (byte) 4);
                ka0Var5.B = obj;
                return ka0Var5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x02e8 A[Catch: all -> 0x0313, TRY_LEAVE, TryCatch #3 {all -> 0x0313, blocks: (B:154:0x02a5, B:159:0x02d7, B:161:0x02e8, B:157:0x02b9), top: B:205:0x0272 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0303 A[Catch: all -> 0x033b, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x033b, blocks: (B:171:0x032c, B:150:0x0297, B:164:0x0303), top: B:205:0x0272 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0181 A[Catch: all -> 0x01a0, PHI: r3 r5 r6
      0x0181: PHI (r3v6 java.lang.Object) = (r3v5 java.lang.Object), (r3v11 java.lang.Object) binds: [B:90:0x017f, B:81:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r5v19 ??) = (r5v26 ??), (r5v27 ??) binds: [B:90:0x017f, B:81:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r6v15 ??) = (r6v30 ??), (r6v31 ??) binds: [B:90:0x017f, B:81:0x0133] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x01a0, blocks: (B:81:0x0133, B:91:0x0181, B:89:0x0171, B:93:0x018b, B:84:0x0141, B:87:0x015c), top: B:199:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:93:0x018b A[Catch: all -> 0x01a0, TRY_LEAVE, TryCatch #0 {all -> 0x01a0, blocks: (B:81:0x0133, B:91:0x0181, B:89:0x0171, B:93:0x018b, B:84:0x0141, B:87:0x015c), top: B:199:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:97:0x019e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v10, types: [znk] */
    /* JADX WARN: Type inference failed for: r5v13, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v14, types: [s32] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object, s32] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object, s32] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v12, types: [vgl] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Object, vgl] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v4, types: [da7] */
    /* JADX WARN: Type inference failed for: r6v6, types: [da7, w97] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0189 -> B:89:0x0171). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x019e -> B:89:0x0171). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka0(ut5 ut5Var, ps1 ps1Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.B = ut5Var;
        this.C = ps1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka0(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.C = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka0(String str, Context context, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.A = str;
        this.B = context;
        this.C = e4aVar;
    }
}
