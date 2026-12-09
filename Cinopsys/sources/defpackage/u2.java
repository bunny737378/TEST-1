package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Collection t;

    public /* synthetic */ u2(Collection collection, byte b) {
        this.q = b;
        this.t = collection;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean zContains;
        byte b = this.q;
        Collection<?> collection = this.t;
        switch (b) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            case 2:
                zContains = collection.contains(obj);
                break;
            case 3:
                zContains = ((List) obj).retainAll(collection);
                break;
            default:
                zContains = ((Set) obj).retainAll(ql2.D1(collection));
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
