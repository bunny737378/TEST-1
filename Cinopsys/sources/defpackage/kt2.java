package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kt2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ kt2(e4a e4aVar, byte b) {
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
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 2:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 3:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 4:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 5:
                Boolean bool = (Boolean) e4aVar.getValue();
                bool.booleanValue();
                return bool;
            case 6:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 7:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 8:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 9:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 10:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 11:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 12:
                e4aVar.setValue("");
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 14:
                return Boolean.valueOf(((Number) ((et5) e4aVar.getValue()).b()).floatValue() > 0.0f);
            case 15:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 16:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 17:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 18:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 19:
                float f = c44.b;
                return (k3b) e4aVar.getValue();
            case 20:
                e4aVar.setValue(null);
                return woiVar;
            case 21:
                e4aVar.setValue(null);
                return woiVar;
            case 22:
                e4aVar.setValue(null);
                return woiVar;
            case 23:
                e4aVar.setValue(null);
                return woiVar;
            case 24:
                e4aVar.setValue(cv1.q);
                return woiVar;
            case 25:
                e4aVar.setValue(cv1.w);
                return woiVar;
            case 26:
                e4aVar.setValue(cv1.y);
                return woiVar;
            case 27:
                e4aVar.setValue(null);
                return woiVar;
            case 28:
                e4aVar.setValue(null);
                return woiVar;
            default:
                e4aVar.setValue(null);
                return woiVar;
        }
    }
}
