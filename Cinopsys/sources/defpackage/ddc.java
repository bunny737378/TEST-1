package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ddc extends ojg implements yt5 {
    public /* synthetic */ boolean A;
    public /* synthetic */ v30 B;
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public /* synthetic */ boolean y;
    public /* synthetic */ v4c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ddc(ja3 ja3Var, byte b) {
        super(6, ja3Var);
        this.w = b;
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        byte b = this.w;
        woi woiVar = woi.a;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                ddc ddcVar = new ddc((ja3) obj6, (byte) 0);
                ddcVar.x = zBooleanValue;
                ddcVar.y = zBooleanValue2;
                ddcVar.z = (v4c) obj3;
                ddcVar.A = zBooleanValue3;
                ddcVar.B = (v30) obj5;
                return ddcVar.x(woiVar);
            default:
                boolean zBooleanValue4 = bool.booleanValue();
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj4).booleanValue();
                ddc ddcVar2 = new ddc((ja3) obj6, (byte) 1);
                ddcVar2.x = zBooleanValue4;
                ddcVar2.y = zBooleanValue5;
                ddcVar2.z = (v4c) obj3;
                ddcVar2.A = zBooleanValue6;
                ddcVar2.B = (v30) obj5;
                return ddcVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                boolean z = this.x;
                boolean z2 = this.y;
                v4c v4cVar = this.z;
                boolean z3 = this.A;
                v30 v30Var = this.B;
                d26.N(obj);
                return new rcc(z, z2, v4cVar, z3, v30Var);
            default:
                boolean z4 = this.x;
                boolean z5 = this.y;
                v4c v4cVar2 = this.z;
                boolean z6 = this.A;
                v30 v30Var2 = this.B;
                d26.N(obj);
                return new rcc(z4, z5, v4cVar2, z6, v30Var2);
        }
    }
}
