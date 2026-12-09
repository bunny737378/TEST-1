package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lo {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public lo(wra wraVar) {
        d84 d84Var = new d84();
        uug uugVar = new uug((byte) 4);
        this.c = d84Var;
        this.b = new ArrayList();
        this.a = uugVar;
        wraVar.a(new ko(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            nuk.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ lo(Context context) {
        this.b = context;
    }
}
