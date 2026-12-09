package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class xyk implements nb0 {
    public final /* synthetic */ mxi a;

    public xyk(mxi mxiVar) {
        this.a = mxiVar;
    }

    @Override // defpackage.h6l
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (str == null || huk.a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle("params", bundle);
        ((pe8) this.a.t).B(3, bundle2);
    }
}
