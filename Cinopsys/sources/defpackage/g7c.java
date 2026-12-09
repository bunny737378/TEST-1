package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g7c implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ g7c(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return tl8.B(Boolean.FALSE);
            case 1:
                return new do7(0, 0);
            case 2:
                return new do7(0, 0);
            case 3:
                return new do7(0, 0);
            case 4:
                return new do7(0, 0);
            case 5:
                return woiVar;
            case 6:
                return new ml7(0, 0);
            case 7:
                return new ml7(0, 0);
            case 8:
                return new ml7(0, 0);
            case 9:
                return new ml7(0, 0);
            case 10:
                return mp4.q;
            case 11:
                String strA = gfc.a(true);
                cvg cvgVar = zid.a;
                return new sjb(strA);
            case 12:
                String strA2 = gfc.a(false);
                cvg cvgVar2 = zid.a;
                return new sjb(strA2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new aw7(ocg.a, kek.a);
            case 14:
                return new aw7(ocg.a, hek.a);
            case 15:
                return new xs4("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.InAppCheckout", kic.INSTANCE, new Annotation[0]);
            case 16:
                return new xs4("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.Unknown", lic.INSTANCE, new Annotation[0]);
            case 17:
                return kic.INSTANCE.serializer();
            case 18:
                return oic.Companion.serializer();
            case 19:
                return ric.Companion.serializer();
            case 20:
                return jic.Companion.serializer();
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return woiVar;
        }
    }
}
