package androidx.room3;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.m1a;
import defpackage.o1a;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int q;
    public final LinkedHashMap t = new LinkedHashMap();
    public final o1a u = new o1a(this, (byte) 0);
    public final m1a v = new m1a(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.v;
    }
}
