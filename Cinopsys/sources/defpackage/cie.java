package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cie extends ojg implements yt5 {
    public /* synthetic */ long A;
    public /* synthetic */ long B;
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public /* synthetic */ i41 y;
    public /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cie(ja3 ja3Var, byte b) {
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
                long jLongValue = ((Number) obj4).longValue();
                long jLongValue2 = ((Number) obj5).longValue();
                cie cieVar = new cie((ja3) obj6, (byte) 0);
                cieVar.x = zBooleanValue;
                cieVar.y = (i41) obj2;
                cieVar.z = (String) obj3;
                cieVar.A = jLongValue;
                cieVar.B = jLongValue2;
                return cieVar.x(woiVar);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                long jLongValue3 = ((Number) obj4).longValue();
                long jLongValue4 = ((Number) obj5).longValue();
                cie cieVar2 = new cie((ja3) obj6, (byte) 1);
                cieVar2.x = zBooleanValue2;
                cieVar2.y = (i41) obj2;
                cieVar2.z = (String) obj3;
                cieVar2.A = jLongValue3;
                cieVar2.B = jLongValue4;
                return cieVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                boolean z = this.x;
                i41 i41Var = this.y;
                String str = this.z;
                long j = this.A;
                long j2 = this.B;
                d26.N(obj);
                return new nhe(z, i41Var, str, j, j2);
            default:
                boolean z2 = this.x;
                i41 i41Var2 = this.y;
                String str2 = this.z;
                long j3 = this.A;
                long j4 = this.B;
                d26.N(obj);
                return new ohe(z2, i41Var2, str2, j3, j4);
        }
    }
}
