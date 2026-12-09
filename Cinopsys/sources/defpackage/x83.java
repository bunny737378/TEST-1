package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x83 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ z83 y;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x83(z83 z83Var, wv0 wv0Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z83Var;
        this.z = wv0Var;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((x83) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((x83) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                x83 x83Var = new x83(this.y, this.z, this.A, ja3Var, (byte) 0);
                x83Var.x = obj;
                return x83Var;
            default:
                x83 x83Var2 = new x83(this.y, this.z, this.A, ja3Var, (byte) 1);
                x83Var2.x = obj;
                return x83Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.A;
        wv0 wv0Var = this.z;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                t3aVar.e(z83.a(wv0Var), str);
                break;
            default:
                d26.N(obj);
                t3aVar.e(z83.b(wv0Var), str);
                break;
        }
        return woiVar;
    }
}
