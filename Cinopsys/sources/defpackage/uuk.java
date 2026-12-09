package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class uuk extends vhk {
    public final /* synthetic */ byte g;
    public final x23 h;
    public final y9e i;
    public final int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uuk(x23 x23Var, y9e y9eVar, int i, byte b) {
        super("com.android.vending.billing.IInAppBillingGetBillingConfigCallback", (byte) 2);
        this.g = b;
        switch (b) {
            case 1:
                super("com.android.vending.billing.IInAppBillingDelegateToBackendCallback", (byte) 2);
                this.h = x23Var;
                this.i = y9eVar;
                this.j = i;
                break;
            default:
                this.h = x23Var;
                this.i = y9eVar;
                this.j = i;
                break;
        }
    }

    @Override // defpackage.vhk
    public final boolean H(int i, Parcel parcel, Parcel parcel2) {
        ih1 ih1VarA;
        byte b = this.g;
        x23 x23Var = this.h;
        int i2 = this.j;
        y9e y9eVar = this.i;
        w6l w6lVar = w6l.t;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle = (Bundle) ssk.a(parcel);
                vhk.J(parcel);
                if (bundle != null) {
                    int iA = nuk.a("BillingClient", bundle);
                    String strF = nuk.f("BillingClient", bundle);
                    hh1 hh1VarA = ih1.a();
                    hh1VarA.q = iA;
                    hh1VarA.u = strF;
                    if (iA != 0) {
                        nuk.h("BillingClient", bjb.C(iA, "getBillingConfig() failed. Response code: "));
                        ih1 ih1VarA2 = hh1VarA.a();
                        y9eVar.F(wwk.b(23, 13, ih1VarA2, null, w6lVar), i2);
                        x23Var.d(ih1VarA2, null);
                    } else if (bundle.containsKey("BILLING_CONFIG")) {
                        try {
                            x23Var.d(hh1VarA.a(), new bh1(bundle.getString("BILLING_CONFIG")));
                        } catch (JSONException e) {
                            nuk.i("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e);
                            ih1 ih1Var = dxk.h;
                            y9eVar.F(wwk.b(65, 13, ih1Var, null, w6lVar), i2);
                            x23Var.d(ih1Var, null);
                        }
                    } else {
                        nuk.h("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                        hh1VarA.q = 6;
                        ih1 ih1VarA3 = hh1VarA.a();
                        y9eVar.F(wwk.b(64, 13, ih1VarA3, null, w6lVar), i2);
                        x23Var.d(ih1VarA3, null);
                    }
                    break;
                } else {
                    ih1 ih1Var2 = dxk.h;
                    y9eVar.F(wwk.b(63, 13, ih1Var2, null, w6lVar), i2);
                    x23Var.d(ih1Var2, null);
                }
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle2 = (Bundle) ssk.a(parcel);
                vhk.J(parcel);
                if (bundle2 == null) {
                    ih1 ih1Var3 = dxk.h;
                    nsh.x(98, ih1Var3, y9eVar, i2);
                    M(ih1Var3);
                    return true;
                }
                if (bundle2.containsKey("BILLING_RESULT")) {
                    try {
                        byte[] byteArray = bundle2.getByteArray("BILLING_RESULT");
                        if (byteArray == null) {
                            throw new Exception("Billing result is null");
                        }
                        kyk kykVarR = kyk.r(byteArray);
                        hh1 hh1VarA2 = ih1.a();
                        hh1VarA2.q = kykVarR.q();
                        hh1VarA2.u = kykVarR.s();
                        ih1VarA = hh1VarA2.a();
                        if (ih1VarA.a != 0) {
                            nsh.x(23, ih1VarA, y9eVar, i2);
                        } else if (!bundle2.containsKey("RESPONSE_DATA")) {
                            nuk.h("GetBillingConfigDelegateToBackendCallback", "delegateToBackendAsync returned a bundle with neither an error nor response data");
                            ih1VarA = dxk.h;
                            nsh.x(101, ih1VarA, y9eVar, i2);
                        }
                    } catch (Exception e2) {
                        nuk.i("GetBillingConfigDelegateToBackendCallback", "Failed parsing BillingResult.", e2);
                        ih1 ih1Var4 = dxk.h;
                        y9eVar.F(wwk.b(100, 29, ih1Var4, wwk.a(e2), w6lVar), i2);
                        ih1VarA = ih1Var4;
                    }
                } else {
                    nuk.h("GetBillingConfigDelegateToBackendCallback", "delegateToBackendAsync does not contain a billing result in the response");
                    ih1VarA = dxk.h;
                    nsh.x(99, ih1VarA, y9eVar, i2);
                }
                if (ih1VarA.a != 0) {
                    M(ih1VarA);
                    return true;
                }
                try {
                    byte[] byteArray2 = bundle2.getByteArray("RESPONSE_DATA");
                    if (byteArray2 == null) {
                        throw new IllegalArgumentException("Response data is null");
                    }
                    x23Var.d(ih1VarA, new bh1(xxk.q(byteArray2).r(), 0));
                    return true;
                } catch (Exception e3) {
                    nuk.i("GetBillingConfigDelegateToBackendCallback", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e3);
                    ih1 ih1Var5 = dxk.h;
                    y9eVar.F(wwk.b(97, 29, ih1Var5, wwk.a(e3), w6lVar), i2);
                    M(ih1Var5);
                    return true;
                }
        }
    }

    public final void M(ih1 ih1Var) {
        x23 x23Var = this.h;
        if (x23Var != null) {
            x23Var.d(ih1Var, null);
        } else {
            nsh.x(96, ih1Var, this.i, this.j);
        }
    }
}
