package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class my9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ my9(e4a e4aVar, byte b) {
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
                e4aVar.setValue(null);
                return woiVar;
            case 2:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 3:
                return new c4b(((b8a) e4aVar.getValue()).i);
            case 4:
                e4aVar.setValue("");
                return woiVar;
            case 5:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 6:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 7:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 8:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 9:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 10:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 11:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 12:
                e4aVar.setValue(null);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4aVar.setValue(null);
                return woiVar;
            case 14:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 15:
                e4aVar.setValue(null);
                return woiVar;
            case 16:
                e4aVar.setValue(null);
                return woiVar;
            case 17:
                e4aVar.setValue(null);
                return woiVar;
            case 18:
                ((ut5) e4aVar.getValue()).p(c1e.y, null);
                return woiVar;
            case 19:
                ((ut5) e4aVar.getValue()).p(c1e.z, null);
                return woiVar;
            case 20:
                ((ut5) e4aVar.getValue()).p(c1e.x, null);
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
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 25:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 26:
                e4aVar.setValue(ev6.d);
                return woiVar;
            case 27:
                dh7 dh7Var = (dh7) e4aVar.getValue();
                if (dh7Var != null) {
                    return dh7Var;
                }
                m17.d("Required value was null.");
                qp3.j();
                return null;
            case 28:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            default:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
        }
    }
}
