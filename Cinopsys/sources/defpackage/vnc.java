package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vnc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qnc t;
    public final /* synthetic */ snc u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ vnc(qnc qncVar, snc sncVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = qncVar;
        this.u = sncVar;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        snc sncVar = this.u;
        qnc qncVar = this.t;
        switch (b) {
            case 0:
                vbb.I0(qncVar, sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 1:
                vbb.e0(qncVar, sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 2:
                vbb.e0(qncVar, sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 3:
                vbb.H0(qncVar, sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 4:
                vbb.G0(qncVar, sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 5:
                qncVar.z(sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 6:
                e4aVar.setValue(Boolean.FALSE);
                vbb.N0(qncVar, sncVar, false);
                break;
            case 7:
                vbb.I0(qncVar, sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 8:
                e4aVar.setValue(Boolean.FALSE);
                vbb.P0(qncVar, sncVar, false);
                break;
            case 9:
                vbb.O0(qncVar, sncVar, !((snc) e4aVar.getValue()).P);
                break;
            case 10:
                vbb.G0(qncVar, sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
            default:
                qncVar.z(sncVar);
                e4aVar.setValue(Boolean.FALSE);
                break;
        }
        return woiVar;
    }
}
