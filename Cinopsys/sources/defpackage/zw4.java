package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zw4 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public byte x;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(int i, qx3 qx3Var, do7 do7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = i;
        this.z = qx3Var;
        this.A = do7Var;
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
        }
        return ((zw4) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new zw4((fx4) this.z, (hx4) obj2, this.y, ja3Var, (byte) 0);
            case 1:
                return new zw4(this.y, (qx3) this.z, (do7) obj2, ja3Var);
            case 2:
                return new zw4(obj2, ja3Var, (byte) 2);
            case 3:
                zw4 zw4Var = new zw4((wzd) obj2, this.y, ja3Var);
                zw4Var.z = obj;
                return zw4Var;
            case 4:
                return new zw4((wv0) this.z, (wzd) obj2, this.y, ja3Var, (byte) 4);
            default:
                return new zw4(obj2, ja3Var, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0535  */
    /* JADX WARN: Code duplicated, block: B:117:0x053a  */
    /* JADX WARN: Code duplicated, block: B:118:0x053f  */
    /* JADX WARN: Code duplicated, block: B:122:0x054f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0557  */
    /* JADX WARN: Code duplicated, block: B:128:0x055c  */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x06cc, code lost:
    
        if (r0.d(r1, r2, r3, r4, true, r110) == r9) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010f, code lost:
    
        if (r1 != r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x011c, code lost:
    
        if (r1 == r9) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x031d, code lost:
    
        if (r1.k(r1, r2, r3, true, r110) == r9) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r111) {
        /*
            Method dump skipped, instruction units count: 1880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(wzd wzdVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.A = wzdVar;
        this.y = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw4(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw4(Object obj, Object obj2, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.y = i;
    }
}
