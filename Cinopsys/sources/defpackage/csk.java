package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class csk extends upk {
    public final ArrayList u;
    public final ArrayList v;
    public final gi w;

    public csk(String str, ArrayList arrayList, List list, gi giVar) {
        super(str);
        this.u = new ArrayList();
        this.w = giVar;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                this.u.add(((dsk) obj).f());
            }
        }
        this.v = new ArrayList(list);
    }

    @Override // defpackage.upk
    public final dsk a(gi giVar, List list) {
        osk oskVar;
        gi giVarH = this.w.h();
        fjk fjkVar = (fjk) giVarH.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            oskVar = dsk.i;
            if (i2 >= size) {
                break;
            }
            if (i2 < list.size()) {
                giVarH.k((String) arrayList.get(i2), ((fjk) giVar.b).c(giVar, (dsk) list.get(i2)));
            } else {
                giVarH.k((String) arrayList.get(i2), oskVar);
            }
            i2++;
        }
        ArrayList arrayList2 = this.v;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            dsk dskVar = (dsk) obj;
            dsk dskVarC = fjkVar.c(giVarH, dskVar);
            if (dskVarC instanceof gsk) {
                dskVarC = fjkVar.c(giVarH, dskVar);
            }
            if (dskVarC instanceof kok) {
                return ((kok) dskVarC).q;
            }
        }
        return oskVar;
    }

    @Override // defpackage.upk, defpackage.dsk
    public final dsk p() {
        return new csk(this);
    }

    public csk(csk cskVar) {
        super(cskVar.q);
        ArrayList arrayList = new ArrayList(cskVar.u.size());
        this.u = arrayList;
        arrayList.addAll(cskVar.u);
        ArrayList arrayList2 = new ArrayList(cskVar.v.size());
        this.v = arrayList2;
        arrayList2.addAll(cskVar.v);
        this.w = cskVar.w;
    }
}
