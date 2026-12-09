package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class coc implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qnc t;
    public final /* synthetic */ snc u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ coc(qnc qncVar, snc sncVar, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = qncVar;
        this.u = sncVar;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.w;
        e4a e4aVar2 = this.v;
        snc sncVar = this.u;
        qnc qncVar = this.t;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        switch (b) {
            case 0:
                str.getClass();
                vbb.u0(qncVar, sncVar, str, zBooleanValue, ((Boolean) e4aVar2.getValue()).booleanValue());
                Boolean bool = Boolean.FALSE;
                e4aVar.setValue(bool);
                e4aVar2.setValue(bool);
                break;
            default:
                str.getClass();
                vbb.u0(qncVar, sncVar, str, zBooleanValue, ((Boolean) e4aVar2.getValue()).booleanValue());
                Boolean bool2 = Boolean.FALSE;
                e4aVar.setValue(bool2);
                e4aVar2.setValue(bool2);
                break;
        }
        return woiVar;
    }
}
