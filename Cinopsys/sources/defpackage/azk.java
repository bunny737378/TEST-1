package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class azk extends z26 {
    @Override // defpackage.nd1, defpackage.f50
    public final int i() {
        return 17895000;
    }

    @Override // defpackage.nd1
    public final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        return iInterfaceQueryLocalInterface instanceof d0l ? (d0l) iInterfaceQueryLocalInterface : new d0l(iBinder);
    }

    @Override // defpackage.nd1
    public final a85[] r() {
        return s06.h;
    }

    @Override // defpackage.nd1
    public final String v() {
        return "com.google.android.gms.auth.blockstore.internal.IBlockstoreService";
    }

    @Override // defpackage.nd1
    public final String w() {
        return "com.google.android.gms.auth.blockstore.service.START";
    }

    @Override // defpackage.nd1
    public final boolean x() {
        return true;
    }

    @Override // defpackage.nd1
    public final boolean y() {
        return true;
    }
}
