package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class u2e implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ p2e t;

    public /* synthetic */ u2e(p2e p2eVar, byte b) {
        this.q = b;
        this.t = p2eVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        p2e p2eVar = this.t;
        switch (b) {
            case 0:
                String str = ((rvb) obj).b;
                boolean z = p2eVar.q;
                return v76.z(ul8.X(str, z), ul8.X(((rvb) obj2).b, z));
            default:
                String str2 = ((rvb) obj2).b;
                boolean z2 = p2eVar.q;
                return v76.z(ul8.X(str2, z2), ul8.X(((rvb) obj).b, z2));
        }
    }
}
