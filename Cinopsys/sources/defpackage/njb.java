package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class njb extends CancellationException {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ njb(String str, byte b) {
        super(str);
        this.q = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.q) {
            case 0:
                setStackTrace(wpa.E0);
                break;
            default:
                setStackTrace(e9e.b);
                break;
        }
        return this;
    }
}
