package androidx.glance.appwidget.action;

import android.app.Activity;
import android.os.Bundle;
import defpackage.u6e;

/* JADX INFO: loaded from: classes2.dex */
public class ActionTrampolineActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u6e.W(this, getIntent());
        finish();
    }
}
