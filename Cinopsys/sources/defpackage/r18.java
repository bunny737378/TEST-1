package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r18 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ d28 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r18(d28 d28Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = d28Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((r18) v((ja3) obj2, (woi) obj)).x(woiVar);
                break;
            default:
                ((r18) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        d28 d28Var = this.x;
        switch (b) {
            case 0:
                return new r18(d28Var, ja3Var, (byte) 0);
            default:
                return new r18(d28Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        d28 d28Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                n5g n5gVar = d28Var.s;
                if (!((d18) n5gVar.getValue()).p.isEmpty() || ((d18) n5gVar.getValue()).n()) {
                    d28Var.I();
                }
                break;
            default:
                d26.N(obj);
                String str = d28Var.r;
                if (str != null) {
                    d28Var.l(str, true);
                }
                break;
        }
        return woiVar;
    }
}
