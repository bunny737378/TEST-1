package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class qc5 implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;

    public /* synthetic */ qc5(byte b, boolean z) {
        this.q = b;
        this.t = z;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                String str = ((pz7) obj).d;
                boolean z = this.t;
                return v76.z(ul8.X(str, z), ul8.X(((pz7) obj2).d, z));
            case 1:
                String str2 = ((pz7) obj2).d;
                boolean z2 = this.t;
                return v76.z(ul8.X(str2, z2), ul8.X(((pz7) obj).d, z2));
            case 2:
                String str3 = ((q0a) obj2).c;
                boolean z3 = this.t;
                return v76.z(ul8.X(str3, z3), ul8.X(((q0a) obj).c, z3));
            case 3:
                String str4 = ((m0f) obj2).c;
                boolean z4 = this.t;
                return v76.z(ul8.X(str4, z4), ul8.X(((m0f) obj).c, z4));
            default:
                String strC = ((j7j) obj2).c();
                boolean z5 = this.t;
                return v76.z(ul8.X(strC, z5), ul8.X(((j7j) obj).c(), z5));
        }
    }
}
