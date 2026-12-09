package androidx.glance.appwidget;

import android.content.Intent;
import android.widget.RemoteViewsService;
import defpackage.ds;
import defpackage.qb7;
import defpackage.xx5;

/* JADX INFO: loaded from: classes2.dex */
public class GlanceRemoteViewsService extends RemoteViewsService {
    public static final qb7 q = new qb7((byte) 1);

    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        if (intent == null) {
            ds.i("Intent is null");
            return null;
        }
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            ds.r("No app widget id was present in the intent");
            return null;
        }
        int intExtra2 = intent.getIntExtra("androidx.glance.widget.extra.view_id", -1);
        if (intExtra2 == -1) {
            ds.r("No view id was present in the intent");
            return null;
        }
        String stringExtra = intent.getStringExtra("androidx.glance.widget.extra.size_info");
        if (stringExtra != null && stringExtra.length() != 0) {
            return new xx5(this, intExtra, intExtra2, stringExtra);
        }
        ds.r("No size info was present in the intent");
        return null;
    }
}
