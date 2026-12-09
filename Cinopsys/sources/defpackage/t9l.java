package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class t9l extends qtk {
    public final /* synthetic */ byte f = 0;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9l(y9l y9lVar, u78 u78Var) {
        super("com.google.android.gms.phenotype.internal.IFlagUpdateListener");
        this.g = u78Var;
    }

    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        switch (this.f) {
            case 0:
                if (i != 2) {
                    return false;
                }
                Status status = (Status) stk.a(parcel, Status.CREATOR);
                byte[] bArrCreateByteArray = parcel.createByteArray();
                stk.d(parcel);
                jyg jygVar = (jyg) this.g;
                if (status.d()) {
                    try {
                        aok aokVar = aok.a;
                        int i2 = knk.a;
                        ayc.n0(status, ycl.v(bArrCreateByteArray, aok.b), jygVar);
                    } catch (vok e) {
                        jygVar.a(e);
                    }
                } else {
                    ayc.n0(status, null, jygVar);
                }
                return true;
            default:
                if (i != 2) {
                    return false;
                }
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                stk.d(parcel);
                vmb vmbVar = new vmb(this, bArrCreateByteArray2, (byte) 19);
                u78 u78Var = (u78) this.g;
                u78Var.a.execute(new zwk((Object) u78Var, (Object) vmbVar, (byte) 9));
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9l(y9l y9lVar, jyg jygVar) {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
        this.g = jygVar;
    }
}
