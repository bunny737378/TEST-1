package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class vw implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;

    public /* synthetic */ vw(ArrayList arrayList, byte b) {
        this.q = b;
        this.t = arrayList;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        ArrayList arrayList = this.t;
        switch (b) {
            case 0:
                kib kibVar = (kib) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        kib.m(kibVar, (lib) arrayList.get(i), 0, 0);
                        if (i != size) {
                            i++;
                        }
                    }
                }
                return woi.a;
            case 1:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 2:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 3:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 4:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 5:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 6:
                arrayList.get(((Number) obj).intValue());
                return null;
            default:
                arrayList.get(((Number) obj).intValue());
                return null;
        }
    }
}
