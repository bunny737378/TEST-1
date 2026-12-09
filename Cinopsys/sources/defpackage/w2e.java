package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class w2e implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ q2e t;

    public /* synthetic */ w2e(q2e q2eVar, byte b) {
        this.q = b;
        this.t = q2eVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        q2e q2eVar = this.t;
        switch (b) {
            case 0:
                return ((Comparable) q2eVar.j(obj)).compareTo((Comparable) q2eVar.j(obj2));
            default:
                return ((Comparable) q2eVar.j(obj2)).compareTo((Comparable) q2eVar.j(obj));
        }
    }
}
