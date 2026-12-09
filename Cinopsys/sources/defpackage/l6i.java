package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l6i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ f7i t;
    public final /* synthetic */ ArrayList u;

    public /* synthetic */ l6i(f7i f7iVar, ArrayList arrayList, byte b) {
        this.q = b;
        this.t = f7iVar;
        this.u = arrayList;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ArrayList arrayList = this.u;
        f7i f7iVar = this.t;
        String str = (String) obj;
        switch (b) {
            case 0:
                ef8 ef8Var = f7iVar.u;
                leg.X0(ef8Var.a, null, fk2.m(arrayList.size(), str, " - returning partial success (", " liked lists fetched)"), false);
                break;
            default:
                ef8 ef8Var2 = f7iVar.u;
                leg.X0(ef8Var2.a, null, fk2.m(arrayList.size(), str, " - returning partial success (", " comments)"), false);
                break;
        }
        return woiVar;
    }
}
