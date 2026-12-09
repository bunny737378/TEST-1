package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rd implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ rd(e4a e4aVar, byte b) {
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
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 1:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 2:
                dh7 dh7Var = (dh7) e4aVar.getValue();
                if (dh7Var != null) {
                    return dh7Var;
                }
                m17.d("Required value was null.");
                qp3.j();
                return null;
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
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 7:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 8:
                e4aVar.setValue(null);
                return woiVar;
            case 9:
                e4aVar.setValue(null);
                return woiVar;
            case 10:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 11:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 12:
                e4aVar.setValue(null);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 14:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 15:
                dh7 dh7Var2 = (dh7) e4aVar.getValue();
                if (dh7Var2 != null) {
                    return dh7Var2;
                }
                m17.d("Required value was null.");
                qp3.j();
                return null;
            case 16:
                if (e4aVar != null) {
                    return (List) e4aVar.getValue();
                }
                return null;
            case 17:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 18:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 19:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 20:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 21:
                e4aVar.setValue(null);
                return woiVar;
            case 22:
                return ((q12) e4aVar.getValue()).c;
            case 23:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 24:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 25:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 26:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 27:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 28:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            default:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
        }
    }
}
