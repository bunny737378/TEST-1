package defpackage;

import java.lang.annotation.Annotation;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gq9 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ gq9(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        pl2 pl2Var = pl2.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return UUID.randomUUID();
            case 1:
                i9e[] i9eVarArr = new i9e[0];
                if (xcg.X0("kotlinx.datetime.MonthBased")) {
                    ds.i("Blank serial names are prohibited");
                    return null;
                }
                lg2 lg2Var = new lg2("kotlinx.datetime.MonthBased");
                y47 y47Var = y47.a;
                lg2Var.a("months", y47.b, false);
                return new k9e("kotlinx.datetime.MonthBased", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
            case 2:
                d3j[] d3jVarArrValues = d3j.values();
                d3jVarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.core.database.entity.WatchState", (Enum[]) d3jVarArrValues);
            case 3:
            case 4:
                return woiVar;
            case 5:
                return wh9.Companion.serializer();
            case 6:
                return new do7(0, 0);
            case 7:
                return tl8.B(pl2Var);
            case 8:
                return tl8.B(pl2Var);
            case 9:
            case 10:
                return woiVar;
            case 11:
                return new do7(0, 0);
            case 12:
                return tl8.B(null);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return bf3.n("com.revenuecat.purchases.OwnershipType", y0b.values(), new String[]{"PURCHASED", "FAMILY_SHARED", "ASSIGNED", "UNKNOWN"}, new Annotation[][]{null, null, null, null});
            case 14:
                return new bka(ny2.Companion.serializer(j5b.a));
            case 15:
                return t74.Companion.serializer();
            case 16:
                return m8b.Companion.serializer();
            case 17:
                return bf3.n("com.revenuecat.purchases.paywalls.events.PaywallComponentType", m8b.values(), new String[]{"tab", "switch", "carousel", "button", "text", "package", "package_selection_sheet", "purchase_button"}, new Annotation[][]{null, null, null, null, null, null, null, null});
            case 18:
                return new aw7(ocg.a, h9b.a);
            case 19:
                ocg ocgVar = ocg.a;
                return new aw7(ocgVar, new aw7(ocgVar, h9b.a));
            case 20:
                return new le0(ocg.a);
            case 21:
                return new aw7(ocg.a, a9b.a);
            case 22:
                return new aw7(ocg.a, t8b.a);
            case 23:
                return new le0(d9b.a);
            case 24:
                return new le0(ocg.a);
            case 25:
                return new le0(j9b.a);
            case 26:
                return new aw7(ocg.a, m9b.a);
            case 27:
                return cab.Companion.serializer();
            case 28:
                cab[] cabVarArrValues = cab.values();
                cabVarArrValues.getClass();
                return new xs4("com.revenuecat.purchases.paywalls.events.PaywallEventType", (Enum[]) cabVarArrValues);
            default:
                return bf3.n("com.revenuecat.purchases.PeriodType", jcb.values(), new String[]{"normal", "intro", "trial", "prepaid"}, new Annotation[][]{null, null, null, null});
        }
    }
}
