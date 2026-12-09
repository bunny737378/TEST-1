package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rq1 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ rq1(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                return new xs4("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.RestorePurchases", sq1.INSTANCE, new Annotation[0]);
            case 1:
                return new xs4("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.Unknown", tq1.INSTANCE, new Annotation[0]);
            case 2:
                return new xs4("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.WorkflowTrigger", uq1.INSTANCE, new Annotation[0]);
            case 3:
                return new xs4("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.CustomerCenter", yq1.INSTANCE, new Annotation[0]);
            case 4:
                return new xs4("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Unknown", ir1.INSTANCE, new Annotation[0]);
            case 5:
                return 1;
            case 6:
                return new le0(b4g.a);
            case 7:
                return new bka(ny2.Companion.serializer(z4b.a));
            case 8:
                return new le0(f6g.a);
            case 9:
                return wh9.Companion.serializer();
            case 10:
                return Float.valueOf(1.0f);
            case 11:
                return bf3.n("com.revenuecat.purchases.checkpoints.CheckpointHitResult", f92.values(), new String[]{"present_ui", "return_data", "no_match", "configuration_unavailable", "unknown_checkpoint"}, new Annotation[][]{null, null, null, null, null});
            case 12:
                return bf3.n("com.revenuecat.purchases.checkpoints.CheckpointType", p92.values(), new String[]{"standard", "custom"}, new Annotation[][]{null, null});
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new le0(dt4.a);
            case 14:
                return new le0(wi3.a);
            case 15:
                return new le0(kj3.a);
            case 16:
                return new le0(jda.a);
            case 17:
                return new le0(gc6.a);
            case 18:
                return new le0(gk2.a);
            case 19:
                return new le0(a45.a);
            case 20:
                return new le0(wt9.a);
            case 21:
                return new le0(et7.a);
            case 22:
                return new le0(i1j.a);
            case 23:
                return new le0(zj3.a);
            case 24:
                return new le0(gti.a);
            case 25:
                return new le0(gtg.a);
            case 26:
                return new le0(pre.a);
            case 27:
                return new le0(bud.a);
            case 28:
                return wv0.Companion.serializer();
            default:
                return tl8.B(null);
        }
    }
}
