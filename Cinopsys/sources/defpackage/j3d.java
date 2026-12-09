package defpackage;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j3d implements Comparator {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ j3d(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                int iCompare = ((uoa) obj3).compare(obj, obj2);
                return iCompare == 0 ? Long.valueOf(((f3d) obj).d()).compareTo(Long.valueOf(((f3d) obj2).d())) : iCompare;
            default:
                List list = (List) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                if (list.contains(str)) {
                    if (list.contains(str2)) {
                        return str.compareTo(str2);
                    }
                    return -1;
                }
                if (list.contains(str2)) {
                    return 1;
                }
                return str.compareTo(str2);
        }
    }
}
