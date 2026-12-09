package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class m6l {
    public final Context a;
    public final Boolean b;
    public final long c;
    public final vwk d;
    public final boolean e;
    public final Long f;
    public final Long g;
    public final String h;

    public m6l(Context context, vwk vwkVar, Long l, Long l2) {
        this.e = true;
        ual.p(context);
        Context applicationContext = context.getApplicationContext();
        ual.p(applicationContext);
        this.a = applicationContext;
        this.f = l;
        this.g = l2;
        if (vwkVar != null) {
            this.d = vwkVar;
            this.e = vwkVar.u;
            this.c = vwkVar.t;
            this.h = vwkVar.w;
            Bundle bundle = vwkVar.v;
            if (bundle != null) {
                this.b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
