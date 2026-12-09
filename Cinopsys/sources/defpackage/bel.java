package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bel extends upk {
    public final boolean u;
    public final boolean v;
    public final /* synthetic */ x6l w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bel(x6l x6lVar, boolean z, boolean z2) {
        super("log");
        this.w = x6lVar;
        this.u = z;
        this.v = z2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1 A[LOOP:0: B:23:0x0097->B:25:0x00a1, LOOP_END] */
    @Override // defpackage.upk
    public final dsk a(gi giVar, List list) {
        int i;
        int i2;
        String strF;
        ArrayList arrayList;
        u1l.b(1, "log", list);
        int size = list.size();
        osk oskVar = dsk.i;
        x6l x6lVar = this.w;
        if (size == 1) {
            ((z8a) x6lVar.v).w(3, ((fjk) giVar.b).c(giVar, (dsk) list.get(0)).f(), Collections.EMPTY_LIST, this.u, this.v);
            return oskVar;
        }
        dsk dskVar = (dsk) list.get(0);
        fjk fjkVar = (fjk) giVar.b;
        fjk fjkVar2 = (fjk) giVar.b;
        int iG = u1l.g(fjkVar.c(giVar, dskVar).e().doubleValue());
        if (iG != 2) {
            i = 3;
            if (iG == 3) {
                i2 = 1;
            } else if (iG == 5) {
                i2 = 5;
            } else if (iG == 6) {
                i2 = 2;
            }
            strF = fjkVar2.c(giVar, (dsk) list.get(1)).f();
            if (list.size() == 2) {
                ((z8a) x6lVar.v).w(i2, strF, Collections.EMPTY_LIST, this.u, this.v);
                return oskVar;
            }
            arrayList = new ArrayList();
            for (int i3 = 2; i3 < Math.min(list.size(), 5); i3++) {
                arrayList.add(fjkVar2.c(giVar, (dsk) list.get(i3)).f());
            }
            ((z8a) x6lVar.v).w(i2, strF, arrayList, this.u, this.v);
            return oskVar;
        }
        i = 4;
        i2 = i;
        strF = fjkVar2.c(giVar, (dsk) list.get(1)).f();
        if (list.size() == 2) {
            ((z8a) x6lVar.v).w(i2, strF, Collections.EMPTY_LIST, this.u, this.v);
            return oskVar;
        }
        arrayList = new ArrayList();
        while (i3 < Math.min(list.size(), 5)) {
            arrayList.add(fjkVar2.c(giVar, (dsk) list.get(i3)).f());
        }
        ((z8a) x6lVar.v).w(i2, strF, arrayList, this.u, this.v);
        return oskVar;
    }
}
