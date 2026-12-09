package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ss5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ ss5(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        int size;
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                return Boolean.valueOf((((xs5) e4aVar.getValue()).c || ((xs5) e4aVar.getValue()).e) ? false : true);
            case 1:
                e4aVar.setValue(null);
                return woiVar;
            case 2:
                e4aVar.setValue(null);
                return woiVar;
            case 3:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 4:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 5:
                size = ((List) e4aVar.getValue()).size();
                break;
            case 6:
                e4aVar.setValue(dw6.u);
                return woiVar;
            case 7:
                e4aVar.setValue(dw6.t);
                return woiVar;
            case 8:
                et5 et5Var = (et5) e4aVar.getValue();
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
            case 9:
                return new mn7((gt5) e4aVar.getValue());
            case 10:
                return new oo7((gt5) e4aVar.getValue());
            case 11:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 12:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 14:
                a18.j(e4aVar, true);
                return woiVar;
            case 15:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 16:
                size = ((k0) ((mx6) e4aVar.getValue())).b();
                break;
            case 17:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 18:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 19:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 20:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 21:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 22:
                e4aVar.setValue(null);
                return woiVar;
            case 23:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 24:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 25:
                e4aVar.setValue("");
                return woiVar;
            case 26:
                ((et5) e4aVar.getValue()).b();
                return woiVar;
            case 27:
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                return woiVar;
            case 28:
                e4aVar.setValue(null);
                return woiVar;
            default:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
        }
        return Integer.valueOf(size);
    }
}
