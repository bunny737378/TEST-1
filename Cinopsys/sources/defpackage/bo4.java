package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bo4 implements on4 {
    public int a;
    public final boolean b;
    public final ArrayList c;

    public bo4(int i) {
        int i2 = (i & 1) != 0 ? Integer.MAX_VALUE : 50;
        boolean z = (i & 2) == 0;
        this.a = i2;
        this.b = z;
        this.c = new ArrayList();
    }

    public final String d() {
        return ycg.l0(ql2.R0(this.c, ",\n", null, null, null, 62), "  ");
    }
}
