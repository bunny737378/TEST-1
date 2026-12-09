package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class yyk extends fkk {
    public final IBinder g;
    public final /* synthetic */ nd1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yyk(nd1 nd1Var, int i, IBinder iBinder, Bundle bundle) {
        super(nd1Var, i, bundle);
        this.h = nd1Var;
        this.g = iBinder;
    }

    @Override // defpackage.fkk
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            ual.p(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            nd1 nd1Var = this.h;
            if (!nd1Var.v().equals(interfaceDescriptor)) {
                String strV = nd1Var.v();
                Log.w("GmsClient", cg5.r(new StringBuilder(strV.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strV, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceO = nd1Var.o(iBinder);
            if (iInterfaceO == null || !(nd1Var.z(2, 4, iInterfaceO) || nd1Var.z(3, 4, iInterfaceO))) {
                return false;
            }
            nd1Var.L = null;
            kd1 kd1Var = nd1Var.G;
            if (kd1Var == null) {
                return true;
            }
            kd1Var.g();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // defpackage.fkk
    public final void b(x43 x43Var) {
        ld1 ld1Var = this.h.H;
        if (ld1Var != null) {
            ld1Var.a(x43Var);
        }
        System.currentTimeMillis();
    }
}
