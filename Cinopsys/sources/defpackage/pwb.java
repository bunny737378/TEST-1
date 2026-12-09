package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pwb extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pwb(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                pwb pwbVar = new pwb(i, (ja3) obj3, (byte) 0);
                pwbVar.y = (String) obj;
                pwbVar.x = zBooleanValue;
                return pwbVar.x(woiVar);
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                pwb pwbVar2 = new pwb(i, (ja3) obj3, (byte) 1);
                pwbVar2.x = zBooleanValue2;
                pwbVar2.y = (String) obj2;
                return pwbVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                String str = this.y;
                boolean z = this.x;
                d26.N(obj);
                if (z) {
                    return null;
                }
                return str;
            default:
                boolean z2 = this.x;
                String str2 = this.y;
                d26.N(obj);
                return Boolean.valueOf(!z2 || tl8.v(str2));
        }
    }
}
