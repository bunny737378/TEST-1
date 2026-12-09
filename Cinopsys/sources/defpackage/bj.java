package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bj implements et5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ bj(hc3 hc3Var, e4a e4aVar, wt5 wt5Var, String str, ypa ypaVar, elb elbVar, Context context, String str2) {
        this.u = hc3Var;
        this.t = e4aVar;
        this.v = wt5Var;
        this.w = str;
        this.x = ypaVar;
        this.y = elbVar;
        this.z = context;
        this.A = str2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.A;
        Object obj2 = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        Object obj7 = this.u;
        switch (b) {
            case 0:
                ((c4b) obj7).i(0);
                ((c4b) obj6).i(0);
                ((c4b) obj5).i(0);
                e4a e4aVar = this.t;
                mp4 mp4Var = mp4.q;
                e4aVar.setValue(mp4Var);
                ((e4a) obj4).setValue(mp4Var);
                ((e4a) obj3).setValue(mp4Var);
                ((e4a) obj2).setValue(mp4Var);
                ((e4a) obj).setValue(mp4Var);
                break;
            default:
                hc3 hc3Var = (hc3) obj7;
                wt5 wt5Var = (wt5) obj6;
                String str = (String) obj5;
                ypa ypaVar = (ypa) obj4;
                elb elbVar = (elb) obj3;
                Context context = (Context) obj2;
                String str2 = (String) obj;
                e4a e4aVar2 = this.t;
                if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                    i53.A(hc3Var, null, null, new i18(wt5Var, str, ypaVar, elbVar, context, str2, e4aVar2, (ja3) null), 3);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bj(c4b c4bVar, c4b c4bVar2, c4b c4bVar3, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4, e4a e4aVar5) {
        this.u = c4bVar;
        this.v = c4bVar2;
        this.w = c4bVar3;
        this.t = e4aVar;
        this.x = e4aVar2;
        this.y = e4aVar3;
        this.z = e4aVar4;
        this.A = e4aVar5;
    }
}
