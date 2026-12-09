package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wk7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ ArrayList u;
    public final /* synthetic */ List v;
    public final /* synthetic */ boolean w;

    public /* synthetic */ wk7(e4a e4aVar, ArrayList arrayList, List list, boolean z, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = arrayList;
        this.v = list;
        this.w = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        boolean z = this.w;
        List list = this.v;
        ArrayList arrayList = this.u;
        e4a e4aVar = this.t;
        woi woiVar = woi.a;
        kib kibVar = (kib) obj;
        switch (b) {
            case 0:
                kibVar.q = true;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((yk7) arrayList.get(i)).m(kibVar, z);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((yk7) list.get(i2)).m(kibVar, z);
                }
                kibVar.q = false;
                e4aVar.getValue();
                break;
            default:
                kibVar.q = true;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((xn7) arrayList.get(i3)).n(kibVar, z);
                }
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((xn7) list.get(i4)).n(kibVar, z);
                }
                kibVar.q = false;
                e4aVar.getValue();
                break;
        }
        return woiVar;
    }
}
