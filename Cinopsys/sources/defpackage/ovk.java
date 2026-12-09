package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ovk {
    public byte a;
    public Object b;

    public final String a(ocl oclVar) {
        String str;
        uwk uwkVar = (uwk) this.b;
        byte b = this.a;
        try {
            if (uwkVar.H == null) {
                throw null;
            }
            htk htkVar = uwkVar.H;
            String packageName = uwkVar.F.getPackageName();
            if (b == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (b == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (b == 4) {
                str = "CONSUME_ASYNC";
            } else if (b != 5) {
                str = b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            dwk dwkVar = new dwk(oclVar);
            vsk vskVar = (vsk) htkVar;
            Parcel parcelF = vskVar.f();
            parcelF.writeString(packageName);
            parcelF.writeString(str);
            int i = ssk.a;
            parcelF.writeStrongBinder(dwkVar);
            vskVar.I(parcelF, 1);
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e) {
            uwkVar.R(95, 28, dxk.u);
            nuk.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            oclVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
