package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import android.view.autofill.AutofillId;

/* JADX INFO: loaded from: classes.dex */
public final class tr0 {
    public final Object a;

    public /* synthetic */ tr0(Object obj) {
        this.a = obj;
    }

    public final PackageInfo a(int i, String str) {
        return ((Context) this.a).getPackageManager().getPackageInfo(str, i);
    }

    public final boolean b() {
        String nameForUid;
        Context context = (Context) this.a;
        if (Binder.getCallingUid() == Process.myUid()) {
            return p37.j(context);
        }
        if (!e9e.t() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }

    public final AutofillId c() {
        return ds.e(this.a);
    }
}
