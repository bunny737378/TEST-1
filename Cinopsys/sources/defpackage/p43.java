package defpackage;

import java.net.ConnectException;

/* JADX INFO: loaded from: classes3.dex */
public final class p43 extends ConnectException {
    public final Throwable q;

    public p43(String str, Throwable th) {
        super(str);
        this.q = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.q;
    }
}
