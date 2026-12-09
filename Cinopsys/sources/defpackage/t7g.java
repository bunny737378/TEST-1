package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t7g implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ t7g(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 1:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 2:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 3:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 4:
                e4aVar.setValue(null);
                return woiVar;
            case 5:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 6:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 7:
                e4aVar.setValue(null);
                return woiVar;
            case 8:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 9:
                return (dh7) e4aVar.getValue();
            case 10:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 11:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 12:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 14:
                e4aVar.setValue(c1j.a);
                return woiVar;
            case 15:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 16:
                e4aVar.setValue(e1j.a);
                return woiVar;
            case 17:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 18:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            default:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
        }
    }
}
