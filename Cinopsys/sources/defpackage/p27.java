package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class p27 extends z1 {
    public long c;
    public boolean d;
    public final kt1 e;

    public p27(String str, kt1 kt1Var) {
        super(str);
        this.c = -1L;
        this.e = kt1Var;
    }

    @Override // defpackage.yn6
    public final boolean c() {
        return this.d;
    }

    @Override // defpackage.z1
    public final InputStream d() {
        return this.e;
    }

    @Override // defpackage.z1
    public final void e(String str) {
        this.a = str;
    }

    @Override // defpackage.yn6
    public final long getLength() {
        return this.c;
    }
}
