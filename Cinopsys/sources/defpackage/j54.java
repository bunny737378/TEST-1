package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j54 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ o54 t;

    public /* synthetic */ j54(o54 o54Var, byte b) {
        this.q = b;
        this.t = o54Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        o54 o54Var = this.t;
        switch (b) {
            case 0:
                o54Var.g();
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar = o54Var.o;
                boolean z = ((x44) n5gVar.getValue()).a;
                while (true) {
                    Object value = n5gVar.getValue();
                    boolean z2 = z;
                    o54 o54Var2 = o54Var;
                    if (!n5gVar.i(value, x44.a((x44) value, zBooleanValue, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108862))) {
                        o54Var = o54Var2;
                        z = z2;
                    } else if (z2 && !zBooleanValue) {
                        o54Var2.g();
                    }
                    break;
                }
                break;
        }
        return woiVar;
    }
}
