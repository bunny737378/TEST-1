package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class moc implements et5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ moc(wgi wgiVar, Long l, boolean z, mzf mzfVar, hc3 hc3Var, Context context, String str, e4a e4aVar) {
        this.v = wgiVar;
        this.w = l;
        this.t = z;
        this.x = mzfVar;
        this.y = hc3Var;
        this.z = context;
        this.A = str;
        this.u = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.A;
        Object obj2 = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        boolean z = this.t;
        Object obj5 = this.w;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                snc sncVar = (snc) obj6;
                rnc rncVar = (rnc) obj5;
                qnc qncVar = (qnc) obj4;
                et5 et5Var = (et5) obj3;
                e4a e4aVar = (e4a) obj2;
                e4a e4aVar2 = (e4a) obj;
                e4a e4aVar3 = this.u;
                if (z && !sncVar.G()) {
                    if (!rncVar.b) {
                        qncVar.y(sncVar);
                    } else {
                        e4aVar3.setValue(Boolean.TRUE);
                    }
                } else if (sncVar.G() && z) {
                    if (!rncVar.b) {
                        qncVar.B(sncVar);
                    } else {
                        e4aVar3.setValue(Boolean.TRUE);
                    }
                } else if (!vbb.t0(qncVar, sncVar, false)) {
                    et5Var.b();
                } else {
                    e4aVar.setValue(Boolean.FALSE);
                    e4aVar2.setValue(Boolean.TRUE);
                }
                break;
            default:
                wgi wgiVar = (wgi) obj6;
                Long l = (Long) obj5;
                mzf mzfVar = (mzf) obj4;
                hc3 hc3Var = (hc3) obj3;
                Context context = (Context) obj2;
                String str = (String) obj;
                yr2 yr2Var = wgiVar.b;
                if (l != null && z) {
                    mzfVar.remove(l);
                } else if (yr2Var == null || l == null) {
                    nsh.c(wgiVar, context, str);
                } else {
                    Boolean bool = Boolean.TRUE;
                    e4a e4aVar4 = this.u;
                    e4aVar4.setValue(bool);
                    i53.A(hc3Var, null, null, new i18(yr2Var, l, mzfVar, e4aVar4, wgiVar, context, str, (ja3) null), 3);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ moc(boolean z, snc sncVar, rnc rncVar, qnc qncVar, et5 et5Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.t = z;
        this.v = sncVar;
        this.w = rncVar;
        this.x = qncVar;
        this.y = et5Var;
        this.u = e4aVar;
        this.z = e4aVar2;
        this.A = e4aVar3;
    }
}
