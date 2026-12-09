package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ze2 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ ze2(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                float f = cf2.a;
                e4aVar.setValue(Integer.valueOf(((Number) e4aVar.getValue()).intValue() + 1));
                break;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                float f2 = c44.b;
                ((gt5) e4aVar.getValue()).j(z9h.w.get(iIntValue));
                break;
            case 2:
                ((gt5) e4aVar.getValue()).j(new Float(((Number) obj).floatValue()));
                break;
            case 3:
                float f3 = h9c.a;
                ((et5) e4aVar.getValue()).b();
                break;
            case 4:
                cea ceaVar = (cea) obj;
                String str = ceaVar != null ? ceaVar.g : null;
                zk4 zk4Var = roc.a;
                e4aVar.setValue(str);
                break;
            default:
                e4aVar.setValue(obj);
                break;
        }
        return woiVar;
    }
}
