package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bi8 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 3;
    public byte x;
    public boolean y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi8(boolean z, yz yzVar, u97[] u97VarArr, yz yzVar2, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = z;
        this.z = yzVar;
        this.B = u97VarArr;
        this.A = yzVar2;
        this.C = e4aVar;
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
        }
        return ((bi8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                return new bi8(this.y, (yz) this.z, (u97[]) this.B, (yz) this.A, (e4a) obj2, ja3Var);
            case 1:
                return new bi8((ep8) this.A, (Integer) this.B, this.y, (String) obj2, ja3Var);
            case 2:
                return new bi8(this.y, (ea8) obj2, (yz) this.z, (yz) this.A, ja3Var);
            case 3:
                return new bi8((dba) obj2, ja3Var);
            default:
                return new bi8((etj) this.B, this.y, (String) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0319  */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x011d A[Catch: all -> 0x0128, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0128, blocks: (B:28:0x009b, B:50:0x011d), top: B:167:0x009b }] */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0337, code lost:
    
        if (defpackage.yz.a(r0, r1, r2, null, null, r23, 12) != r14) goto L158;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [ja3] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [ja3] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi8.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi8(dba dbaVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = dbaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi8(etj etjVar, boolean z, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = etjVar;
        this.y = z;
        this.C = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi8(ep8 ep8Var, Integer num, boolean z, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = ep8Var;
        this.B = num;
        this.y = z;
        this.C = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi8(boolean z, ea8 ea8Var, yz yzVar, yz yzVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = z;
        this.C = ea8Var;
        this.z = yzVar;
        this.A = yzVar2;
    }
}
