package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.n1a;
import defpackage.o1a;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int q;
    public final LinkedHashMap t = new LinkedHashMap();
    public final o1a u = new o1a(this, (byte) 1);
    public final n1a v = new n1a(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return this.v;
    }
}
