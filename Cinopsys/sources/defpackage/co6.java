package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class co6 extends IOException implements rq6 {
    public final int q;
    public final String t;

    public co6(int i, String str, String str2) {
        super(str2);
        this.q = i;
        this.t = str;
    }

    @Override // defpackage.rq6
    public final int a() {
        return this.q;
    }
}
