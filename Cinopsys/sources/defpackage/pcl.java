package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class pcl extends jbl {
    @Override // defpackage.jbl
    public final void y(Bundle bundle) {
        super.y(bundle);
        int i = bundle.getInt("error.code", -2);
        jyg jygVar = this.h;
        if (i != 0) {
            jygVar.a(new g37(bundle.getInt("error.code", -2)));
        } else {
            jygVar.b(null);
        }
    }
}
