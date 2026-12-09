package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class c3 {
    public static final c3 c;
    public static final c3 d;
    public final boolean a;
    public final CancellationException b;

    static {
        if (j3.v) {
            d = null;
            c = null;
        } else {
            d = new c3(false, null);
            c = new c3(true, null);
        }
    }

    public c3(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
