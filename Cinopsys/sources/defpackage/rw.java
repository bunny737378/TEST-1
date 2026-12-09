package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rw implements wa9 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ rw(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        ArrayList arrayList;
        k3b k3bVar;
        byte b = this.a;
        np4 np4Var = np4.q;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((nnb) obj).setParentLayoutDirection((eh7) obj2);
                return ab9Var.a0(0, 0, np4Var, new mh((byte) 18));
            default:
                ArrayList arrayList2 = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (!(((sa9) obj3).O() instanceof i5h)) {
                        arrayList2.add(obj3);
                    }
                }
                List list2 = (List) ((et5) obj2).b();
                if (list2 != null) {
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int i2 = 0;
                    for (int size2 = list2.size(); i2 < size2; size2 = size2) {
                        b1d b1dVar = (b1d) list2.get(i2);
                        if (b1dVar != null) {
                            float f = b1dVar.b;
                            float f2 = b1dVar.a;
                            k3bVar = new k3b(((sa9) arrayList2.get(i2)).I(h63.b(0, (int) Math.floor(b1dVar.c - f2), 0, (int) Math.floor(b1dVar.d - f), 5)), new r47((((long) Math.round(f2)) << 32) | (((long) Math.round(f)) & 4294967295L)));
                        } else {
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            arrayList3.add(k3bVar);
                        }
                        i2++;
                    }
                    arrayList = arrayList3;
                } else {
                    arrayList = null;
                }
                ArrayList arrayList4 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj4 = list.get(i3);
                    if (((sa9) obj4).O() instanceof i5h) {
                        arrayList4.add(obj4);
                    }
                }
                return ab9Var.a0(g63.h(j), g63.g(j), np4Var, new b5h(arrayList, leg.A0(arrayList4, (et5) obj), (byte) 0));
        }
    }
}
