package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class yx4 extends cs4 implements Serializable {
    public static final yx4 E = new yx4(0);
    public static final yx4 F = new yx4(1);
    public final /* synthetic */ byte D;

    public /* synthetic */ yx4(byte b) {
        this.D = b;
    }

    @Override // defpackage.cs4
    public final int A(Object obj) {
        switch (this.D) {
            case 0:
                return obj.hashCode();
            default:
                return System.identityHashCode(obj);
        }
    }

    @Override // defpackage.cs4
    public final boolean z(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                return obj.equals(obj2);
            default:
                return false;
        }
    }
}
