package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class rdg implements b9e, gk4 {
    public final b9e a;
    public final int b;
    public final int c;

    public rdg(b9e b9eVar, int i, int i2) {
        this.a = b9eVar;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            ds.g(bjb.C(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            ds.g(bjb.C(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        ds.g(bjb.i(i2, i, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // defpackage.gk4
    public final b9e a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new rdg(this.a, i3, i + i3);
    }

    @Override // defpackage.gk4
    public final b9e b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? sp4.a : new rdg(this.a, i3 + i, i2);
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new t02(this);
    }
}
