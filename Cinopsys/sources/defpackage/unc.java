package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class unc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qnc t;
    public final /* synthetic */ snc u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ unc(qnc qncVar, snc sncVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = qncVar;
        this.u = sncVar;
        this.v = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        snc sncVar = this.u;
        qnc qncVar = this.t;
        switch (b) {
            case 0:
                vbb.y0(qncVar, sncVar, ((Double) obj).doubleValue());
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                vbb.K0(qncVar, sncVar, str);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                vbb.K0(qncVar, sncVar, str2);
                e4aVar.setValue(Boolean.FALSE);
                break;
            default:
                vbb.y0(qncVar, sncVar, ((Double) obj).doubleValue());
                e4aVar.setValue(Boolean.FALSE);
                break;
        }
        return woiVar;
    }
}
