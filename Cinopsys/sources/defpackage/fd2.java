package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fd2 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ fd2(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return new c4b(0);
            case 1:
                return tl8.B(Boolean.FALSE);
            case 2:
            case 3:
                return woiVar;
            case 4:
                return wh9.Companion.serializer();
            case 5:
                return new le0(ck2.a);
            case 6:
                return new le0(tk2.a);
            case 7:
                return new le0(lm2.a);
            case 8:
                return new le0(lm2.a);
            case 9:
                return um2.Companion.serializer();
            case 10:
                return um2.Companion.serializer();
            case 11:
                return null;
            case 12:
                return tl8.B(Boolean.FALSE);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new le0(l23.f);
            case 14:
                return bf3.n("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.ArrayOperator", ax2.values(), new String[]{"in", "not in"}, new Annotation[][]{null, null});
            case 15:
                return bf3.n("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.ComparisonOperator", dx2.values(), new String[]{">=", ">", "<=", "<", "="}, new Annotation[][]{null, null, null, null, null});
            case 16:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Compact", ex2.INSTANCE, new Annotation[0]);
            case 17:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Expanded", fx2.INSTANCE, new Annotation[0]);
            case 18:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.IntroOffer", gx2.INSTANCE, new Annotation[0]);
            case 19:
                return my2.Companion.serializer();
            case 20:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Medium", kx2.INSTANCE, new Annotation[0]);
            case 21:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.MultiplePhaseOffers", lx2.INSTANCE, new Annotation[0]);
            case 22:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.PromoOffer", mx2.INSTANCE, new Annotation[0]);
            case 23:
                return my2.Companion.serializer();
            case 24:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Selected", qx2.INSTANCE, new Annotation[0]);
            case 25:
                return ax2.Companion.serializer();
            case 26:
                return new le0(ocg.a);
            case 27:
                return my2.Companion.serializer();
            case 28:
                return new xs4("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Unsupported", xx2.INSTANCE, new Annotation[0]);
            default:
                return my2.Companion.serializer();
        }
    }
}
