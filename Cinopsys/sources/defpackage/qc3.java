package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qc3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ojd t;

    public /* synthetic */ qc3(ojd ojdVar, byte b) {
        this.q = b;
        this.t = ojdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        ojd ojdVar = this.t;
        switch (b) {
            case 0:
                tjc tjcVar = (tjc) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                tjcVar.getClass();
                ojdVar.f(new acd(new alc(tjcVar, zBooleanValue)));
                break;
            default:
                ((xag) obj).getClass();
                ((ol3) obj2).getClass();
                ojdVar.f(new okb((byte) 17));
                break;
        }
        return woiVar;
    }
}
