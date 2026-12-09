package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b9c extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ e4a x;
    public final /* synthetic */ yj2 y;
    public final /* synthetic */ zz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9c(e4a e4aVar, yj2 yj2Var, zz zzVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = e4aVar;
        this.y = yj2Var;
        this.z = zzVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((b9c) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((b9c) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new b9c(this.x, this.y, this.z, ja3Var, (byte) 0);
            default:
                return new b9c(this.x, this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        zz zzVar = this.z;
        yj2 yj2Var = this.y;
        e4a e4aVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    float f = h9c.a;
                    yj2Var.f(((Number) zzVar.getValue()).floatValue());
                }
                break;
            default:
                d26.N(obj);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    yj2Var.f(((Number) zzVar.getValue()).floatValue());
                }
                break;
        }
        return woiVar;
    }
}
