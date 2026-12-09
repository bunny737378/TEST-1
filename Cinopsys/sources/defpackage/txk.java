package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class txk {
    public static final txk b;
    public static final txk c;
    public final CancellationException a;

    static {
        if (ibl.v) {
            c = null;
            b = null;
        } else {
            c = new txk(null);
            b = new txk(null);
        }
    }

    public txk(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
