package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class lbh extends CancellationException implements ta3 {
    public final transient nbh q;

    public lbh(String str, nbh nbhVar) {
        super(str);
        this.q = nbhVar;
    }

    @Override // defpackage.ta3
    public final Throwable a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        lbh lbhVar = new lbh(message, this.q);
        lbhVar.initCause(this);
        return lbhVar;
    }
}
