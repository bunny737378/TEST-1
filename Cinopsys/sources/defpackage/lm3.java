package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lm3 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public /* synthetic */ Object C;
    public final /* synthetic */ byte w = 1;
    public int x;
    public byte y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm3(dcg dcgVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = dcgVar;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((lm3) v((ja3) obj2, (pfi) obj)).x(woiVar);
            default:
                return ((lm3) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                lm3 lm3Var = new lm3((String[]) this.B, ja3Var);
                lm3Var.C = obj;
                return lm3Var;
            default:
                return new lm3((dcg) this.C, this.z, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[Catch: all -> 0x00bb, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00bb, blocks: (B:27:0x0088, B:30:0x0093, B:33:0x009d), top: B:68:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: all -> 0x00bb, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00bb, blocks: (B:27:0x0088, B:30:0x0093, B:33:0x009d), top: B:68:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fc, code lost:
    
        if (defpackage.ayc.x(r0, "PRAGMA defer_foreign_keys = TRUE", r11) != r3) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0122, code lost:
    
        if (defpackage.ayc.x(r7, r12, r11) == r3) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0122 -> B:62:0x0126). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm3.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm3(String[] strArr, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = strArr;
    }
}
