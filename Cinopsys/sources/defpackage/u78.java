package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class u78 {
    public final g76 a;
    public volatile fjk b;
    public volatile t78 c;

    public u78(Looper looper, String str, fjk fjkVar) {
        this.a = new g76(looper);
        this.b = fjkVar;
        ual.m(str);
        this.c = new t78(fjkVar, str);
    }
}
