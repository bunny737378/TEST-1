package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hz8 extends ojg implements ut5 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 2;
    public byte x;
    public final /* synthetic */ Object y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz8(qnc qncVar, String str, int i, String str2, boolean z, snc sncVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = qncVar;
        this.y = str;
        this.z = i;
        this.C = str2;
        this.A = z;
        this.D = sncVar;
    }

    public static final rnc z(rnc rncVar) {
        return rnc.a(rncVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -8193, 4095);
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
        }
        return ((hz8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.y;
        Object obj4 = this.C;
        switch (b) {
            case 0:
                hz8 hz8Var = new hz8((List) obj4, this.z, this.x, (String) obj3, (qz8) obj2, ja3Var);
                hz8Var.B = obj;
                return hz8Var;
            case 1:
                return new hz8((qnc) this.B, (String) obj3, this.z, (String) obj4, this.A, (snc) obj2, ja3Var);
            default:
                return new hz8((gce) this.B, (List) obj4, (do7) obj3, this.A ? 1 : 0, (e4a) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0161 A[Catch: Exception -> 0x01bd, all -> 0x01d8, TryCatch #2 {Exception -> 0x01bd, blocks: (B:66:0x0150, B:68:0x0161, B:69:0x0163, B:58:0x0122, B:64:0x013e), top: B:112:0x00a6 }] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0092, code lost:
    
        if (defpackage.bf3.p(1600, r22) == r3) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8, types: [xni] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10, types: [qnc] */
    /* JADX WARN: Type inference failed for: r15v11, types: [qnc] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [qnc] */
    /* JADX WARN: Type inference failed for: r15v4, types: [qnc] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r2v19 */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz8.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public hz8(gce gceVar, List list, do7 do7Var, int i, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = gceVar;
        this.C = list;
        this.y = do7Var;
        this.A = i;
        this.D = e4aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public hz8(List list, int i, int i2, String str, qz8 qz8Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = list;
        this.z = i;
        this.x = i2;
        this.y = str;
        this.D = qz8Var;
    }
}
