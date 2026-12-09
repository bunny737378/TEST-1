package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s54 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ u54 t;

    public /* synthetic */ s54(u54 u54Var, byte b) {
        this.q = b;
        this.t = u54Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        u54 u54Var = this.t;
        switch (b) {
            case 0:
                return "com.revenuecat.purchases." + u54Var.b;
            case 1:
                return u54Var.j() + ".tokensV2";
            case 2:
                return u54Var.j() + ".productEntitlementMapping";
            case 3:
                return u54Var.j() + ".productEntitlementMappingLastUpdated";
            case 4:
                return u54Var.j() + ".purchaserInfoLastUpdated";
            case 5:
                return u54Var.j() + ".virtualCurrencies";
            case 6:
                return u54Var.j() + ".virtualCurrenciesLastUpdated";
            case 7:
                return u54Var.j() + ".subscriberDimensions";
            case 8:
                return u54Var.j() + ".offeringsResponse";
            case 9:
                return u54Var.j() + ".offeringsResponse";
            case 10:
                return "com.revenuecat.purchases.offeringsResponseChecksum." + u54Var.b;
            case 11:
                return u54Var.j();
            case 12:
                return u54Var.j() + ".new";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return u54Var.j() + ".tokens";
            default:
                return u54Var.k();
        }
    }
}
