package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class cal extends z26 {
    @Override // defpackage.nd1, defpackage.f50
    public final int i() {
        return 9410000;
    }

    @Override // defpackage.nd1
    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.phenotype.internal.IPhenotypeService");
        return iInterfaceQueryLocalInterface instanceof bal ? (bal) iInterfaceQueryLocalInterface : new bal(iBinder, "com.google.android.gms.phenotype.internal.IPhenotypeService", (byte) 1);
    }

    @Override // defpackage.nd1
    public final a85[] r() {
        return v76.g;
    }

    @Override // defpackage.nd1
    public final String v() {
        return "com.google.android.gms.phenotype.internal.IPhenotypeService";
    }

    @Override // defpackage.nd1
    public final String w() {
        return "com.google.android.gms.phenotype.service.START";
    }
}
