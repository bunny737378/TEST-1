package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sgb extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public final /* synthetic */ vgb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sgb(vgb vgbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = vgbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        vgb vgbVar = this.y;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                sgb sgbVar = new sgb(vgbVar, ja3Var, (byte) 0);
                sgbVar.x = zBooleanValue;
                sgbVar.x(woiVar);
                break;
            default:
                sgb sgbVar2 = new sgb(vgbVar, ja3Var, (byte) 1);
                sgbVar2.x = zBooleanValue;
                sgbVar2.x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        vgb vgbVar = this.y;
        switch (b) {
            case 0:
                sgb sgbVar = new sgb(vgbVar, ja3Var, (byte) 0);
                sgbVar.x = ((Boolean) obj).booleanValue();
                return sgbVar;
            default:
                sgb sgbVar2 = new sgb(vgbVar, ja3Var, (byte) 1);
                sgbVar2.x = ((Boolean) obj).booleanValue();
                return sgbVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        byte b = this.w;
        woi woiVar = woi.a;
        vgb vgbVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                d26.N(obj);
                n5g n5gVar = vgbVar.k;
                while (true) {
                    Object value2 = n5gVar.getValue();
                    boolean z2 = z;
                    if (!n5gVar.i(value2, rgb.a((rgb) value2, null, false, null, false, null, null, false, false, false, false, z2, false, null, 7167))) {
                        z = z2;
                    }
                    break;
                }
                break;
            default:
                boolean z3 = this.x;
                d26.N(obj);
                n5g n5gVar2 = vgbVar.k;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, rgb.a((rgb) value, null, false, null, z3, null, null, false, false, false, false, false, false, null, 8183)));
                break;
        }
        return woiVar;
    }
}
