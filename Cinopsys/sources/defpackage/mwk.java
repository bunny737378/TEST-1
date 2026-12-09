package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class mwk extends etk {
    public nd1 f;
    public final int g;

    public mwk(nd1 nd1Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.f = nd1Var;
        this.g = i;
    }

    @Override // defpackage.etk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) luk.a(parcel, Bundle.CREATOR);
            luk.c(parcel);
            ual.q("onPostInitComplete can be called only once per call to getRemoteService", this.f);
            nd1 nd1Var = this.f;
            int i3 = this.g;
            nd1Var.getClass();
            yyk yykVar = new yyk(nd1Var, i2, strongBinder, bundle);
            btk btkVar = nd1Var.x;
            btkVar.sendMessage(btkVar.obtainMessage(1, i3, -1, yykVar));
            this.f = null;
        } else if (i == 2) {
            parcel.readInt();
            luk.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            e5l e5lVar = (e5l) luk.a(parcel, e5l.CREATOR);
            luk.c(parcel);
            nd1 nd1Var2 = this.f;
            ual.q("onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService", nd1Var2);
            ual.p(e5lVar);
            nd1Var2.N = e5lVar;
            if (nd1Var2.y()) {
                c53 c53Var = e5lVar.v;
                ehd ehdVarW = ehd.w();
                fhd fhdVarD = c53Var == null ? null : c53Var.d();
                synchronized (ehdVarW) {
                    try {
                        if (fhdVarD == null) {
                            fhdVarD = ehd.u;
                        } else {
                            fhd fhdVar = (fhd) ehdVarW.q;
                            if (fhdVar == null || fhdVar.q < fhdVarD.q) {
                            }
                        }
                        ehdVarW.q = fhdVarD;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = e5lVar.q;
            ual.q("onPostInitComplete can be called only once per call to getRemoteService", this.f);
            nd1 nd1Var3 = this.f;
            int i5 = this.g;
            nd1Var3.getClass();
            yyk yykVar2 = new yyk(nd1Var3, i4, strongBinder2, bundle2);
            btk btkVar2 = nd1Var3.x;
            btkVar2.sendMessage(btkVar2.obtainMessage(1, i5, -1, yykVar2));
            this.f = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
