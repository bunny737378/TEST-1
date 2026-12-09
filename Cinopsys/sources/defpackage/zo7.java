package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zo7 {
    public static final yo7 a;

    static {
        int[] iArr = new int[0];
        a = new yo7(iArr, iArr, 0.0f, new eo7((byte) 1), 0.0f, false, false, false, new j27((Object) iArr, (Object) iArr, (byte) 18), new ztk((Object) new px6(), (byte) 28), bv3.b(1.0f), null, 0, mp4.q, 0L, 0, 0, 0, 0, 0, bv3.a(ip4.q));
    }

    public static final int a(yo7 yo7Var) {
        List list = yo7Var.n;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ap7 ap7Var = (ap7) list.get(i2);
            i += (int) (yo7Var.v == dsa.q ? ap7Var.v & 4294967295L : ap7Var.v >> 32);
        }
        return (i / list.size()) + yo7Var.t;
    }
}
