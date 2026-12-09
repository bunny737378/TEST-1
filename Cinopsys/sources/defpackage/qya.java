package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qya extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public qya(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
        switch (b) {
            case 1:
                this.y = i;
                super(2, ja3Var);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((qya) v((ja3) obj2, (sg5) obj)).x(woiVar);
            default:
                return ((qya) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                qya qyaVar = new qya(2, ja3Var, (byte) 0);
                qyaVar.x = obj;
                return qyaVar;
            default:
                qya qyaVar2 = new qya(this.y, ja3Var, (byte) 1);
                qyaVar2.x = obj;
                return qyaVar2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01c9, code lost:
    
        if (r1.m(r3, r29) == r5) goto L94;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r30) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qya.x(java.lang.Object):java.lang.Object");
    }
}
