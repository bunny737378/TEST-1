package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class jgl {
    public int a;
    public final int b;
    public jgl c;
    public final HashMap d = new HashMap(0);

    public jgl(int i, int i2) {
        if (i > i2) {
            vbd.q();
            throw null;
        }
        this.a = i;
        this.b = i2;
        this.c = null;
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        return bjb.s(new StringBuilder(String.valueOf(iIdentityHashCode).length() + 4), "Node", iIdentityHashCode);
    }
}
