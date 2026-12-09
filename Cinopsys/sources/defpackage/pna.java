package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pna implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hna t;

    public /* synthetic */ pna(hna hnaVar, byte b) {
        this.q = b;
        this.t = hnaVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        hna hnaVar = this.t;
        switch (b) {
            case 0:
                ina inaVar = (ina) obj;
                inaVar.getClass();
                inaVar.b = hnaVar;
                inaVar.a = new ju0(inaVar.a, new pna(hnaVar, (byte) 1), (byte) 28);
                break;
            default:
                gna gnaVar = (gna) obj;
                gnaVar.getClass();
                gnaVar.i = hnaVar.h;
                gnaVar.j = hnaVar.i;
                gnaVar.f = hnaVar.e;
                ArrayList arrayList = gnaVar.c;
                arrayList.add(0, ul8.c);
                arrayList.add(0, su1.e);
                break;
        }
        return woiVar;
    }
}
