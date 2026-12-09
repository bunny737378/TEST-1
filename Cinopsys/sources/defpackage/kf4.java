package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class kf4 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ kf4(ArrayList arrayList, e4a e4aVar, byte b) {
        this.q = b;
        this.t = arrayList;
        this.u = e4aVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        ArrayList arrayList = this.t;
        switch (b) {
            case 0:
                s57 s57Var = (s57) obj;
                if (s57Var instanceof if4) {
                    arrayList.add(s57Var);
                } else if (s57Var instanceof jf4) {
                    arrayList.remove(((jf4) s57Var).a);
                }
                e4aVar.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                s57 s57Var2 = (s57) obj;
                if (s57Var2 instanceof sg4) {
                    arrayList.add(s57Var2);
                } else if (s57Var2 instanceof tg4) {
                    arrayList.remove(((tg4) s57Var2).a);
                } else if (s57Var2 instanceof rg4) {
                    arrayList.remove(((rg4) s57Var2).a);
                }
                e4aVar.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                s57 s57Var3 = (s57) obj;
                if (s57Var3 instanceof mj5) {
                    arrayList.add(s57Var3);
                } else if (s57Var3 instanceof nj5) {
                    arrayList.remove(((nj5) s57Var3).a);
                }
                e4aVar.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return woiVar;
    }
}
