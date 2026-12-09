package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class yuk extends vhk {
    public final duk g;
    public final Boolean h;
    public final int i;
    public final /* synthetic */ xg1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yuk(xg1 xg1Var, duk dukVar, Boolean bool, int i) {
        super("com.android.vending.billing.IInAppBillingInitializeCallback", (byte) 2);
        this.j = xg1Var;
        this.g = dukVar;
        this.h = bool;
        this.i = i;
    }

    @Override // defpackage.vhk
    public final boolean H(int i, Parcel parcel, Parcel parcel2) {
        wuk nvkVar;
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) ssk.a(parcel);
        vhk.J(parcel);
        if (bundle == null) {
            nuk.h("BillingClient", "Response bundle is null.");
            M(this.g, dxk.h, 122, this.h.booleanValue(), null, this.i);
            return true;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            nuk.h("BillingClient", "Response bundle doesn't contain a response code");
            M(this.g, dxk.h, 129, this.h.booleanValue(), null, this.i);
            return true;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            M(this.g, dxk.a(bundle.getInt("RESPONSE_CODE"), bundle.getString("DEBUG_MESSAGE", "")), 130, this.h.booleanValue(), bjb.C(bundle.getInt("RESPONSE_CODE"), "Response code from Phonesky: "), this.i);
            return true;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            nuk.h("BillingClient", "Billing API version not found in response bundle.");
            M(this.g, dxk.h, 128, this.h.booleanValue(), null, this.i);
            return true;
        }
        int i2 = bundle.getInt("BILLING_API_VERSION_KEY");
        xg1 xg1Var = this.j;
        xg1.q(xg1Var, i2);
        xg1Var.k = i2 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                xuh.d = bundle2.getBoolean("DELEGATION_API_ENABLED_KEY");
            } catch (Throwable th) {
                nuk.i("BillingClient", "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString()), th);
            }
            try {
                xuh.e = bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable th2) {
                nuk.i("BillingClient", "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th2);
            }
            try {
                xuh.f = bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable th3) {
                nuk.i("BillingClient", "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th3);
            }
            try {
                xuh.g = bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY");
            } catch (Throwable th4) {
                nuk.i("BillingClient", "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString()), th4);
            }
            try {
                xuh.h = bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK");
            } catch (Throwable th5) {
                nuk.i("BillingClient", "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: ".concat(bundle2.toString()), th5);
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            Object[] objArrCopyOf = new Object[4];
            int i3 = 0;
            for (syk sykVar : syk.values()) {
                if (bundle3.getBoolean(sykVar.name(), false)) {
                    int length = objArrCopyOf.length;
                    int i4 = i3 + 1;
                    int iL = rqh.L(length, i4);
                    if (iL > length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iL);
                    }
                    objArrCopyOf[i3] = sykVar;
                    i3 = i4;
                }
            }
            xg1 xg1Var2 = this.j;
            if (i3 == 0) {
                nvkVar = kvk.B;
            } else if (i3 != 1) {
                nvkVar = wuk.o(i3, objArrCopyOf);
                nvkVar.size();
            } else {
                Object obj = objArrCopyOf[0];
                Objects.requireNonNull(obj);
                nvkVar = new nvk(obj);
            }
            xg1Var2.B = nvkVar;
            if (xg1Var2.f != null) {
                xg1Var2.f.g = xg1Var2.B;
            }
        }
        xg1 xg1Var3 = this.j;
        if (xg1Var3.l < 3) {
            nuk.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
            M(this.g, dxk.b, 36, this.h.booleanValue(), null, this.i);
        } else {
            duk dukVar = this.g;
            Boolean bool = this.h;
            int i5 = this.i;
            boolean zBooleanValue = bool.booleanValue();
            xg1.r(xg1Var3, 0);
            synchronized (xg1Var3.a) {
                if (xg1Var3.b != 3) {
                    dukVar.c(i5, zBooleanValue);
                    dukVar.d(dxk.i);
                }
            }
        }
        return true;
    }

    public final void M(duk dukVar, ih1 ih1Var, int i, boolean z, String str, int i2) {
        this.j.F(0);
        dukVar.b(ih1Var, i, str, z, i2);
        dukVar.d(ih1Var);
    }
}
