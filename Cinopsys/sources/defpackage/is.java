package defpackage;

import android.app.Service;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class is {
    public final Context a;

    public is(Service service) {
        Context applicationContext = service.getApplicationContext();
        ual.p(applicationContext);
        this.a = applicationContext;
    }

    public is(Context context) {
        this.a = context;
    }
}
