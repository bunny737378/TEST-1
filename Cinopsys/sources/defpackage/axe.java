package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class axe implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ axe(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                pgb pgbVar = (pgb) obj;
                pgbVar.getClass();
                e4aVar.setValue(pgbVar);
                return woiVar;
            case 1:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                e4aVar.setValue(qh9Var);
                return woiVar;
            case 2:
                pgb pgbVar2 = (pgb) obj;
                pgbVar2.getClass();
                e4aVar.setValue(pgbVar2);
                return woiVar;
            case 3:
                l1i l1iVar = (l1i) obj;
                l1iVar.getClass();
                e4aVar.setValue(l1iVar);
                return woiVar;
            case 4:
                hai haiVar = (hai) obj;
                haiVar.getClass();
                e4aVar.setValue(haiVar);
                return woiVar;
            case 5:
                e4aVar.setValue((Integer) obj);
                return woiVar;
            case 6:
                e4aVar.setValue(Boolean.valueOf(((Integer) obj).intValue() == 0));
                return woiVar;
            case 7:
                e4aVar.setValue(Boolean.valueOf(((Integer) obj).intValue() == 1));
                return woiVar;
            case 8:
                e4aVar.setValue(Boolean.valueOf(((Integer) obj).intValue() == 1));
                return woiVar;
            case 9:
                ryg rygVar = (ryg) obj;
                rygVar.getClass();
                e4aVar.setValue(rygVar);
                return woiVar;
            case 10:
                e4aVar.setValue((Integer) obj);
                return woiVar;
            case 11:
                e4aVar.setValue((Integer) obj);
                return woiVar;
            case 12:
                e4aVar.setValue((Integer) obj);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4aVar.setValue((wv0) obj);
                return woiVar;
            case 14:
                e4aVar.setValue((wv0) obj);
                return woiVar;
            case 15:
                e4aVar.setValue((wv0) obj);
                return woiVar;
            case 16:
                wv0 wv0Var = (wv0) obj;
                wv0Var.getClass();
                e4aVar.setValue(wv0Var);
                return woiVar;
            case 17:
                e4aVar.setValue((wv0) obj);
                return woiVar;
            case 18:
                ((kd4) obj).getClass();
                return new mu(e4aVar, (byte) 11);
            case 19:
                ((gt5) e4aVar.getValue()).j((rma) obj);
                return woiVar;
            case 20:
                e4aVar.setValue((dh7) obj);
                return woiVar;
            default:
                e4aVar.setValue(new rma(((dh7) obj).F(0L)));
                return woiVar;
        }
    }
}
