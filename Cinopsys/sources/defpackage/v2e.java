package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class v2e implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ q2e t;

    public /* synthetic */ v2e(q2e q2eVar, byte b) {
        this.q = b;
        this.t = q2eVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        q2e q2eVar = this.t;
        switch (b) {
            case 0:
                return v76.z((Comparable) q2eVar.j(obj), (Comparable) q2eVar.j(obj2));
            default:
                return v76.z((Comparable) q2eVar.j(obj2), (Comparable) q2eVar.j(obj));
        }
    }
}
