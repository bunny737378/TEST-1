package defpackage;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jt implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ jt() {
        this.q = (byte) 0;
        Comparator[] comparatorArr = m8e.a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                return ((Number) m8e.b.p(obj, obj2)).intValue();
            case 1:
                if (obj == null) {
                    return obj2 == null ? 0 : -1;
                }
                if (obj2 == null) {
                    return 1;
                }
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 2:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
            default:
                return ((Number) m8e.b.p(obj, obj2)).intValue();
        }
    }

    public /* synthetic */ jt(byte b) {
        this.q = b;
    }
}
