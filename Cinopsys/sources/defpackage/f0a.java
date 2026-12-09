package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f0a extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public /* synthetic */ boolean y;
    public /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0a(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 4;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                f0a f0aVar = new f0a(i, (ja3) obj4, (byte) 0);
                f0aVar.x = zBooleanValue;
                f0aVar.y = zBooleanValue2;
                f0aVar.z = zBooleanValue3;
                return f0aVar.x(woiVar);
            default:
                boolean zBooleanValue4 = bool.booleanValue();
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj3).booleanValue();
                f0a f0aVar2 = new f0a(i, (ja3) obj4, (byte) 1);
                f0aVar2.x = zBooleanValue4;
                f0aVar2.y = zBooleanValue5;
                f0aVar2.z = zBooleanValue6;
                return f0aVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                boolean z = this.x;
                boolean z2 = this.y;
                boolean z3 = this.z;
                d26.N(obj);
                return new iji(Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
            default:
                boolean z4 = this.x;
                boolean z5 = this.y;
                boolean z6 = this.z;
                d26.N(obj);
                return new iji(Boolean.valueOf(z4), Boolean.valueOf(z5), Boolean.valueOf(z6));
        }
    }
}
