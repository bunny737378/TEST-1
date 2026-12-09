package defpackage;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class dbk extends ContentObserver {
    public final /* synthetic */ rp1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbk(rp1 rp1Var, Handler handler) {
        super(handler);
        this.a = rp1Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        this.a.j(woi.a);
    }
}
